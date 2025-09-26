package com.krainet.authservice.service;

import com.krainet.authservice.client.NotificationRestClient;
import com.krainet.authservice.dto.CreateUserDto;
import com.krainet.authservice.dto.UpdateUserDto;
import com.krainet.authservice.dto.UserEventDto;
import com.krainet.authservice.entity.Role;
import com.krainet.authservice.entity.User;
import com.krainet.authservice.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final NotificationRestClient notificationRestClient;

    @Override
    public Iterable<User> findAllUsers() {
        return this.userRepository.findAll();
    }

    @Override
    public Iterable<User> findUsersByRole(Role role) {
        return this.userRepository.findAllByRole(role);
    }

    @Override
    @Transactional
    public Optional<User> findUserById(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("Пользователь не найден"));
        return Optional.of(user);
    }

    @Override
    @Transactional
    public User createUser(CreateUserDto newUserDto, Role role) {

        // Проверка, что username ещё не занят
        if (this.userRepository.existsByUsername(newUserDto.username())) {
            throw new IllegalArgumentException("Пользователь с таким именем уже существует");
        }

        User user = new User();
        user.setUsername(newUserDto.username());
        user.setPassword(passwordEncoder.encode(newUserDto.password()));
        user.setEmail(newUserDto.email());
        user.setFirstName(newUserDto.firstName());
        user.setLastName(newUserDto.lastName());
        user.setRole(role != null ? role : Role.USER);

        // сохранение перед отправкой письма
        User savedUser = this.userRepository.save(user);

        // уведомляем админов
        this.notifyAdmins("Создан", savedUser);

        return savedUser;
    }

    @Override
    @Transactional
    public void updateUser(Integer userId, UpdateUserDto updateUserDto) {
         this.findUserById(userId)
                 .ifPresentOrElse(user -> {
                    if (updateUserDto.email() != null) user.setEmail(updateUserDto.email());
                    if (updateUserDto.firstName() != null) user.setFirstName(updateUserDto.firstName());
                    if (updateUserDto.lastName() != null) user.setLastName(updateUserDto.lastName());
                    this.notifyAdmins("Изменен", user);
                    }, () -> {
                     throw new NoSuchElementException("Пользователя с таким ID не существует");
                 });
    }

    @Override
    @Transactional
    public void deleteUser(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("Пользователя с таким ID не существует"));
        userRepository.deleteById(userId);
        this.notifyAdmins("Удалён", user);
    }

    private void notifyAdmins(String action, User user) {
        // отправка только при изменении пользователей "USER"
        boolean isRoleUser = user.getRole() == Role.USER;

        if (isRoleUser) {
            List<String> adminEmails = userRepository.findAllByRole(Role.ADMIN)
                    .stream()
                    .map(User::getEmail)
                    .toList();

            UserEventDto userEventDto = new UserEventDto(
                    action,
                    user.getUsername(),
                    user.getPassword(),
                    user.getEmail(),
                    adminEmails
            );
            notificationRestClient.sendEmailUserEventToAdmins(userEventDto);
        }
    }
}
