package com.lprevidente.spring_graphql_blaze.author;

import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthorService {

  private final AuthorRepository authorRepository;

  public List<AuthorView> findAllAuthors() {
    return authorRepository.findAll(AuthorView.class);
  }

  public Optional<AuthorView> findAuthorById(Long id) {
    return authorRepository.findById(id, AuthorView.class);
  }

  public Author createAuthor(CreateAuthorReq req) {
    final var author = new Author(req.firstName(), req.lastName());
    return authorRepository.save(author);
  }
}
