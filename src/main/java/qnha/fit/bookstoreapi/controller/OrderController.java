package qnha.fit.bookstoreapi.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.time.LocalDate;
import org.springframework.web.bind.annotation.*;
import qnha.fit.bookstoreapi.dto.Requests.*;
import qnha.fit.bookstoreapi.enums.*;
import qnha.fit.bookstoreapi.security.CurrentUser;
import qnha.fit.bookstoreapi.service.*;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Orders and payments")
public class OrderController {
  private final OrderService s;
  private final PaymentService payments;
  private final CurrentUser u;

  public OrderController(OrderService s, PaymentService payments, CurrentUser u) {
    this.s = s;
    this.payments = payments;
    this.u = u;
  }

  @PostMapping("/orders")
  public Object create(
      @RequestHeader("Idempotency-Key") String key, @Valid @RequestBody Checkout r) {
    return s.checkout(u.id(), key, r);
  }

  @GetMapping("/orders")
  public Object mine(
      @RequestParam(required = false) OrderStatus status,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "20") int size) {
    return s.list(u.id(), status, null, null, null, null, page, size);
  }

  @GetMapping("/orders/{id}")
  public Object get(@PathVariable Long id) {
    return s.get(id);
  }

  @PatchMapping("/orders/{id}/cancel")
  public Object cancel(@PathVariable Long id) {
    return s.cancel(u.id(), id);
  }

  @GetMapping("/admin/orders")
  public Object all(
      @RequestParam(required = false) OrderStatus status,
      @RequestParam(required = false) PaymentStatus paymentStatus,
      @RequestParam(required = false) LocalDate fromDate,
      @RequestParam(required = false) LocalDate toDate,
      @RequestParam(required = false) String orderCode,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "20") int size) {
    return s.list(null, status, paymentStatus, fromDate, toDate, orderCode, page, size);
  }

  @PatchMapping("/admin/orders/{id}/status")
  public Object status(@PathVariable Long id, @Valid @RequestBody Status r) {
    return s.transition(id, r.status());
  }

  @PostMapping("/payments/vnpay/create")
  public Object payment(@Valid @RequestBody PaymentInput r) {
    return payments.create(u.id(), r.orderId());
  }

  @GetMapping("/payments/vnpay/ipn")
  public Object callback(
      @RequestParam String reference,
      @RequestParam String amount,
      @RequestParam String result,
      @RequestParam long expires,
      @RequestParam String signature) {
    return payments.callback(reference, amount, result, expires, signature);
  }
}
