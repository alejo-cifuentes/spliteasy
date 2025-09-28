package com.splitfacil.service.dto;
import java.math.BigDecimal;
public record PaymentRequest(Long groupId, Long fromMemberId, Long toMemberId, BigDecimal amount) {}
