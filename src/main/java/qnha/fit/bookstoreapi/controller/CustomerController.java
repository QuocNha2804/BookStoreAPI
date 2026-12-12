package qnha.fit.bookstoreapi.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.web.bind.annotation.*;
import qnha.fit.bookstoreapi.dto.Requests.*;
import qnha.fit.bookstoreapi.security.CurrentUser;
import qnha.fit.bookstoreapi.service.*;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Addresses, wishlist and cart")
public class CustomerController {
  private final CustomerService s;
  private final CurrentUser u;

  public CustomerController(CustomerService s, CurrentUser u) {
    this.s = s;
    this.u = u;
  }

  @GetMapping("/addresses")
  public Object addresses() {
    return s.addresses(u.id());
  }

  @PostMapping("/addresses")
  public Object address(@Valid @RequestBody AddressInput r) {
    return s.address(u.id(), null, r);
  }

  @PutMapping("/addresses/{id}")
  public Object address(@PathVariable Long id, @Valid @RequestBody AddressInput r) {
    return s.address(u.id(), id, r);
  }

  @PatchMapping("/addresses/{id}/default")
  public Object defaultAddress(@PathVariable Long id) {
    s.defaultAddress(u.id(), id);
    return Map.of("updated", true);
  }

  @DeleteMapping("/addresses/{id}")
  public Object deleteAddress(@PathVariable Long id) {
    s.deleteAddress(u.id(), id);
    return Map.of("deleted", true);
  }

  @GetMapping("/wishlist")
  public Object wishlist(
      @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
    return s.wishlist(u.id(), page, size);
  }

  @PostMapping("/wishlist/{bookId}")
  public Object wish(@PathVariable Long bookId) {
    s.wish(u.id(), bookId, true);
    return Map.of("added", true);
  }

  @DeleteMapping("/wishlist/{bookId}")
  public Object unwish(@PathVariable Long bookId) {
    s.wish(u.id(), bookId, false);
    return Map.of("deleted", true);
  }

  @GetMapping("/cart")
  public Object cart() {
    return s.cart(u.id());
  }

  @PostMapping("/cart/items")
  public Object add(@Valid @RequestBody CartAdd r) {
    return s.add(u.id(), r);
  }

  @PutMapping("/cart/items/{id}")
  public Object quantity(@PathVariable Long id, @Valid @RequestBody Quantity r) {
    return s.quantity(u.id(), id, r.quantity());
  }

  @DeleteMapping("/cart/items/{id}")
  public Object remove(@PathVariable Long id) {
    return s.quantity(u.id(), id, 0);
  }

  @DeleteMapping("/cart")
  public Object clear() {
    s.clear(u.id());
    return Map.of("cleared", true);
  }
}
