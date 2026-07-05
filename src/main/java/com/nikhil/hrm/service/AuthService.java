package com.nikhil.hrm.service;

import com.nikhil.hrm.dto.AuthResponse;
import com.nikhil.hrm.dto.LoginRequest;
import com.nikhil.hrm.dto.RegisterRequest;
import com.nikhil.hrm.entity.Employee;
import com.nikhil.hrm.entity.Role;
import com.nikhil.hrm.entity.User;

import com.nikhil.hrm.repository.EmployeeRepo;
import com.nikhil.hrm.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepo userRepo;
    private final EmployeeRepo employeeRepo;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authManager;
    private final JwtService jwtService;

    public AuthResponse register(RegisterRequest request) {

        Employee employee = null;
        if (request.getEmployeeId() != null) {
            employee = employeeRepo.findById(request.getEmployeeId()).orElse(null);
        }

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(encoder.encode(request.getPassword()))
                .role(Role.EMPLOYEE)
                .employee(employee)
                .build();

        userRepo.save(user);

        var userDetails = org.springframework.security.core.userdetails.User
                .builder()
                .username(user.getEmail())
                .password(user.getPassword())
                .authorities(List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name())))
                .build();

        return new AuthResponse(jwtService.generateToken(userDetails));
    }

    public AuthResponse login(LoginRequest request) {

        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(), request.getPassword()));

        User user = userRepo.findByEmail(request.getEmail()).orElseThrow();

        var userDetails = org.springframework.security.core.userdetails.User
                .builder()
                .username(user.getEmail())
                .password(user.getPassword())
                .authorities(List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name())))
                .build();

        return new AuthResponse(jwtService.generateToken(userDetails));
    }
}