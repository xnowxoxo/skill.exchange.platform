package edu.peer.skillexchange.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;

@Entity
public class Offer {
  public enum Type { TEACH, LEARN }

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional=false) private User author;
  @ManyToOne(optional=false) private Skill skill;

  @Enumerated(EnumType.STRING)
  private Type type;

  @NotBlank private String title;
  @Size(max=1000) private String description;

  private LocalDateTime createdAt = LocalDateTime.now();
  private boolean active = true;

  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public User getAuthor(){return author;} public void setAuthor(User author){this.author=author;}
  public Skill getSkill(){return skill;} public void setSkill(Skill skill){this.skill=skill;}
  public Type getType(){return type;} public void setType(Type type){this.type=type;}
  public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
  public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
  public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime t){this.createdAt=t;}
  public boolean isActive(){return active;} public void setActive(boolean active){this.active=active;}
}
