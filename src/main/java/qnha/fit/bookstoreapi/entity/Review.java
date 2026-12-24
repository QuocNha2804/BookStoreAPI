package qnha.fit.bookstoreapi.entity;

import jakarta.persistence.*;
import java.util.*;
import qnha.fit.bookstoreapi.enums.*;

@Entity(name = "Review")
@Table(name = "reviews", uniqueConstraints = @UniqueConstraint(columnNames = {"userId", "bookId"}))
public class Review extends BaseEntity {
  @Column(nullable = false)
  public Long userId;

  @Column(nullable = false)
  public Long bookId;

  @Column(nullable = false)
  public int rating;

  @Column(length = 3000)
  public String comment;
}
