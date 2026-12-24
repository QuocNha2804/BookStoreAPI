package qnha.fit.bookstoreapi.entity;

import jakarta.persistence.*;
import java.util.*;
import qnha.fit.bookstoreapi.enums.*;

@Entity(name = "User")
@Table(name = "users")
public class User extends BaseEntity {
  @Column(nullable = false, unique = true, length = 190)
  public String email;

  @com.fasterxml.jackson.annotation.JsonIgnore
  @Column(nullable = false)
  public String password;

  @Column(nullable = false)
  public String name;

  public String phone;
  public String avatar;

  @Enumerated(EnumType.STRING)
  @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.VARCHAR)
  @Column(nullable = false)
  public Role role = Role.USER;

  @Column(nullable = false)
  public boolean active = true;

  @Column(nullable = false)
  public int tokenVersion = 0;
}
