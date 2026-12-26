package qnha.fit.bookstoreapi.entity;

import jakarta.persistence.*;
import java.util.*;
import qnha.fit.bookstoreapi.enums.*;

@Entity(name = "Wishlist")
@Table(name = "wishlist", uniqueConstraints = @UniqueConstraint(columnNames = {"userId", "bookId"}))
public class Wishlist extends BaseEntity {
  @Column(nullable = false)
  public Long userId;

  @Column(nullable = false)
  public Long bookId;
}
