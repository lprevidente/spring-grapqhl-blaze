package com.lprevidente.spring_graphql_blaze.persistence;

import com.blazebit.persistence.Criteria;
import com.blazebit.persistence.CriteriaBuilderFactory;
import com.blazebit.persistence.integration.graphql.GraphQLEntityViewSupport;
import com.blazebit.persistence.integration.graphql.GraphQLEntityViewSupportFactory;
import com.blazebit.persistence.integration.view.spring.EnableEntityViews;
import com.blazebit.persistence.view.EntityViewManager;
import com.blazebit.persistence.view.spi.EntityViewConfiguration;
import graphql.schema.idl.SchemaParser;
import jakarta.persistence.EntityManagerFactory;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.core.io.ResourceLoader;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@Configuration
@RequiredArgsConstructor
@EnableEntityViews("com.lprevidente.spring_graphql_blaze")
@EnableJpaRepositories(
    basePackages = "com.lprevidente.spring_graphql_blaze",
    repositoryFactoryBeanClass = EntityViewGraphQLRepositoryFactoryBean.class,
    repositoryBaseClass = EntityViewGraphQLRepositoryImpl.class
)
class PersistenceConfig {

  private final EntityManagerFactory entityManagerFactory;
  private final ResourceLoader resourceLoader;

  @Bean
  CriteriaBuilderFactory createCriteriaBuilderFactory() {
    final var config = Criteria.getDefault();
    return config.createCriteriaBuilderFactory(entityManagerFactory);
  }

  @Bean
  @Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
  @Lazy(false)
  EntityViewManager createEntityViewManager(
      CriteriaBuilderFactory criteriaBuilderFactory,
      EntityViewConfiguration entityViewConfiguration
  ) {
    return entityViewConfiguration.createEntityViewManager(criteriaBuilderFactory);
  }

  @Bean
  GraphQLEntityViewSupport graphQLEntityViewSupport(EntityViewManager entityViewManager)
      throws IOException {
    final var schemaResource = resourceLoader.getResource("classpath:graphql/schema.graphqls");
    final var schemaContent = new String(
        schemaResource.getInputStream().readAllBytes(),
        StandardCharsets.UTF_8
    );

    final var typeRegistry = new SchemaParser().parse(schemaContent);

    final var factory = new GraphQLEntityViewSupportFactory(false, false);
    factory.setImplementRelayNode(false);
    factory.setDefineRelayNodeIfNotExist(false);

    return factory.create(typeRegistry, entityViewManager);
  }
}
