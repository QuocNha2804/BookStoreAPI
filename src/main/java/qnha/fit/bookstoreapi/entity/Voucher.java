package qnha.fit.bookstoreapi.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;
import qnha.fit.bookstoreapi.enums.*;

@Entity(name = "Voucher")
@Table(name = "vouchers")
public class Voucher extends BaseEntity {
  @Column(nullable = false, unique = true, length = 64)
  public String code;

  @Enumerated(EnumType.STRING)
  @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.VARCHAR)
  @Column(nullable = false)
  public DiscountType type;

  @Column(nullable = false, precision = 19, scale = 2)
  public BigDecimal value;

  @Column(nullable = false, precision = 19, scale = 2)
  public BigDecimal minOrderAmount = BigDecimal.ZERO;

  @Column(precision = 19, scale = 2)
  public BigDecimal maxDiscountAmount;

  @Column(nullable = false)
  public int usageLimit;

  @Column(nullable = false)
  public int usageLimitPerUser;

  @Column(nullable = false)
  public int usedCount = 0;

  @Column(nullable = false)
  public Instant startDate;

  @Column(nullable = false)
  public Instant endDate;

  @Column(nullable = false)
  public boolean active = true;

  @Version public Long version;
}
