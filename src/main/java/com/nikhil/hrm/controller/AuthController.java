package com.nikhil.hrm.controller;

import com.nikhil.hrm.dto.AuthResponse;
import com.nikhil.hrm.dto.LoginRequest;
import com.nikhil.hrm.dto.RegisterRequest;
import com.nikhil.hrm.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return service.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return service.login(request);
    }
}
