package com.splitfacil.domain;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
@Entity @Table(name="payment", indexes={@Index(columnList="groupId")})
public class Payment {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false) private Long groupId;
  @Column(nullable=false) private Long fromMemberId;
  @Column(nullable=false) private Long toMemberId;
  @Column(nullable=false) private BigDecimal amount;
  @Column(nullable=false) private String provider; // paypal, nequi, stripe
  private String link;
  @Column(nullable=false) private String status = "REQUESTED"; // REQUESTED, COMPLETED
  @Column(nullable=false) private Instant atTime = Instant.now();
  public Long getId(){return id;} public Long getGroupId(){return groupId;} public Long getFromMemberId(){return fromMemberId;}
  public Long getToMemberId(){return toMemberId;} public BigDecimal getAmount(){return amount;} public String getProvider(){return provider;}
  public String getLink(){return link;} public String getStatus(){return status;} public Instant getAtTime(){return atTime;}
  public void setGroupId(Long v){groupId=v;} public void setFromMemberId(Long v){fromMemberId=v;}
  public void setToMemberId(Long v){toMemberId=v;} public void setAmount(BigDecimal v){amount=v;}
  public void setProvider(String v){provider=v;} public void setLink(String v){link=v;} public void setStatus(String v){status=v;}
}
