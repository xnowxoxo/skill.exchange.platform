package edu.peer.skillexchange.controller;

import edu.peer.skillexchange.model.User;
import edu.peer.skillexchange.repo.UserRepo;
import jakarta.validation.Valid;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
  private final UserRepo users;
  private final BCryptPasswordEncoder enc;

  public AuthController(UserRepo users, BCryptPasswordEncoder enc){
    this.users = users; this.enc = enc;
  }

  @GetMapping("/login") public String login(){ return "login"; }

  @GetMapping("/register")
  public String registerForm(Model m){
    m.addAttribute("user", new User());
    return "register";
  }

  @PostMapping("/register")
  public String register(@Valid @ModelAttribute("user") User user, BindingResult br){
    if (users.findByUsername(user.getUsername()).isPresent()){
      br.rejectValue("username", "exists", "Username already exists");
    }
    if (br.hasErrors()) return "register";
    user.setPassword(enc.encode(user.getPassword()));
    users.save(user);
    return "redirect:/login";
  }
}
