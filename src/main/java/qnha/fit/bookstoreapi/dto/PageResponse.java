package qnha.fit.bookstoreapi.dto;

import java.util.List;
import org.springframework.data.domain.Page;

public record PageResponse<T>(
    List<T> content, int page, int size, long totalElements, int totalPages, boolean last) {
  public <R> PageResponse<R> map(java.util.function.Function<T, R> mapper) {
    return new PageResponse<>(
        content.stream().map(mapper).toList(), page, size, totalElements, totalPages, last);
  }

  public static <T> PageResponse<T> of(Page<T> p) {
    return new PageResponse<>(
        p.getContent(),
        p.getNumber(),
        p.getSize(),
        p.getTotalElements(),
        p.getTotalPages(),
        p.isLast());
  }

  public static <T> PageResponse<T> slice(List<T> all, int page, int size) {
    if (page < 0 || size < 1 || size > 100)
      throw qnha.fit.bookstoreapi.exception.AppException.bad(
          "page >= 0 and size between 1 and 100 required");
    int from = (int) Math.min((long) page * size, all.size()),
        to = Math.min(from + size, all.size());
    return new PageResponse<>(
        all.subList(from, to),
        page,
        size,
        all.size(),
        (all.size() + size - 1) / size,
        to == all.size());
  }
}
