package com.splitfacil.domain;
import jakarta.persistence.*;
@Entity @Table(name="member_tbl", indexes={@Index(columnList="groupId")})
public class Member {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false) private Long groupId;
  @Column(nullable=false) private String name;
  @Column(nullable=false) private String email;
  public Long getId(){return id;} public Long getGroupId(){return groupId;}
  public String getName(){return name;} public String getEmail(){return email;}
  public void setGroupId(Long g){this.groupId=g;} public void setName(String n){this.name=n;} public void setEmail(String e){this.email=e;}
}
