package com.lprevidente.spring_graphql_blaze.persistence;

import com.blazebit.persistence.CriteriaBuilderFactory;
import com.blazebit.persistence.integration.graphql.GraphQLEntityViewSupport;
import com.blazebit.persistence.view.EntityViewManager;
import jakarta.persistence.EntityManager;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.support.JpaRepositoryFactoryBean;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.core.support.RepositoryFactorySupport;
import org.springframework.util.Assert;

public class EntityViewGraphQLRepositoryFactoryBean<T extends Repository<S, ID>, S, ID> extends
    JpaRepositoryFactoryBean<T, S, ID> {

  @Nullable private EntityViewManager entityViewManager;
  @Nullable private CriteriaBuilderFactory builderFactory;
  @Nullable private GraphQLEntityViewSupport graphQLEntityViewSupport;

  public EntityViewGraphQLRepositoryFactoryBean(Class<? extends T> repositoryInterface) {
    super(repositoryInterface);
  }

  @Override
  protected RepositoryFactorySupport createRepositoryFactory(EntityManager entityManager) {
    Assert.notNull(entityManager, "EntityManager must not be null");
    Assert.notNull(builderFactory, "CriteriaBuilderFactory must not be null");
    Assert.notNull(entityViewManager, "EntityViewManager must not be null");
    Assert.notNull(graphQLEntityViewSupport, "graphQLEntityViewSupport must not be null");
    return new EntityViewRepositoryFactory(entityManager, builderFactory, entityViewManager, graphQLEntityViewSupport);
  }

  @Autowired
  public void setEntityViewManager(EntityViewManager entityViewManager) {
    this.entityViewManager = entityViewManager;
  }

  @Autowired
  public void setBuilderFactory(CriteriaBuilderFactory builderFactory) {
    this.builderFactory = builderFactory;
  }

  @Autowired
  public void setGraphQLEntityViewSupport(GraphQLEntityViewSupport graphQLEntityViewSupport) {
    this.graphQLEntityViewSupport = graphQLEntityViewSupport;
  }
}
