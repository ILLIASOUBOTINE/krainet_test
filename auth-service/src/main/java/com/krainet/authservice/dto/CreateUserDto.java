package com.krainet.authservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateUserDto(
        @NotBlank(message = "Имя пользователя не может быть пустым")
        @Size(min = 1, max = 50, message = "Имя пользователя должно быть от 1 до 50 символов")
        String username,

        @NotBlank(message = "Пароль обязателен")
        @Size(max = 100, message = "Пароль должен быть не более 100 символов")
        String password,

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
