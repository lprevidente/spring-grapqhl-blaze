package com.lprevidente.spring_graphql_blaze.book;

import com.lprevidente.spring_graphql_blaze.author.Author;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.proxy.HibernateProxy;
import org.springframework.util.Assert;

@Getter
@Setter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "books")
public class Book {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, columnDefinition = "varchar(100)")
  private String name;

  @Column(nullable = false, columnDefinition = "int default 1")
  private int pageCount;

  @ManyToMany(fetch = FetchType.LAZY)
  private Set<Author> authors;

  public Book(String name, int pageCount, Collection<Author> authors) {
    Assert.isTrue(!authors.isEmpty(), "Authors must contain at least one author");
    this.name = name;
    this.pageCount = pageCount;
    this.authors = new HashSet<>(authors);
  }

  @Override
  public final boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null) {
      return false;
    }

    final var oEffectiveClass = o instanceof HibernateProxy hp
        ? hp.getHibernateLazyInitializer().getPersistentClass()
        : o.getClass();

    final var thisEffectiveClass = this instanceof HibernateProxy hp
        ? hp.getHibernateLazyInitializer()
        .getPersistentClass() : this.getClass();

    if (thisEffectiveClass != oEffectiveClass) {
      return false;
    }

    final var book = (Book) o;
    return id != null && Objects.equals(getId(), book.getId());
  }

  @Override
  public final int hashCode() {
    return this instanceof HibernateProxy hp ?
        hp.getHibernateLazyInitializer().getPersistentClass().hashCode() :
        getClass().hashCode();
  }
}