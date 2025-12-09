package com.lprevidente.spring_graphql_blaze.book;

import com.lprevidente.spring_graphql_blaze.author.AuthorRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BookService {

  private final BookRepository bookRepository;
  private final AuthorRepository authorRepository;

  public List<BookView> findAllBooks() {
    return bookRepository.findAll(BookView.class);
  }

  public Page<BookView> findAllBooks(PageRequest pageRequest, @Nullable BookCriteria criteria) {
    return bookRepository.findAll(BookView.class, pageRequest, criteria);
  }

  public Optional<BookView> findBookById(Long id) {
    return bookRepository.findById(id, BookView.class);
  }

  @Transactional
  public Book createBook(CreateBookReq req) {
    final var authors = authorRepository.findAllById(req.authorIds());
    if (authors.size() != req.authorIds().size()) {
      throw new IllegalArgumentException("One or more authors not found");
    }
    final var book = new Book(req.name(), req.pageCount(), authors);
    return bookRepository.save(book);
  }
}
