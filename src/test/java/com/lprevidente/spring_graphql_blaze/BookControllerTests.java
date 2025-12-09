package com.lprevidente.spring_graphql_blaze;

import org.junit.jupiter.api.Test;
import org.springframework.graphql.test.tester.GraphQlTester;

class BookControllerTests {

  private GraphQlTester graphQlTester;

  @Test
  void shouldGetFirstBook() {
    this.graphQlTester
        .documentName("bookDetails")
        .variable("id", "book-1")
        .execute()
        .path("bookById")
        .matchesJson("""
                {
                    "id": "book-1",
                    "name": "Effective Java",
                    "pageCount": 416,
                    "author": {
                      "firstName": "Joshua",
                      "lastName": "Bloch"
                    }
                }
            """);
  }
}