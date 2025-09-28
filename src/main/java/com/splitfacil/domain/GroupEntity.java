package com.splitfacil.domain;
import jakarta.persistence.*;
@Entity @Table(name="grp")
public class GroupEntity {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false) private String name;
  @Column(nullable=false) private String currency;
  public Long getId(){return id;} public String getName(){return name;} public String getCurrency(){return currency;}
  public void setName(String n){this.name=n;} public void setCurrency(String c){this.currency=c;}
}
