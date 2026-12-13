package qnha.fit.bookstoreapi.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.web.bind.annotation.*;
import qnha.fit.bookstoreapi.dto.Requests.*;
import qnha.fit.bookstoreapi.enums.Role;
import qnha.fit.bookstoreapi.security.CurrentUser;
import qnha.fit.bookstoreapi.service.*;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Users")
public class UserController {
  private final UserService users;
  private final AuthService auth;
  private final CurrentUser current;

  public UserController(UserService users, AuthService auth, CurrentUser current) {
    this.users = users;
    this.auth = auth;
    this.current = current;
  }

  @PutMapping("/users/me")
  public Object profile(@Valid @RequestBody Profile r) {
    return users.profile(current.id(), r);
  }

  @PatchMapping("/users/me/password")
  public Object password(@Valid @RequestBody Password r) {
    auth.password(current.id(), r);
    return Map.of("message", "Password changed; sign in again");
  }

  @GetMapping("/admin/users")
  public Object list(
      @RequestParam(required = false) String search,
      @RequestParam(required = false) Role role,
      @RequestParam(required = false) Boolean status,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "20") int size) {
    return users.list(search, role, status, page, size);
  }

  @GetMapping("/admin/users/{id}")
  public Object get(@PathVariable Long id) {
    return users.get(id);
  }

  @PutMapping("/admin/users/{id}")
  public Object update(@PathVariable Long id, @Valid @RequestBody Profile r) {
    return users.profile(id, r);
  }

  @DeleteMapping("/admin/users/{id}")
  public Object delete(@PathVariable Long id) {
    users.delete(id);
    return Map.of("deleted", true);
  }

  @PatchMapping("/admin/users/{id}/role")
  public Object role(@PathVariable Long id, @Valid @RequestBody RoleChange r) {
    users.role(id, r.role());
    return Map.of("updated", true);
  }

  @PatchMapping("/admin/users/{id}/status")
  public Object active(@PathVariable Long id, @Valid @RequestBody Active r) {
    users.active(id, r.active());
    return Map.of("updated", true);
  }
}
