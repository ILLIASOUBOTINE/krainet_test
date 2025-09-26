package com.krainet.authservice.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record UserEventDto (
    @NotBlank
    String action,
    @NotBlank
    String username,
    @NotBlank
    String password,
    @NotBlank
    String email,
    @NotEmpty
    List<@Email String> adminEmails
   ){
}
