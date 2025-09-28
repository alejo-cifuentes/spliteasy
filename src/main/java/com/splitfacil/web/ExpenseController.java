package com.splitfacil.web;
import com.splitfacil.domain.*; import com.splitfacil.repository.*; import com.splitfacil.service.*; import com.splitfacil.web.dto.*;
import jakarta.validation.Valid; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*;
import java.net.URI; import java.util.*; import java.math.BigDecimal;
@RestController @RequestMapping("/api/groups/{groupId}/expenses")
public class ExpenseController {
  private final ExpenseService expenseService; private final ExpenseRepository expenseRepo; private final BalanceService balanceService;
  public ExpenseController(ExpenseService es, ExpenseRepository er, BalanceService bs){ this.expenseService=es; this.expenseRepo=er; this.balanceService=bs; }
  @PostMapping public ResponseEntity<Expense> add(@PathVariable Long groupId, @Valid @RequestBody AddExpenseRequest req){
    var e = expenseService.add(groupId, req.paidByMemberId, req.amount, req.description, req.strategy, req.params);
    return ResponseEntity.created(URI.create("/api/groups/"+groupId+"/expenses/"+e.getId())).body(e);
  }
  @GetMapping public java.util.List<Expense> list(@PathVariable Long groupId){ return expenseRepo.findByGroupId(groupId); }
  @GetMapping("/balance") public java.util.List<BalanceService.Balance> balance(@PathVariable Long groupId){ return balanceService.compute(groupId); }
}
