package com.splitfacil.service;
import com.splitfacil.domain.*; import com.splitfacil.repository.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal; import java.util.*;
@Service
public class BalanceService {
  private final ExpenseService expenseService; private final MemberRepository memberRepo;
  public BalanceService(ExpenseService e, MemberRepository m){ this.expenseService=e; this.memberRepo=m; }
  public static class Balance { public Long memberId; public String name; public BigDecimal paid=BigDecimal.ZERO; public BigDecimal owes=BigDecimal.ZERO; public BigDecimal net=BigDecimal.ZERO; }
  public List<Balance> compute(Long groupId){
    Map<Long, Balance> map = new LinkedHashMap<>();
    for(var m: memberRepo.findByGroupId(groupId)){ var b=new Balance(); b.memberId=m.getId(); b.name=m.getName(); map.put(m.getId(), b); }
    for(var e: expenseService.byGroup(groupId)){
      map.get(e.getPaidByMemberId()).paid = map.get(e.getPaidByMemberId()).paid.add(e.getAmount());
      var shares = expenseService.computeShares(groupId, e);
      for(var entry: shares.entrySet()){
        var b = map.get(entry.getKey());
        b.owes = b.owes.add(entry.getValue());
      }
    }
    for(var b: map.values()){ b.net = b.paid.subtract(b.owes); }
    return new java.util.ArrayList<>(map.values());
  }
}
