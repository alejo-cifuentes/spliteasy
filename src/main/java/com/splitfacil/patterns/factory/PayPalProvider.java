package com.splitfacil.patterns.factory;
import com.splitfacil.service.dto.PaymentRequest;
public class PayPalProvider implements PaymentProvider {
  public String key(){ return "paypal"; }
  public String createPaymentLink(PaymentRequest req){
    return "https://paypal.example/pay?to=" + req.toMemberId() + "&amt=" + req.amount() + "&grp=" + req.groupId();
  }
}
