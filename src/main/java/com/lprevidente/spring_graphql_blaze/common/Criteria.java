package com.lprevidente.spring_graphql_blaze.common;

import com.blazebit.persistence.CriteriaBuilder;

public interface Criteria<T> {

  void apply(CriteriaBuilder<T> criteriaBuilder);

}
