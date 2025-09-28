package com.splitfacil.web;
import com.splitfacil.domain.*; import com.splitfacil.repository.*; import com.splitfacil.service.*; import com.splitfacil.web.dto.*;
import jakarta.validation.Valid; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*;
import java.net.URI; import java.util.*;
@RestController @RequestMapping("/api/groups")
public class GroupController {
  private final GroupService groupService; private final GroupRepository groupRepo; private final MemberRepository memberRepo;
  public GroupController(GroupService gs, GroupRepository gr, MemberRepository mr){ this.groupService=gs; this.groupRepo=gr; this.memberRepo=mr; }
  @PostMapping public ResponseEntity<GroupEntity> create(@Valid @RequestBody CreateGroupRequest req){
    var g = groupService.create(req.name, req.currency); return ResponseEntity.created(URI.create("/api/groups/"+g.getId())).body(g);
  }
  @GetMapping public List<GroupEntity> all(){ return groupRepo.findAll(); }
  @PostMapping("/{id}/members") public GroupEntity addMembers(@PathVariable Long id, @Valid @RequestBody AddMembersRequest req){
    var list = new java.util.ArrayList<Member>(); for(var m: req.members){ var x=new Member(); x.setName(m.name); x.setEmail(m.email); list.add(x); }
    return groupService.addMembers(id, list);
  }
  @GetMapping("/{id}/members") public List<Member> members(@PathVariable Long id){ return memberRepo.findByGroupId(id); }
}
