package com.lprevidente.spring_graphql_blaze.persistence;

import com.blazebit.persistence.CriteriaBuilderFactory;
import com.blazebit.persistence.integration.graphql.GraphQLEntityViewSupport;
import com.blazebit.persistence.view.EntityViewManager;
import jakarta.persistence.EntityManager;
import org.springframework.data.jpa.repository.support.JpaEntityInformation;
import org.springframework.data.jpa.repository.support.JpaRepositoryFactory;
import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;
import org.springframework.data.repository.core.RepositoryInformation;
import org.springframework.data.repository.core.RepositoryMetadata;

public class EntityViewRepositoryFactory extends JpaRepositoryFactory {

  private final EntityViewManager entityViewManager;
  private final CriteriaBuilderFactory builderFactory;
  private final GraphQLEntityViewSupport graphQLEntityViewSupport;

  public EntityViewRepositoryFactory(
      EntityManager entityManager,
      CriteriaBuilderFactory builderFactory,
      EntityViewManager entityViewManager,
      GraphQLEntityViewSupport graphQLEntityViewSupport
  ) {
    super(entityManager);
    this.builderFactory = builderFactory;
    this.entityViewManager = entityViewManager;
    this.graphQLEntityViewSupport = graphQLEntityViewSupport;
  }

  @Override
  protected JpaRepositoryImplementation<?, ?> getTargetRepository(
      RepositoryInformation information,
      EntityManager entityManager) {
    final JpaEntityInformation<?, ?> entityInformation = getEntityInformation(information.getDomainType());
    return new EntityViewGraphQLRepositoryImpl<>(
        entityInformation,
        entityManager,
        builderFactory,
        entityViewManager,
        graphQLEntityViewSupport
    );
  }

  @Override
  protected Class<?> getRepositoryBaseClass(RepositoryMetadata metadata) {
    return EntityViewGraphQLRepositoryImpl.class;
  }
}
