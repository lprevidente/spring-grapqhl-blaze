package com.lprevidente.spring_graphql_blaze.book;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import java.util.Set;

public record CreateBookReq(
    @NotBlank @Size(max = 100) String name,
    @Min(1) int pageCount,
    @NotEmpty Set<Long> authorIds) {}
