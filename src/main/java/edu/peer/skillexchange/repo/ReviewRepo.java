package edu.peer.skillexchange.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.peer.skillexchange.model.Review;
import java.util.*;

public interface ReviewRepo extends JpaRepository<Review, Long> {
  List<Review> findByTarget_Id(Long userId);
}
