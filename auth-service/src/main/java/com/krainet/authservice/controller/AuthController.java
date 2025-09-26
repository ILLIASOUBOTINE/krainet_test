package com.krainet.authservice.controller;

import com.krainet.authservice.dto.CreateUserDto;
import com.krainet.authservice.dto.JwtResponse;
import com.krainet.authservice.dto.LoginRequest;
import com.krainet.authservice.dto.NewUserDto;
import com.krainet.authservice.entity.User;
import com.krainet.authservice.security.JwtUtil;
import com.krainet.authservice.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Map;


@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest request) {
        try {
            Authentication auth = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.username(), request.password()));
            return ResponseEntity.ok(new JwtResponse(jwtUtil.generateToken(auth.getName())));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @PostMapping("/create")
    public ResponseEntity<?> createUser(@Valid @RequestBody CreateUserDto newUserDto,
                                        BindingResult bindingResult,
                                        UriComponentsBuilder uriBuilder) throws BindException {
        if (bindingResult.hasErrors()) {
            throw new BindException(bindingResult);
        }

        User user = this.userService.createUser(newUserDto,null);
        return ResponseEntity
                .created(uriBuilder
                        .replacePath("/auth/users/{userId}")
                        .build(Map.of("userId",user.getUserId())))
                .body(NewUserDto.fromEntity(user));

    }
}
