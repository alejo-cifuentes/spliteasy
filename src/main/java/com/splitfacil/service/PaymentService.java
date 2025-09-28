package com.splitfacil.service;
import com.splitfacil.domain.*; import com.splitfacil.repository.*; import com.splitfacil.patterns.factory.*;
import com.splitfacil.service.dto.PaymentRequest; import com.splitfacil.patterns.observer.Events;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
@Service
public class PaymentService {
  private final PaymentRepository payRepo; private final PaymentProviderFactory factory; private final ApplicationEventPublisher publisher;
  public PaymentService(PaymentRepository p, PaymentProviderFactory f, ApplicationEventPublisher pub){ this.payRepo=p; this.factory=f; this.publisher=pub; }
  @Transactional public Payment createLink(Long groupId, Long fromId, Long toId, BigDecimal amount, String provider){
    var p = new Payment(); p.setGroupId(groupId); p.setFromMemberId(fromId); p.setToMemberId(toId); p.setAmount(amount); p.setProvider(provider);
    var link = factory.get(provider).createPaymentLink(new PaymentRequest(groupId, fromId, toId, amount)); p.setLink(link);
    p = payRepo.save(p); publisher.publishEvent(new Events.PaymentRequested(groupId, p.getId())); return p;
  }
  @Transactional public Payment complete(Long id){
    var p = payRepo.findById(id).orElseThrow(); p.setStatus("COMPLETED"); p = payRepo.save(p); publisher.publishEvent(new Events.PaymentCompleted(p.getGroupId(), p.getId())); return p;
  }
}
