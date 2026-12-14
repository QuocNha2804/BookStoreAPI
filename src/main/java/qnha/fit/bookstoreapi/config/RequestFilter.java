package qnha.fit.bookstoreapi.config;

import io.github.bucket4j.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import org.slf4j.MDC;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
@Order(1)
public class RequestFilter extends OncePerRequestFilter {
  private record Entry(Bucket bucket, Instant expiry) {}

  private final Map<String, Entry> buckets = new ConcurrentHashMap<>();

  protected void doFilterInternal(
      HttpServletRequest req, HttpServletResponse res, FilterChain chain)
      throws IOException, ServletException {
    String id = req.getHeader("X-Request-ID");
    if (id == null || !id.matches("[a-zA-Z0-9-]{1,64}")) id = UUID.randomUUID().toString();
    res.setHeader("X-Request-ID", id);
    MDC.put("requestId", id);
    try {
      if (req.getRequestURI().startsWith("/api/")) {
        boolean auth =
            req.getRequestURI().equals("/api/v1/auth/login")
                || req.getRequestURI().equals("/api/v1/auth/forgot-password");
        String key = req.getRemoteAddr() + ":" + auth;
        if (buckets.size() > 10000)
          buckets.entrySet().removeIf(e -> e.getValue().expiry.isBefore(Instant.now()));
        if (buckets.size() > 20000) {
          qnha.fit.bookstoreapi.security.SecurityErrorWriter.write(
              req, res, 429, "Rate limit exceeded");
          return;
        }
        Entry e =
            buckets.compute(
                key,
                (k, v) ->
                    v == null || v.expiry.isBefore(Instant.now())
                        ? new Entry(
                            Bucket.builder()
                                .addLimit(
                                    Bandwidth.builder()
                                        .capacity(auth ? 10 : 300)
                                        .refillGreedy(auth ? 10 : 300, Duration.ofMinutes(1))
                                        .build())
                                .build(),
                            Instant.now().plusSeconds(600))
                        : v);
        if (!e.bucket.tryConsume(1)) {
          res.setHeader("Retry-After", "60");
          qnha.fit.bookstoreapi.security.SecurityErrorWriter.write(
              req, res, 429, "Rate limit exceeded");
          return;
        }
      }
      chain.doFilter(req, res);
    } finally {
      MDC.remove("requestId");
    }
  }
}
