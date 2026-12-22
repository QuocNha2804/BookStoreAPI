package qnha.fit.bookstoreapi.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
import qnha.fit.bookstoreapi.enums.*;

@Entity(name = "PasswordResetToken")
@Table(name = "password_reset_tokens")
public class PasswordResetToken extends BaseEntity {
  @Column(nullable = false, unique = true, length = 64)
  public String tokenHash;

  @Column(nullable = false)
  public Long userId;

  @Column(nullable = false)
  public Instant expiresAt;

  public Instant usedAt;
}
