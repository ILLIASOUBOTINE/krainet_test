package com.krainet.authservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateUserDto(
        @NotBlank(message = "Email обязателен")
        @Email(message = "Некорректный формат email")
        @Size(max = 255, message = "Email пользователя не более 255 символов")
        String email,

        @Size(max = 50, message = "First Name не более 50 символов")
        String firstName,
        @Size(max = 50, message = "Last Name не более 50 символов")
        String lastName
)
{ }
