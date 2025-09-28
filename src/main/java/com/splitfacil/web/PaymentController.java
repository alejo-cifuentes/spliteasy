package com.splitfacil.web;
import com.splitfacil.domain.*; import com.splitfacil.repository.*; import com.splitfacil.service.*; import com.splitfacil.web.dto.*;
import jakarta.validation.Valid; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*;
import java.net.URI;
@RestController @RequestMapping("/api/groups/{groupId}/payments")
public class PaymentController {
  private final PaymentService paymentService; private final PaymentRepository paymentRepo;
  public PaymentController(PaymentService ps, PaymentRepository pr){ this.paymentService=ps; this.paymentRepo=pr; }
  @PostMapping public ResponseEntity<Payment> create(@PathVariable Long groupId, @Valid @RequestBody CreatePaymentRequest req){
    var p = paymentService.createLink(groupId, req.fromMemberId, req.toMemberId, req.amount, req.provider);
    return ResponseEntity.created(URI.create("/api/groups/"+groupId+"/payments/"+p.getId())).body(p);
  }
  @PostMapping("/{id}/complete") public Payment complete(@PathVariable Long groupId, @PathVariable Long id){ return paymentService.complete(id); }
  @GetMapping public java.util.List<Payment> list(@PathVariable Long groupId){ return paymentRepo.findByGroupId(groupId); }
}
