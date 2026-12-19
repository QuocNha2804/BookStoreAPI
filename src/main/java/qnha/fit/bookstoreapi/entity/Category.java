package qnha.fit.bookstoreapi.entity;

import jakarta.persistence.*;
import java.util.*;
import qnha.fit.bookstoreapi.enums.*;

@Entity(name = "Category")
@Table(name = "categories")
public class Category extends BaseEntity {
  @Column(nullable = false)
  public String name;

  @Column(nullable = false, unique = true)
  public String slug;

  @Column(length = 3000)
  public String description;

  public Long parentId;
}
