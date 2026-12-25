package qnha.fit.bookstoreapi.entity;

import jakarta.persistence.*;
import java.util.*;
import qnha.fit.bookstoreapi.enums.*;

@Entity(name = "VoucherUsage")
@Table(name = "voucher_usages")
public class VoucherUsage extends BaseEntity {
  @Column(nullable = false)
  public Long voucherId;

  @Column(nullable = false)
  public Long userId;

  @Column(nullable = false, unique = true)
  public Long orderId;

  @Column(nullable = false)
  public boolean released = false;
}
