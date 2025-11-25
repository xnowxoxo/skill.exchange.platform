package edu.peer.skillexchange.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.peer.skillexchange.model.Skill;
import java.util.*;

public interface SkillRepo extends JpaRepository<Skill, Long> {
  Optional<Skill> findByNameIgnoreCase(String name);
  List<Skill> findByNameContainingIgnoreCase(String q);
}
