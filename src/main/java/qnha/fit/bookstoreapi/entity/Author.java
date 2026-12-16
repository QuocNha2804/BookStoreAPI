package qnha.fit.bookstoreapi.entity;

import jakarta.persistence.*;
import java.util.*;
import qnha.fit.bookstoreapi.enums.*;

@Entity(name = "Author")
@Table(name = "authors")
public class Author extends BaseEntity {
  @Column(nullable = false)
  public String name;

  @Column(length = 5000)
  public String bio;

  public String image;
}
