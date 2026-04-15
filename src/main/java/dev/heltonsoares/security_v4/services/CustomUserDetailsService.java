/*
Ao colocar a anotação @Service na classe que implementa 
UserDetailsService, o Spring Boot detecta ela ao iniciar. 
Ele então pensa: "Opa, o Helton criou o próprio mecanismo 
de busca de usuários! Vou desativar meu usuário padrão em 
memória e usar a classe dele."
*/

package dev.heltonsoares.security_v4.services;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import dev.heltonsoares.security_v4.models.User;
import dev.heltonsoares.security_v4.repositories.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

  private final UserRepository userRepository;

  public CustomUserDetailsService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    // busca o usuário no banco de dados
    User myUser = userRepository.findByUsername(username)
        .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));

    // conversão da minha entidade User para o formato Spring Security
    return org.springframework.security.core.userdetails.User.builder()
        .username(myUser.getName())
        .password(myUser.getPassword())
        .roles(myUser.getRole())
        .build();
  }

}
