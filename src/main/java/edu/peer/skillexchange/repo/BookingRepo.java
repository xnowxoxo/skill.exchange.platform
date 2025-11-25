package edu.peer.skillexchange.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.peer.skillexchange.model.Booking;
import java.util.*;

public interface BookingRepo extends JpaRepository<Booking, Long> {
  List<Booking> findByOffer_Id(Long offerId);
  List<Booking> findByRequester_Id(Long userId);
}
