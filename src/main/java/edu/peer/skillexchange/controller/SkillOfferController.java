package edu.peer.skillexchange.controller;

import edu.peer.skillexchange.model.*;
import edu.peer.skillexchange.repo.*;
import edu.peer.skillexchange.util.Auth;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/offers")
public class SkillOfferController {
  private final OfferRepo offers; private final UserRepo users; private final SkillRepo skills; private final BookingRepo bookings;

  public SkillOfferController(OfferRepo offers, UserRepo users, SkillRepo skills, BookingRepo bookings){
    this.offers = offers; this.users = users; this.skills = skills; this.bookings = bookings;
  }

  @GetMapping
  public String list(@RequestParam(required=false) String q,
                     @RequestParam(required=false) Offer.Type type,
                     Model m){
    List<Offer> data;
    if (q != null && !q.isBlank()) data = offers.findByActiveTrueAndSkill_NameIgnoreCase(q);
    else if (type != null) data = offers.findByActiveTrueAndType(type);
    else data = offers.findByActiveTrueAndType(Offer.Type.TEACH);
    m.addAttribute("offers", data);
    m.addAttribute("q", q);
    return "offers";
  }

  @GetMapping("/new")
  public String createForm(Model m){
    m.addAttribute("offer", new Offer());
    m.addAttribute("skills", skills.findAll());
    return "offer-form";
  }

  @PostMapping
  public String create(@Valid @ModelAttribute("offer") Offer offer, BindingResult br, @RequestParam Long skillId){
    if (br.hasErrors()) return "offer-form";
    User me = users.findByUsername(Auth.username()).orElseThrow();
    offer.setAuthor(me);
    offer.setSkill(skills.findById(skillId).orElseThrow());
    offers.save(offer);
    return "redirect:/offers";
  }

  @PostMapping("/{id}/book")
  public String book(@PathVariable Long id, @RequestParam(required=false) String message){
    User me = users.findByUsername(Auth.username()).orElseThrow();
    Offer offer = offers.findById(id).orElseThrow();
    Booking b = new Booking();
    b.setOffer(offer); b.setRequester(me); b.setMessage(message);
    bookings.save(b);
    return "redirect:/offers?booked=" + id;
  }

  @PostMapping("/{id}/toggle")
  public String toggle(@PathVariable Long id){
    Offer o = offers.findById(id).orElseThrow();
    User me = users.findByUsername(Auth.username()).orElseThrow();
    if (!o.getAuthor().getId().equals(me.getId())) return "redirect:/offers";
    o.setActive(!o.isActive());
    offers.save(o);
    return "redirect:/dashboard";
  }

  @GetMapping("/{id}/bookings")
  public String bookings(@PathVariable Long id, Model m){
    Offer o = offers.findById(id).orElseThrow();
    m.addAttribute("offer", o);
    m.addAttribute("bookings", bookings.findByOffer_Id(id));
    return "bookings";
  }

  @PostMapping("/booking/{bid}/status")
  public String setStatus(@PathVariable Long bid, @RequestParam Booking.Status status){
    Booking b = bookings.findById(bid).orElseThrow();
    b.setStatus(status);
    bookings.save(b);
    return "redirect:/offers/" + b.getOffer().getId() + "/bookings";
  }
}
