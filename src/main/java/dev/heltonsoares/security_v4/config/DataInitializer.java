package dev.heltonsoares.security_v4.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import dev.heltonsoares.security_v4.models.User;
import dev.heltonsoares.security_v4.repositories.UserRepository;

@Configuration
public class DataInitializer {

  @Bean
  CommandLineRunner initDatabase(UserRepository userRepository, PasswordEncoder passwordEncoder) {

    return args -> {
      User user1 = new User();
      user1.setName("Helton");
      user1.setEmail("hgsdl@live.com");
      user1.setUsername("hgsdl");
      String passwordCript = passwordEncoder.encode("adm123");
      user1.setPassword(passwordCript);
      user1.setRole("ADMIN");

      userRepository.save(user1);

      System.out.println("Usuário Helton cadastrado com hash: " + passwordCript);
    };
  }

}
