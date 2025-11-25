package edu.peer.skillexchange.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.*;

@Entity @Table(name="users")
public class User {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank @Column(unique=true)
  private String username;

  @NotBlank
  private String password;

  @NotBlank
  private String fullName;

  @Email @NotBlank
  private String email;

  private String bio;

  @ManyToMany
  @JoinTable(name="user_skills_teach",
      joinColumns=@JoinColumn(name="user_id"),
      inverseJoinColumns=@JoinColumn(name="skill_id"))
  private Set<Skill> teachSkills = new HashSet<>();

  @ManyToMany
  @JoinTable(name="user_skills_learn",
      joinColumns=@JoinColumn(name="user_id"),
      inverseJoinColumns=@JoinColumn(name="skill_id"))
  private Set<Skill> learnSkills = new HashSet<>();

  private String roles = "ROLE_USER";

  // getters/setters
  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public String getUsername(){return username;} public void setUsername(String v){this.username=v;}
  public String getPassword(){return password;} public void setPassword(String v){this.password=v;}
  public String getFullName(){return fullName;} public void setFullName(String v){this.fullName=v;}
  public String getEmail(){return email;} public void setEmail(String v){this.email=v;}
  public String getBio(){return bio;} public void setBio(String v){this.bio=v;}
  public Set<Skill> getTeachSkills(){return teachSkills;}
  public Set<Skill> getLearnSkills(){return learnSkills;}
  public String getRoles(){return roles;} public void setRoles(String v){this.roles=v;}
}
