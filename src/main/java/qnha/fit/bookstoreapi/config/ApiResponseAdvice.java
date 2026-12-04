package qnha.fit.bookstoreapi.config;

import org.springframework.core.MethodParameter;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;
import qnha.fit.bookstoreapi.dto.ApiResponse;

@RestControllerAdvice(basePackages = "qnha.fit.bookstoreapi.controller")
public class ApiResponseAdvice implements ResponseBodyAdvice<Object> {
  public boolean supports(MethodParameter p, Class<? extends HttpMessageConverter<?>> c) {
    return !org.springframework.core.io.Resource.class.isAssignableFrom(p.getParameterType());
  }

  public Object beforeBodyWrite(
      Object body,
      MethodParameter p,
      MediaType mt,
      Class<? extends HttpMessageConverter<?>> c,
      ServerHttpRequest req,
      ServerHttpResponse res) {
    if (body instanceof ApiResponse<?> || body instanceof org.springframework.core.io.Resource)
      return body;
    return ApiResponse.ok(body);
  }
}
