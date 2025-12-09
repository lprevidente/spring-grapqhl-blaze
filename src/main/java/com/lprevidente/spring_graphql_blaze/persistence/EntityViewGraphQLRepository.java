package com.lprevidente.spring_graphql_blaze.persistence;

import com.lprevidente.spring_graphql_blaze.common.Criteria;
import java.util.List;
import java.util.Optional;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

/**
 * Base repository interface for Entity Views with GraphQL field selection support. Extends
 * JpaRepository to inherit standard CRUD operations.
 *
 * <p>The DataFetchingEnvironment is automatically obtained from the current GraphQL context via
 * {@link com.lprevidente.spring_graphql_blaze.graphql.DataFetchingEnvironmentHolder}.
 *
 * @param <T>  Entity type
 * @param <ID> ID type
 */
@NoRepositoryBean
public interface EntityViewGraphQLRepository<T, ID> extends JpaRepository<T, ID> {

  /**
   * Find all entity views with GraphQL field selection. Only fields requested in the GraphQL query
   * will be fetched.
   *
   * @param viewClass Entity View class
   * @return List of entity views with only requested fields populated
   */
  <V> List<V> findAll(Class<V> viewClass);

  /**
   * Find all entity views with GraphQL field selection. Only fields requested in the GraphQL query
   * will be fetched.
   *
   * @param viewClass Entity View class
   * @return List of entity views with only requested fields populated
   */
  <V> List<V> findAll(Class<V> viewClass, Criteria<T> criteria);

  /**
   * Find all entity views with pagination and GraphQL field selection. Only fields requested in the
   * GraphQL query will be fetched.
   *
   * @param viewClass   Entity View class
   * @param pageRequest Pagination information
   * @return Page of entity views with only requested fields populated
   */
  <V> Page<V> findAll(Class<V> viewClass, PageRequest pageRequest);

  /**
   * Find all entity views with pagination and GraphQL field selection. Only fields requested in the
   * GraphQL query will be fetched.
   *
   * @param viewClass   Entity View class
   * @param pageRequest Pagination information
   * @return Page of entity views with only requested fields populated
   */
  <V> Page<V> findAll(Class<V> viewClass, PageRequest pageRequest, @Nullable Criteria<T> criteria);

  /**
   * Find entity view by ID with GraphQL field selection. Only fields requested in the GraphQL query
   * will be fetched.
   *
   * @param id        Entity ID
   * @param viewClass Entity View class
   * @return Optional containing entity view if found, empty otherwise
   */
  <V> Optional<V> findById(ID id, Class<V> viewClass);
}
