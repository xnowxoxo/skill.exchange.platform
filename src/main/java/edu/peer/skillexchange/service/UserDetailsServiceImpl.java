package edu.peer.skillexchange.service;

import edu.peer.skillexchange.model.User;
import edu.peer.skillexchange.repo.UserRepo;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
  private final UserRepo repo;
  public UserDetailsServiceImpl(UserRepo repo){ this.repo = repo; }

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    User u = repo.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("not found"));
    return org.springframework.security.core.userdetails.User
      .withUsername(u.getUsername())
      .password(u.getPassword())
      .roles(u.getRoles().replace("ROLE_", ""))
      .build();
  }
}
