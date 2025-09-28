package com.splitfacil.web.dto;
import jakarta.validation.constraints.NotBlank;
public class CreateGroupRequest { @NotBlank public String name; @NotBlank public String currency; }
