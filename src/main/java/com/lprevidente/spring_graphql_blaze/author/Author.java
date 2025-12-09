package com.lprevidente.spring_graphql_blaze.author;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.Objects;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.proxy.HibernateProxy;

@Getter
@Setter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "authors")
public class Author {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, columnDefinition = "varchar(100)")
  private String firstName;

  @Column(nullable = false, columnDefinition = "varchar(100)")
  private String lastName;

  public Author(String firstName, String lastName) {
    this.firstName = firstName;
    this.lastName = lastName;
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

    final var book = (Author) o;
    return id != null && Objects.equals(getId(), book.getId());
  }

  @Override
  public final int hashCode() {
    return this instanceof HibernateProxy hp ?
        hp.getHibernateLazyInitializer().getPersistentClass().hashCode() :
        getClass().hashCode();
  }

}