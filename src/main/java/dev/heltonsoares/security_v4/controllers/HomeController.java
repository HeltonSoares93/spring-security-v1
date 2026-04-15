package dev.heltonsoares.security_v4.controllers;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HomeController {

  @GetMapping
  public String home(Authentication authentication) {
    return "Olá " + authentication.getName() + "! VocÊ agora está logado";
  }
}
