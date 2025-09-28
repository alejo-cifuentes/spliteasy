package com.splitfacil.service;
import com.splitfacil.domain.*; import com.splitfacil.repository.*; import com.splitfacil.patterns.strategy.*;
import com.splitfacil.patterns.observer.Events;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal; import java.util.*; import com.fasterxml.jackson.databind.ObjectMapper;
@Service
public class ExpenseService {
  private final ExpenseRepository expenseRepo; private final MemberRepository memberRepo;
  private final SplitStrategies strategies; private final ApplicationEventPublisher publisher; private final ObjectMapper om = new ObjectMapper();
  public ExpenseService(ExpenseRepository e, MemberRepository m, SplitStrategies s, ApplicationEventPublisher p){ this.expenseRepo=e; this.memberRepo=m; this.strategies=s; this.publisher=p; }
  @Transactional public Expense add(Long groupId, Long paidBy, BigDecimal amount, String desc, String strategy, Map<String,Object> params){
    var e = new Expense(); e.setGroupId(groupId); e.setPaidByMemberId(paidBy); e.setAmount(amount); e.setDescription(desc); e.setStrategy(strategy);
    try{ e.setDetailsJson(om.writeValueAsString(params==null?Map.of():params)); }catch(Exception ex){ e.setDetailsJson("{}"); }
    e = expenseRepo.save(e);
    publisher.publishEvent(new Events.ExpenseRecorded(groupId, e.getId()));
    return e;
  }
  public Map<Long, BigDecimal> computeShares(Long groupId, Expense e){
    var members = new LinkedHashMap<Long,String>(); for(var m: memberRepo.findByGroupId(groupId)) members.put(m.getId(), m.getName());
    Map<String,Object> params; try{ params = om.readValue(e.getDetailsJson(), Map.class);}catch(Exception ex){ params=Map.of(); }
    return strategies.get(e.getStrategy()).split(e.getAmount(), members, params);
  }
  public List<Expense> byGroup(Long groupId){ return expenseRepo.findByGroupId(groupId); }
}
