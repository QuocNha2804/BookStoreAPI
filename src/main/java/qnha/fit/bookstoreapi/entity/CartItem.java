package qnha.fit.bookstoreapi.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.*;
import qnha.fit.bookstoreapi.enums.*;

@Entity(name = "CartItem")
@Table(
    name = "cart_items",
    uniqueConstraints = @UniqueConstraint(columnNames = {"userId", "bookId"}))
public class CartItem extends BaseEntity {
  @Column(nullable = false)
  public Long userId;

  @Column(nullable = false)
  public Long bookId;

  @Column(nullable = false)
  public int quantity;

  @Column(nullable = false, precision = 19, scale = 2)
  public BigDecimal addedPrice;
}
