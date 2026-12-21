package qnha.fit.bookstoreapi.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.*;
import qnha.fit.bookstoreapi.enums.*;

@Entity(name = "OrderItem")
@Table(name = "order_items")
public class OrderItem extends BaseEntity {
  @Column(nullable = false)
  public Long orderId;

  @Column(nullable = false)
  public Long bookId;

  @Column(nullable = false)
  public String title;

  @Column(nullable = false, length = 32)
  public String isbn;

  @Column(nullable = false, precision = 19, scale = 2)
  public BigDecimal price;

  @Column(nullable = false)
  public int quantity;
}
