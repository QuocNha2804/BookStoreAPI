package qnha.fit.bookstoreapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(
    exclude =
        org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration
            .class)
public class BookStoreApiApplication {

  public static void main(String[] args) {
    SpringApplication.run(BookStoreApiApplication.class, args);
  }
}
