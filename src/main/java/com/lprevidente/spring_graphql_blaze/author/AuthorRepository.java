package com.lprevidente.spring_graphql_blaze.author;

import com.lprevidente.spring_graphql_blaze.persistence.EntityViewGraphQLRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends EntityViewGraphQLRepository<Author, Long> {
}
