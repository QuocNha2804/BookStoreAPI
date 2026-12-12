package qnha.fit.bookstoreapi.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.Map;
import org.springframework.web.bind.annotation.*;
import qnha.fit.bookstoreapi.dto.*;
import qnha.fit.bookstoreapi.dto.Requests.*;
import qnha.fit.bookstoreapi.service.CatalogService;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Catalog")
public class CatalogController {
  private final CatalogService service;

  public CatalogController(CatalogService service) {
    this.service = service;
  }

  @GetMapping("/books")
  public Object books(
      @RequestParam(required = false) String search,
      @RequestParam(required = false) Long categoryId,
      @RequestParam(required = false) Long authorId,
      @RequestParam(required = false) BigDecimal minPrice,
      @RequestParam(required = false) BigDecimal maxPrice,
      @RequestParam(required = false) Double minRating,
      @RequestParam(required = false) Boolean inStock,
      @RequestParam(required = false) Boolean isFeatured,
      @RequestParam(defaultValue = "newest") String sort,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "20") int size) {
    return service.search(
        search,
        categoryId,
        authorId,
        minPrice,
        maxPrice,
        minRating,
        inStock,
        isFeatured,
        sort,
        page,
        size);
  }

  @GetMapping("/books/{id}")
  public Object book(@PathVariable Long id) {
    return service.detail(id);
  }

  @GetMapping("/books/slug/{slug}")
  public Object slug(@PathVariable String slug) {
    return service.slug(slug);
  }

  @GetMapping("/books/{id}/related")
  public Object related(
      @PathVariable Long id,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "20") int size) {
    return service.related(id, page, size);
  }

  @PostMapping("/admin/books")
  public Object create(@Valid @RequestBody BookInput r) {
    return service.book(null, r);
  }

  @PutMapping("/admin/books/{id}")
  public Object update(@PathVariable Long id, @Valid @RequestBody BookInput r) {
    return service.book(id, r);
  }

  @DeleteMapping("/admin/books/{id}")
  public Object delete(@PathVariable Long id) {
    service.deleteBook(id);
    return Map.of("deleted", true);
  }

  @PatchMapping("/admin/books/{id}/stock")
  public Object stock(@PathVariable Long id, @Valid @RequestBody Stock r) {
    return service.stock(id, r.stock());
  }

  @GetMapping("/categories")
  public Object categories(
      @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
    return PageResponse.slice(service.categories(), page, size);
  }

  @GetMapping("/categories/{id}")
  public Object category(@PathVariable String id) {
    return service.category(id);
  }

  @PostMapping("/admin/categories")
  public Object createCategory(@Valid @RequestBody CategoryInput r) {
    return service.category(null, r);
  }

  @PutMapping("/admin/categories/{id}")
  public Object updateCategory(@PathVariable Long id, @Valid @RequestBody CategoryInput r) {
    return service.category(id, r);
  }

  @DeleteMapping("/admin/categories/{id}")
  public Object deleteCategory(@PathVariable Long id) {
    service.deleteCategory(id);
    return Map.of("deleted", true);
  }

  @GetMapping("/authors")
  public Object authors(
      @RequestParam(required = false) String search,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "20") int size) {
    return service.authors(search, page, size);
  }

  @GetMapping("/authors/{id}")
  public Object author(@PathVariable Long id) {
    return service.author(id);
  }

  @GetMapping("/authors/{id}/books")
  public Object authorBooks(
      @PathVariable Long id,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "20") int size) {
    service.author(id);
    return service.search(null, null, id, null, null, null, null, null, "newest", page, size);
  }

  @PostMapping("/admin/authors")
  public Object createAuthor(@Valid @RequestBody AuthorInput r) {
    return service.author(null, r);
  }

  @PutMapping("/admin/authors/{id}")
  public Object updateAuthor(@PathVariable Long id, @Valid @RequestBody AuthorInput r) {
    return service.author(id, r);
  }

  @DeleteMapping("/admin/authors/{id}")
  public Object deleteAuthor(@PathVariable Long id) {
    service.deleteAuthor(id);
    return Map.of("deleted", true);
  }
}
