package com.lprevidente.spring_graphql_blaze.author;

import com.blazebit.persistence.view.EntityView;
import com.blazebit.persistence.view.IdMapping;

@EntityView(Author.class)
public interface AuthorView {

  @IdMapping
  Long getId();

  String getFirstName();

  String getLastName();
}
