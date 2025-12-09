package com.lprevidente.spring_graphql_blaze.book;

import com.lprevidente.spring_graphql_blaze.persistence.EntityViewGraphQLRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends EntityViewGraphQLRepository<Book, Long> {
}
