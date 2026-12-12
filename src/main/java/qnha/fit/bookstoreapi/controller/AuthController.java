package qnha.fit.bookstoreapi.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.web.bind.annotation.*;
import qnha.fit.bookstoreapi.dto.Requests.*;
import qnha.fit.bookstoreapi.security.CurrentUser;
import qnha.fit.bookstoreapi.service.*;

@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Authentication")
public class AuthController {
  private final AuthService auth;
  private final UserService users;
  private final CurrentUser current;

  public AuthController(AuthService auth, UserService users, CurrentUser current) {
    this.auth = auth;
    this.users = users;
    this.current = current;
  }

  @PostMapping("/register")
  public Object register(@Valid @RequestBody Register r) {
    return auth.register(r);
  }

  @PostMapping("/login")
  public Object login(@Valid @RequestBody Login r) {
    return auth.login(r);
  }

  @PostMapping("/refresh")
  public Object refresh(@Valid @RequestBody Token r) {
    return auth.refresh(r.refreshToken());
  }

  @PostMapping("/logout")
  public Object logout(@Valid @RequestBody Token r, @RequestHeader("Authorization") String h) {
    auth.logout(current.id(), r.refreshToken(), h.substring(7));
    return Map.of("loggedOut", true);
  }

  @PostMapping("/forgot-password")
  public Object forgot(@Valid @RequestBody Email r) {
    auth.forgot(r.email());
    return Map.of("message", "If the account exists, a reset email has been sent");
  }

  @PostMapping("/reset-password")
  public Object reset(@Valid @RequestBody Reset r) {
    auth.reset(r);
    return Map.of("message", "Password reset");
  }

  @GetMapping("/me")
  public Object me() {
    return users.get(current.id());
  }
}
