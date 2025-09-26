package com.krainet.authservice.controller;

import com.krainet.authservice.dto.UpdateUserDto;
import com.krainet.authservice.entity.User;
import com.krainet.authservice.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.NoSuchElementException;

@RestController
@RequiredArgsConstructor
@RequestMapping("auth/user/{userId:\\d+}")
public class UserController {

    private final UserService userService;

    @ModelAttribute("user")
    public User getUser(@PathVariable("userId") int userId ) {
        return this.userService.findUserById(userId)
                .orElseThrow(() -> new NoSuchElementException("Пользователь не найден"));
    }


    @GetMapping()
    @PreAuthorize("hasRole('ADMIN') or #user.username == authentication.name")
    public User findUserById(@ModelAttribute("user") User user) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        System.out.println(user);
        System.out.println(auth.getPrincipal());
        return user;
    }

    @PatchMapping()
    @PreAuthorize("hasRole('ADMIN') or #user.username == authentication.name")
    public ResponseEntity<?> updateUser(@PathVariable("userId") int userId,
                                        @Valid @RequestBody UpdateUserDto updateUserDto,
                                        @ModelAttribute("user") User user,
                                        BindingResult bindingResult) throws BindException {

        if (bindingResult.hasErrors()) {
            if(bindingResult instanceof BindException exception) {
                throw exception;
            }else {
                throw new BindException(bindingResult);
            }
        }else {
            this.userService.updateUser(userId, updateUserDto);
            return ResponseEntity.noContent().build();
        }
    }

    @DeleteMapping()
    @PreAuthorize("hasRole('ADMIN') or #user.username == authentication.name")
    public ResponseEntity<Void>  deleteUser(@PathVariable("userId") int userId,
                                            @ModelAttribute("user") User user) {
        this.userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ProblemDetail> handleNoSuchElementException(NoSuchElementException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage()));
    }
}
