package qnha.fit.bookstoreapi.dto;

import java.time.Instant;
import qnha.fit.bookstoreapi.enums.Role;

public record UserView(
    Long id,
    String email,
    String name,
    String phone,
    String avatar,
    Role role,
    boolean active,
    Instant createdAt) {}
