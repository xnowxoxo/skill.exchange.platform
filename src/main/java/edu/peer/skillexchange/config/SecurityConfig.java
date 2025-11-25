package edu.peer.skillexchange.config;

import edu.peer.skillexchange.service.UserDetailsServiceImpl;
import org.springframework.context.annotation.*;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

  @Bean BCryptPasswordEncoder passwordEncoder(){ return new BCryptPasswordEncoder(); }

  @Bean DaoAuthenticationProvider authProvider(UserDetailsServiceImpl uds, BCryptPasswordEncoder enc){
    DaoAuthenticationProvider p = new DaoAuthenticationProvider();
    p.setUserDetailsService(uds);
    p.setPasswordEncoder(enc);
    return p;
  }

  @Bean
  SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
      .authorizeHttpRequests(auth -> auth
        .requestMatchers("/", "/register", "/css/**", "/h2-console/**").permitAll()
        .anyRequest().authenticated())
      .formLogin(login -> login.loginPage("/login").permitAll().defaultSuccessUrl("/dashboard", true))
      .logout(l -> l.logoutSuccessUrl("/"))
      .headers(h -> h.frameOptions(f -> f.disable()))
      .csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**"));
    return http.build();
  }
}
