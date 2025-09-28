package com.splitfacil.patterns.factory;
import com.splitfacil.service.dto.PaymentRequest;
public interface PaymentProvider {
  String key();
  String createPaymentLink(PaymentRequest req);
}
