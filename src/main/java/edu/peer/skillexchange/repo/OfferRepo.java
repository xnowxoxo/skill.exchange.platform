package edu.peer.skillexchange.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.peer.skillexchange.model.Offer;
import java.util.*;

public interface OfferRepo extends JpaRepository<Offer, Long> {
  List<Offer> findByActiveTrueAndSkill_NameIgnoreCase(String skillName);
  List<Offer> findByActiveTrueAndType(Offer.Type type);
  List<Offer> findByAuthor_Id(Long userId);
}
