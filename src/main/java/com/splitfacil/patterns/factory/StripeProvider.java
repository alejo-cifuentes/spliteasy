package com.splitfacil.patterns.factory;
import com.splitfacil.service.dto.PaymentRequest;
public class StripeProvider implements PaymentProvider {
  public String key(){ return "stripe"; }
  public String createPaymentLink(PaymentRequest req){
    return "https://stripe.example/checkout?g=" + req.groupId() + "&u=" + req.toMemberId() + "&a=" + req.amount();
  }
}
