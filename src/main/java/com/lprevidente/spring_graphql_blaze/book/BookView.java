package com.lprevidente.spring_graphql_blaze.book;

import com.blazebit.persistence.view.EntityView;
import com.blazebit.persistence.view.IdMapping;
import com.blazebit.persistence.view.Mapping;
import com.lprevidente.spring_graphql_blaze.author.AuthorView;
import java.util.Set;

@EntityView(Book.class)
public interface BookView {

  @IdMapping
  Long getId();

  String getName();

  int getPageCount();

  @Mapping("authors")
  Set<AuthorView> getAuthors();
}