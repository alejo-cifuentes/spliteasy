package com.splitfacil.domain;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="notification", indexes={@Index(columnList="groupId")})
public class Notification {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false) private Long groupId;
  @Column(nullable=false) private String type;
  @Column(nullable=false, length=2000) private String message;
  @Column(nullable=false) private Instant atTime = Instant.now();
  public Long getId(){return id;} public Long getGroupId(){return groupId;} public String getType(){return type;}
  public String getMessage(){return message;} public Instant getAtTime(){return atTime;}
  public void setGroupId(Long v){groupId=v;} public void setType(String v){type=v;} public void setMessage(String v){message=v;}
}
