package qnha.fit.bookstoreapi.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.web.bind.annotation.*;
import qnha.fit.bookstoreapi.dto.Requests.*;
import qnha.fit.bookstoreapi.security.CurrentUser;
import qnha.fit.bookstoreapi.service.VoucherService;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Vouchers")
public class VoucherController {
  private final VoucherService s;
  private final CurrentUser u;

  public VoucherController(VoucherService s, CurrentUser u) {
    this.s = s;
    this.u = u;
  }

  @GetMapping("/vouchers/available")
  public Object available() {
    return s.available(u.id());
  }

  @PostMapping("/vouchers/validate")
  public Object validate(@Valid @RequestBody VoucherCode r) {
    return s.validate(u.id(), r.code());
  }

  @GetMapping("/admin/vouchers")
  public Object list(
      @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
    return s.list(page, size);
  }

  @GetMapping("/admin/vouchers/{id}")
  public Object get(@PathVariable Long id) {
    return s.get(id);
  }

  @PostMapping("/admin/vouchers")
  public Object create(@Valid @RequestBody VoucherInput r) {
    return s.save(null, r);
  }

  @PutMapping("/admin/vouchers/{id}")
  public Object update(@PathVariable Long id, @Valid @RequestBody VoucherInput r) {
    return s.save(id, r);
  }

  @DeleteMapping("/admin/vouchers/{id}")
  public Object delete(@PathVariable Long id) {
    s.delete(id);
    return Map.of("deleted", true);
  }
}
