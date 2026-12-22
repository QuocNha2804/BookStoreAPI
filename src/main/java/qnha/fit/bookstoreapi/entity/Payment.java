package qnha.fit.bookstoreapi.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;
import qnha.fit.bookstoreapi.enums.*;

@Entity(name = "Payment")
@Table(name = "payments")
public class Payment extends BaseEntity {
  @Column(nullable = false, unique = true)
  public Long orderId;

  @Column(nullable = false, unique = true, length = 64)
  public String reference;

  @Column(nullable = false, precision = 19, scale = 2)
  public BigDecimal amount;

  @Enumerated(EnumType.STRING)
  @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.VARCHAR)
  @Column(nullable = false)
  public PaymentStatus status = PaymentStatus.UNPAID;

  public Instant paidAt;
}
