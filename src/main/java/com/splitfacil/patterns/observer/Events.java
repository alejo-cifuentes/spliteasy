package com.splitfacil.patterns.observer;
public class Events {
  public record ExpenseRecorded(Long groupId, Long expenseId) {}
  public record PaymentRequested(Long groupId, Long paymentId) {}
  public record PaymentCompleted(Long groupId, Long paymentId) {}
}
