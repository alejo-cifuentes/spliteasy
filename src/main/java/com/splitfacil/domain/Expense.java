package com.splitfacil.domain;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
@Entity @Table(name="expense", indexes={@Index(columnList="groupId")})
public class Expense {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false) private Long groupId;
  @Column(nullable=false) private Long paidByMemberId;
  @Column(nullable=false) private BigDecimal amount;
  @Column(nullable=false) private String description;
  @Column(nullable=false) private String strategy; // equal, percentage, items
  @Column(length=4000) private String detailsJson; // params for strategy
  @Column(nullable=false) private Instant atTime = Instant.now();
  public Long getId(){return id;} public Long getGroupId(){return groupId;} public Long getPaidByMemberId(){return paidByMemberId;}
  public BigDecimal getAmount(){return amount;} public String getDescription(){return description;}
  public String getStrategy(){return strategy;} public String getDetailsJson(){return detailsJson;} public Instant getAtTime(){return atTime;}
  public void setGroupId(Long v){groupId=v;} public void setPaidByMemberId(Long v){paidByMemberId=v;}
  public void setAmount(BigDecimal v){amount=v;} public void setDescription(String v){description=v;}
  public void setStrategy(String v){strategy=v;} public void setDetailsJson(String v){detailsJson=v;}
}
