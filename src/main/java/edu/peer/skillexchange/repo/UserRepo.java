package edu.peer.skillexchange.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.peer.skillexchange.model.User;
import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long> {
  Optional<User> findByUsername(String username);
}
