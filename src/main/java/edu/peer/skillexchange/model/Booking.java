package edu.peer.skillexchange.model;

import jakarta.persistence.*;
import java.time.*;

@Entity
public class Booking {
  public enum Status { PENDING, ACCEPTED, REJECTED, DONE }

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional=false) private Offer offer;
  @ManyToOne(optional=false) private User requester;

  @Enumerated(EnumType.STRING) private Status status = Status.PENDING;

  private String message;
  private LocalDateTime createdAt = LocalDateTime.now();

  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public Offer getOffer(){return offer;} public void setOffer(Offer offer){this.offer=offer;}
  public User getRequester(){return requester;} public void setRequester(User requester){this.requester=requester;}
  public Status getStatus(){return status;} public void setStatus(Status status){this.status=status;}
  public String getMessage(){return message;} public void setMessage(String message){this.message=message;}
  public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime t){this.createdAt=t;}
}
