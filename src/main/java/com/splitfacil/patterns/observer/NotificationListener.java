package com.splitfacil.patterns.observer;
import com.splitfacil.domain.Notification;
import com.splitfacil.repository.NotificationRepository;
import org.springframework.stereotype.Component;
import org.springframework.context.event.EventListener;
@Component
public class NotificationListener {
  private final NotificationRepository repo;
  public NotificationListener(NotificationRepository r){ this.repo = r; }
  @EventListener public void onExpense(Events.ExpenseRecorded e){
    var n = new Notification(); n.setGroupId(e.groupId()); n.setType("EXPENSE"); n.setMessage("Se registró un gasto ID="+e.expenseId());
    repo.save(n);
  }
  @EventListener public void onPaymentReq(Events.PaymentRequested e){
    var n = new Notification(); n.setGroupId(e.groupId()); n.setType("PAYMENT_REQ"); n.setMessage("Se generó un enlace de pago ID="+e.paymentId());
    repo.save(n);
  }
  @EventListener public void onPaymentDone(Events.PaymentCompleted e){
    var n = new Notification(); n.setGroupId(e.groupId()); n.setType("PAYMENT_DONE"); n.setMessage("Pago completado ID="+e.paymentId());
    repo.save(n);
  }
}
