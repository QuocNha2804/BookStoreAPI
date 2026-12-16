package qnha.fit.bookstoreapi.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.*;
import qnha.fit.bookstoreapi.enums.*;

@Entity(name = "Book")
@Table(name = "books")
public class Book extends BaseEntity {
  @Column(nullable = false)
  public String title;

  @Column(nullable = false, unique = true)
  public String slug;

  @Column(nullable = false, unique = true, length = 32)
  public String isbn;

  @Column(length = 10000)
  public String description;

  public String publisher;
  public Integer publishYear;
  public Integer pages;
  public String image;

  @Column(nullable = false, precision = 19, scale = 2)
  public BigDecimal originalPrice;

  @Column(nullable = false, precision = 19, scale = 2)
  public BigDecimal salePrice;

  @Column(nullable = false)
  public int stock;

  @Column(nullable = false)
  public long soldCount;

  @Column(nullable = false)
  public double averageRating;

  @Column(nullable = false)
  public int reviewCount;

  @Column(nullable = false)
  public boolean isFeatured;

  @Column(nullable = false)
  public Long categoryId;

  @ElementCollection(fetch = FetchType.EAGER)
  @CollectionTable(name = "book_authors", joinColumns = @JoinColumn(name = "book_id"))
  @Column(name = "author_id")
  public Set<Long> authorIds = new HashSet<>();

  @Version public Long version;
}
