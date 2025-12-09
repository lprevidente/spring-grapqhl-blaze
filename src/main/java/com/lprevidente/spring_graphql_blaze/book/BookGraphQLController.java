package com.lprevidente.spring_graphql_blaze.book;

import com.lprevidente.spring_graphql_blaze.common.MyPageRequest;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
class BookGraphQLController {

  private final BookService bookService;

  @QueryMapping
  List<BookView> books() {
    return bookService.findAllBooks();
  }

  @QueryMapping
  Page<BookView> booksPaginated(
      @Argument MyPageRequest pageRequest,
      @Argument @Nullable BookCriteria criteria) {
    return bookService.findAllBooks(pageRequest.toPageRequest(), criteria);
  }

  @Nullable
  @QueryMapping
  BookView bookById(@Argument final Long id) {
    return bookService.findBookById(id).orElse(null);
  }

  @MutationMapping
  Book createBook(@Argument CreateBookReq input) {
    return bookService.createBook(input);
  }
}
