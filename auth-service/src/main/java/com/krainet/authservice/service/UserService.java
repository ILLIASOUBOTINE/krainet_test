package com.krainet.authservice.service;

import com.krainet.authservice.dto.CreateUserDto;
import com.krainet.authservice.dto.UpdateUserDto;
import com.krainet.authservice.entity.Role;
import com.krainet.authservice.entity.User;


import java.util.Optional;


public interface UserService {
    Iterable<User> findAllUsers();

    Iterable<User> findUsersByRole(Role role);

    Optional<User> findUserById(Integer userId);

    User createUser(CreateUserDto newUserDto, Role role);

    void updateUser(Integer userId, UpdateUserDto updateUserDto);

    void deleteUser(Integer userId);

}
