package com.splitfacil.web.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;
public class AddMembersRequest {
  @NotEmpty public List<MemberDto> members;
  public static class MemberDto { @NotEmpty public String name; @Email public String email; }
}
