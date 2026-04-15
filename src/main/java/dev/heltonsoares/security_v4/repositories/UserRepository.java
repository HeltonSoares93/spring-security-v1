package dev.heltonsoares.security_v4.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import dev.heltonsoares.security_v4.models.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
  // método para buscar pelo usuário especificamente pelo 'username'
  Optional<User> findByUsername(String username);
}
