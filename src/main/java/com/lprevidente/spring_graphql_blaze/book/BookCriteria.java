package com.lprevidente.spring_graphql_blaze.book;

import com.blazebit.persistence.CriteriaBuilder;
import com.lprevidente.spring_graphql_blaze.common.Criteria;
import org.jspecify.annotations.Nullable;

public record BookCriteria(
    @Nullable String name,
    @Nullable Integer minPageCount,
    @Nullable Integer maxPageCount,
    @Nullable Long authorId) implements Criteria<Book> {

  @Override
  public void apply(CriteriaBuilder<Book> criteriaBuilder) {
    if (name != null && !name.isBlank()) {
      criteriaBuilder.where("name").like().value("%" + name + "%").noEscape();
    }

    if (minPageCount != null) {
      criteriaBuilder.where("pageCount").ge(minPageCount);
    }

    if (maxPageCount != null) {
      criteriaBuilder.where("pageCount").le(maxPageCount);
    }

    if (authorId != null) {
      criteriaBuilder.where("authors.id").eq(authorId);
    }
  }
}
