package qnha.fit.bookstoreapi.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;
import qnha.fit.bookstoreapi.enums.*;

@Entity(name = "RefreshToken")
@Table(name = "refresh_tokens")
public class RefreshToken extends BaseEntity {
  @Column(nullable = false, unique = true, length = 64)
  public String tokenHash;

  @Column(nullable = false)
  public Long userId;

  @Column(nullable = false)
  public Instant expiresAt;

  public Instant revokedAt;

  @Column(nullable = false, length = 36)
  public String family;
}
