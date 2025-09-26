package com.krainet.authservice.controller;

import com.krainet.authservice.entity.Role;
import com.krainet.authservice.entity.User;
import com.krainet.authservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("auth/users")
public class UsersController {

    private final UserService userService;

    @GetMapping("/list")
    public Iterable<User> findUsers() {
        return this.userService.findAllUsers();
    }

    @GetMapping("/list/{role}")
    public Iterable<User> findUsersByRole(@PathVariable Role role) {
        return this.userService.findUsersByRole(role);
    }
}
