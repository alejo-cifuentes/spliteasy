package com.splitfacil.web;
import com.splitfacil.patterns.builder.ReportBuilder; import com.splitfacil.service.*; import com.splitfacil.repository.*; import com.splitfacil.domain.*;
import org.springframework.web.bind.annotation.*; import org.springframework.http.*;
@RestController @RequestMapping("/api/groups/{groupId}/report")
public class ReportController {
  private final GroupRepository groupRepo; private final MemberRepository memberRepo; private final ExpenseRepository expenseRepo; private final BalanceService balanceService;
  public ReportController(GroupRepository gr, MemberRepository mr, ExpenseRepository er, BalanceService bs){ this.groupRepo=gr; this.memberRepo=mr; this.expenseRepo=er; this.balanceService=bs; }
  @GetMapping(value="/csv", produces="text/csv")
  public ResponseEntity<String> csv(@PathVariable Long groupId){
    var g = groupRepo.findById(groupId).orElseThrow();
    var rb = new ReportBuilder().header("Grupo","Moneda").row(g.getName(), g.getCurrency()).header("Miembros","Email");
    for(var m: memberRepo.findByGroupId(groupId)){ rb.row(m.getName(), m.getEmail()); }
    rb.header("Gastos","Monto","Pagó","Estrategia");
    for(var e: expenseRepo.findByGroupId(groupId)){ rb.row(e.getDescription(), e.getAmount().toPlainString(), String.valueOf(e.getPaidByMemberId()), e.getStrategy()); }
    rb.header("Balance","Miembro","Pagado","Debe","Neto");
    for(var b: balanceService.compute(groupId)){ rb.row("", b.name, b.paid.toPlainString(), b.owes.toPlainString(), b.net.toPlainString()); }
    return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=report_"+groupId+".csv").body(rb.buildCsv());
  }
}
