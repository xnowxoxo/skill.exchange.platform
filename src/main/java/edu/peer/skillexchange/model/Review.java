package edu.peer.skillexchange.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;

@Entity
public class Review {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional=false) private User author;
  @ManyToOne(optional=false) private User target;

  @Min(1) @Max(5) private int rating;
  @Size(max=1000) private String comment;

  private LocalDateTime createdAt = LocalDateTime.now();

  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public User getAuthor(){return author;} public void setAuthor(User author){this.author=author;}
  public User getTarget(){return target;} public void setTarget(User target){this.target=target;}
  public int getRating(){return rating;} public void setRating(int rating){this.rating=rating;}
  public String getComment(){return comment;} public void setComment(String comment){this.comment=comment;}
  public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime t){this.createdAt=t;}
}
