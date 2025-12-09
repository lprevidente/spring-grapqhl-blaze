package com.lprevidente.spring_graphql_blaze.graphql;

import graphql.schema.DataFetchingEnvironment;

public final class DataFetchingEnvironmentHolder {

  private static final ThreadLocal<DataFetchingEnvironment> HOLDER = new ThreadLocal<>();

  private DataFetchingEnvironmentHolder() {
  }

  public static void set(DataFetchingEnvironment env) {
    HOLDER.set(env);
  }

  public static DataFetchingEnvironment get() {
    final var env = HOLDER.get();
    if (env == null) {
      throw new IllegalStateException(
          "DataFetchingEnvironment not available. This method must be called within a GraphQL request context.");
    }
    return env;
  }

  public static void clear() {
    HOLDER.remove();
  }
}
