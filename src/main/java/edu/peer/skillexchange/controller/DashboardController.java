package edu.peer.skillexchange.controller;

import edu.peer.skillexchange.model.User;
import edu.peer.skillexchange.repo.*;
import edu.peer.skillexchange.util.Auth;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
  private final UserRepo users; private final OfferRepo offers; private final ReviewRepo reviews;

  public DashboardController(UserRepo users, OfferRepo offers, ReviewRepo reviews){
    this.users = users; this.offers = offers; this.reviews = reviews;
  }

  @GetMapping("/dashboard")
  public String dashboard(Model m){
    User me = users.findByUsername(Auth.username()).orElseThrow();
    m.addAttribute("me", me);
    m.addAttribute("myOffers", offers.findByAuthor_Id(me.getId()));
    m.addAttribute("myReviews", reviews.findByTarget_Id(me.getId()));
    return "dashboard";
  }
}
