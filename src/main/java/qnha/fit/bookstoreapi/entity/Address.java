package qnha.fit.bookstoreapi.entity;

import jakarta.persistence.*;
import java.util.*;
import qnha.fit.bookstoreapi.enums.*;

@Entity(name = "Address")
@Table(name = "addresses")
public class Address extends BaseEntity {
  @Column(nullable = false)
  public Long userId;

  @Column(nullable = false)
  public String recipient;

  @Column(nullable = false)
  public String phone;

  @Column(nullable = false, length = 1000)
  public String line;

  @Column(nullable = false)
  public boolean isDefault;
}
