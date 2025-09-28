package com.splitfacil.web.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
public class CreatePaymentRequest {
  @NotNull public Long fromMemberId;
  @NotNull public Long toMemberId;
  @NotNull public BigDecimal amount;
  @NotBlank public String provider; // paypal, nequi, stripe
}
