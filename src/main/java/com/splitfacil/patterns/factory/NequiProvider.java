package com.splitfacil.patterns.factory;
import com.splitfacil.service.dto.PaymentRequest;
public class NequiProvider implements PaymentProvider {
  public String key(){ return "nequi"; }
  public String createPaymentLink(PaymentRequest req){
    return "https://nequi.example/link/" + req.groupId() + "/" + req.toMemberId() + "/" + req.amount();
  }
}
