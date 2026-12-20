package qnha.fit.bookstoreapi.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.*;
import qnha.fit.bookstoreapi.enums.*;

@Entity(name = "Order")
@Table(
    name = "orders",
    uniqueConstraints = @UniqueConstraint(columnNames = {"userId", "idempotencyKey"}))
public class Order extends BaseEntity {
  @Column(nullable = false, unique = true, length = 64)
  public String orderCode;

  @Column(nullable = false)
  public Long userId;

  @Column(nullable = false, length = 128)
  public String idempotencyKey;

  @Column(nullable = false, length = 64)
  public String requestHash;

  @Column(nullable = false, length = 2000)
  public String shippingAddress;

  @Column(length = 2000)
  public String note;

  @Enumerated(EnumType.STRING)
  @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.VARCHAR)
  @Column(nullable = false)
  public OrderStatus status = OrderStatus.PENDING;

  @Enumerated(EnumType.STRING)
  @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.VARCHAR)
  @Column(nullable = false)
  public PaymentMethod paymentMethod;

  @Enumerated(EnumType.STRING)
  @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.VARCHAR)
  @Column(nullable = false)
  public PaymentStatus paymentStatus = PaymentStatus.UNPAID;

  @Column(nullable = false, precision = 19, scale = 2)
  public BigDecimal subtotal;

  @Column(nullable = false, precision = 19, scale = 2)
  public BigDecimal discount;

  @Column(nullable = false, precision = 19, scale = 2)
  public BigDecimal total;

  public Long voucherId;
  @Version public Long version;
}
