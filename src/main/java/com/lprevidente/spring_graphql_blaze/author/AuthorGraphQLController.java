package com.lprevidente.spring_graphql_blaze.author;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
class AuthorGraphQLController {

  private final AuthorService authorService;

  @QueryMapping
  List<AuthorView> authors() {
    return authorService.findAllAuthors();
  }

  @Nullable
  @QueryMapping
  AuthorView authorById(@Argument Long id) {
    return authorService.findAuthorById(id).orElse(null);
  }

  @MutationMapping
  Author createAuthor(@Argument CreateAuthorReq input) {
    return authorService.createAuthor(input);
  }
}
