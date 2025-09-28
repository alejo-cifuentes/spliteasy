package com.splitfacil.service;
import com.splitfacil.domain.*; import com.splitfacil.repository.*;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.util.*;
@Service
public class GroupService {
  private final GroupRepository groupRepo; private final MemberRepository memberRepo;
  public GroupService(GroupRepository g, MemberRepository m){ this.groupRepo=g; this.memberRepo=m; }
  @Transactional public GroupEntity create(String name, String currency){
    var g = new GroupEntity(); g.setName(name); g.setCurrency(currency); return groupRepo.save(g);
  }
  @Transactional public GroupEntity addMembers(Long groupId, List<Member> list){
    groupRepo.findById(groupId).orElseThrow();
    for(Member m: list){ m.setGroupId(groupId); memberRepo.save(m); }
    return groupRepo.findById(groupId).orElseThrow();
  }
  public List<Member> members(Long groupId){ return memberRepo.findByGroupId(groupId); }
  public List<GroupEntity> all(){ return groupRepo.findAll(); }
}
