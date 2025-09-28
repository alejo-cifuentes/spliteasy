package com.splitfacil.web.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Map;
public class AddExpenseRequest {
  @NotBlank public String description;
  @NotNull public BigDecimal amount;
  @NotNull public Long paidByMemberId;
  @NotBlank public String strategy; // equal, percentage, items
  public Map<String,Object> params; // details
}
