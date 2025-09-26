package com.krainet.authservice.dto;

import com.krainet.authservice.entity.Role;
import com.krainet.authservice.entity.User;

public record NewUserDto(
        Integer userId,
        String username,
        String email,
        String firstName,
        String lastName,
        Role role
    )
{
    public static NewUserDto fromEntity(User user) {
        return new NewUserDto(
                user.getUserId(),
                user.getUsername(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getRole()
        );
    }
}
