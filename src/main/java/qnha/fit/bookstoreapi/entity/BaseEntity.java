package qnha.fit.bookstoreapi.entity;

import jakarta.persistence.*;
import java.time.Instant;
import org.springframework.data.annotation.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity {
  @jakarta.persistence.Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  public Long id;

  @CreatedDate
  @Column(nullable = false, updatable = false)
  public Instant createdAt;

  @LastModifiedDate
  @Column(nullable = false)
  public Instant updatedAt;

  @CreatedBy public String createdBy;
  @LastModifiedBy public String updatedBy;
  public Instant deletedAt;
}
