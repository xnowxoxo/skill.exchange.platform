package edu.peer.skillexchange.config;

import edu.peer.skillexchange.model.*;
import edu.peer.skillexchange.repo.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class DataLoader implements CommandLineRunner {

  private final SkillRepo skills;
  private final UserRepo users;
  private final OfferRepo offers;
  private final BCryptPasswordEncoder enc;

  public DataLoader(SkillRepo skills, UserRepo users, OfferRepo offers, BCryptPasswordEncoder enc){
    this.skills = skills;
    this.users = users;
    this.offers = offers;
    this.enc = enc;
  }

  @Override
  public void run(String... args) {

    // --- Skills ---
    Skill java = new Skill();
    java.setName("Java");
    java.setCategory("Programming");
    java = skills.save(java);

    Skill english = new Skill();
    english.setName("English");
    english.setCategory("Language");
    english = skills.save(english);

    // --- Users ---
    User a = new User();
    a.setUsername("alice");
    a.setPassword(enc.encode("pass"));
    a.setFullName("Alice A");
    a.setEmail("alice@example.com");
    a.getTeachSkills().add(java);
    a = users.save(a);

    User b = new User();
    b.setUsername("bob");
    b.setPassword(enc.encode("pass"));
    b.setFullName("Bob B");
    b.setEmail("bob@example.com");
    b.getTeachSkills().add(english);
    b = users.save(b);

    // --- Offers ---
    Offer o1 = new Offer();
    o1.setAuthor(a);
    o1.setSkill(java);
    o1.setType(Offer.Type.TEACH);
    o1.setTitle("Java for beginners");
    o1.setDescription("OOP, Spring basics");
    offers.save(o1);

    Offer o2 = new Offer();
    o2.setAuthor(b);
    o2.setSkill(english);
    o2.setType(Offer.Type.TEACH);
    o2.setTitle("Conversational English");
    o2.setDescription("Interview prep");
    offers.save(o2);
  }
}