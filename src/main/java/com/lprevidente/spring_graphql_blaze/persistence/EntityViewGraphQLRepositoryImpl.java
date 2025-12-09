package com.lprevidente.spring_graphql_blaze.persistence;

import com.blazebit.persistence.CriteriaBuilderFactory;
import com.blazebit.persistence.integration.graphql.GraphQLEntityViewSupport;
import com.blazebit.persistence.view.EntityViewManager;
import com.lprevidente.spring_graphql_blaze.common.Criteria;
import com.lprevidente.spring_graphql_blaze.graphql.DataFetchingEnvironmentHolder;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Optional;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.support.JpaEntityInformation;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;

public class EntityViewGraphQLRepositoryImpl<T, ID>
    extends SimpleJpaRepository<T, ID>
    implements EntityViewGraphQLRepository<T, ID> {

  private final EntityManager entityManager;
  private final CriteriaBuilderFactory criteriaBuilderFactory;
  private final EntityViewManager entityViewManager;
  private final GraphQLEntityViewSupport graphQLEntityViewSupport;

  protected EntityViewGraphQLRepositoryImpl(
      JpaEntityInformation<T, ID> entityInformation,
      EntityManager entityManager,
      CriteriaBuilderFactory builderFactory,
      EntityViewManager entityViewManager,
      GraphQLEntityViewSupport graphQLEntityViewSupport) {
    super(entityInformation, entityManager);
    this.entityManager = entityManager;
    this.criteriaBuilderFactory = builderFactory;
    this.entityViewManager = entityViewManager;
    this.graphQLEntityViewSupport = graphQLEntityViewSupport;
  }

  @Override
  public <V> Optional<V> findById(ID id, Class<V> viewClass) {
    final var environment = DataFetchingEnvironmentHolder.get();
    final var setting = graphQLEntityViewSupport.createSetting(viewClass, environment);
    final var view = entityViewManager.find(entityManager, setting, id);

    return Optional.ofNullable(view);
  }

  @Override
  public <V> List<V> findAll(Class<V> viewClass) {
    return findAll(viewClass, (Criteria<T>) null);
  }

  @Override
  public <V> List<V> findAll(Class<V> viewClass, @Nullable Criteria<T> criteria) {
    final var environment = DataFetchingEnvironmentHolder.get();
    final var setting = graphQLEntityViewSupport.createSetting(viewClass, environment);
    final var criteriaBuilder = criteriaBuilderFactory.create(entityManager, getDomainClass());

    // Apply criteria if exists
    if (criteria != null) {
      criteria.apply(criteriaBuilder);
    }

    return entityViewManager.applySetting(setting, criteriaBuilder).getResultList();
  }

  @Override
  public <V> Page<V> findAll(Class<V> viewClass, PageRequest pageRequest) {
    return findAll(viewClass, pageRequest, null);
  }

  @Override
  public <V> Page<V> findAll(
      Class<V> viewClass,
      PageRequest pageRequest,
      @Nullable Criteria<T> criteria) {
    final var environment = DataFetchingEnvironmentHolder.get();
    final var setting = graphQLEntityViewSupport.createSetting(viewClass, environment);
    final var criteriaBuilder = criteriaBuilderFactory.create(entityManager, getDomainClass());

    // Apply criteria if exists
    if (criteria != null) {
      criteria.apply(criteriaBuilder);
    }

    pageRequest.getSort()
        .get()
        .forEach(o -> criteriaBuilder.orderBy(o.getProperty(), o.isAscending()));

    final var pagedList = entityViewManager
        .applySetting(setting, criteriaBuilder)
        .page((int) pageRequest.getOffset(), pageRequest.getPageSize())
        .withInlineCountQuery(false)
        .getResultList();

    return new PageImpl<>(pagedList, pageRequest, pagedList.getTotalSize());
  }
}
