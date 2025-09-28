package com.splitfacil.web;
import com.splitfacil.repository.NotificationRepository;
import com.splitfacil.domain.Notification;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/groups/{groupId}/notifications")
public class NotificationController {
  private final NotificationRepository repo;
  public NotificationController(NotificationRepository r){ this.repo=r; }
  @GetMapping public List<Notification> list(@PathVariable Long groupId){ return repo.findByGroupId(groupId); }
}
