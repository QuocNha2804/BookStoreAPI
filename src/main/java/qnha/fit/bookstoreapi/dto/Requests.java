package qnha.fit.bookstoreapi.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Set;
import qnha.fit.bookstoreapi.enums.*;

public final class Requests {
  public record Register(
      @NotBlank @jakarta.validation.constraints.Email @Size(max = 190) String email,
      @NotBlank @Size(max = 255) String name,
      @NotBlank
          @Pattern(
              regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[^a-zA-Z0-9]).{8,72}$",
              message =
                  "Password must contain upper/lowercase, digit, special character; 8-72 characters")
          String password) {}

  public record Login(
      @NotBlank @jakarta.validation.constraints.Email String email, @NotBlank String password) {}

  public record Token(@NotBlank String refreshToken) {}

  public record Email(@NotBlank @jakarta.validation.constraints.Email String email) {}

  public record Reset(
      @NotBlank String token,
      @NotBlank @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[^a-zA-Z0-9]).{8,72}$")
          String password) {}

  public record Password(
      @NotBlank String oldPassword,
      @NotBlank @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[^a-zA-Z0-9]).{8,72}$")
          String newPassword) {}

  public record Profile(
      @NotBlank @Size(max = 255) String name,
      @Size(max = 30) String phone,
      @Size(max = 255) String avatar) {}

  public record RoleChange(@NotNull Role role) {}

  public record Active(@NotNull Boolean active) {}

  public record AddressInput(
      @NotBlank @Size(max = 255) String recipient,
      @NotBlank @Size(max = 30) String phone,
      @NotBlank @Size(max = 1000) String line,
      boolean isDefault) {}

  public record CategoryInput(
      @NotBlank @Size(max = 255) String name,
      @Size(max = 3000) String description,
      Long parentId) {}

  public record AuthorInput(
      @NotBlank @Size(max = 255) String name,
      @Size(max = 5000) String bio,
      @Size(max = 255) String image) {}

  public record BookInput(
      @NotBlank @Size(max = 255) String title,
      @NotBlank @Size(max = 32) String isbn,
      @Size(max = 10000) String description,
      String publisher,
      @Min(1000) @Max(3000) Integer publishYear,
      @Min(1) Integer pages,
      @NotNull @DecimalMin("0.01") @Digits(integer = 17, fraction = 2) BigDecimal originalPrice,
      @NotNull @DecimalMin("0.01") @Digits(integer = 17, fraction = 2) BigDecimal salePrice,
      @Min(0) int stock,
      boolean isFeatured,
      @NotNull Long categoryId,
      @NotEmpty Set<Long> authorIds) {}

  public record Stock(@Min(0) int stock) {}

  public record CartAdd(@NotNull Long bookId, @Min(1) @Max(1000) int quantity) {}

  public record Quantity(@Min(0) @Max(1000) int quantity) {}

  public record Checkout(
      Long addressId,
      @Size(max = 2000) String shippingAddress,
      @NotNull PaymentMethod paymentMethod,
      @Size(max = 64) String voucherCode,
      @Size(max = 2000) String note) {}

  public record Status(@NotNull OrderStatus status) {}

  public record ReviewInput(@Min(1) @Max(5) int rating, @Size(max = 3000) String comment) {}

  public record VoucherInput(
      @NotBlank @Pattern(regexp = "[A-Za-z0-9_-]{3,64}") String code,
      @NotNull DiscountType type,
      @NotNull @DecimalMin("0.01") @Digits(integer = 17, fraction = 2) BigDecimal value,
      @NotNull @DecimalMin("0") @Digits(integer = 17, fraction = 2) BigDecimal minOrderAmount,
      @DecimalMin("0.01") @Digits(integer = 17, fraction = 2) BigDecimal maxDiscountAmount,
      @Min(1) int usageLimit,
      @Min(1) int usageLimitPerUser,
      @NotNull Instant startDate,
      @NotNull Instant endDate,
      boolean active) {}

  public record VoucherCode(@NotBlank String code) {}

  public record PaymentInput(@NotNull Long orderId) {}
}
