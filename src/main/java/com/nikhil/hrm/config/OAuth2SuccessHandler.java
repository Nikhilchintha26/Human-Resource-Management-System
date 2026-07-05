//package com.nikhil.hrm.config;
//
//import com.nikhil.hrm.entity.Role;
//import com.nikhil.hrm.entity.User;
//
//import com.nikhil.hrm.repository.UserRepo;
//import com.nikhil.hrm.service.JwtService;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.*;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.oauth2.core.user.OAuth2User;
//import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
//import org.springframework.stereotype.Component;
//
//import java.io.IOException;
//
//@Component
//@RequiredArgsConstructor
//public class OAuth2SuccessHandler
//        implements AuthenticationSuccessHandler {
//
//    private final UserRepo userRepository;
//    private final JwtService jwtService;
//
//    @Override
//    public void onAuthenticationSuccess(
//            HttpServletRequest request,
//            HttpServletResponse response,
//            Authentication authentication)
//            throws IOException, ServletException {
//
//        OAuth2User oauthUser =
//                (OAuth2User) authentication.getPrincipal();
//
//        String email =
//                oauthUser.getAttribute("email");
//
//        User user = userRepository
//                .findByEmail(email)
//                .orElseGet(() -> {
//
//                    User newUser = User.builder()
//                            .email(email)
//                            .username(email)
//                            .password("")
//                            .role(Role.EMPLOYEE)
//                            .build();
//
//                    return userRepository.save(newUser);
//
//                });
//
//        String jwt =
//                jwtService.generateToken(
//                        org.springframework.security.core.userdetails.User
//                                .builder()
//                                .username(user.getEmail())
//                                .password("")
//                                .roles(user.getRole().name())
//                                .build()
//                );
//
//        response.sendRedirect(
//                "http://localhost:3000/login-success?token="
//                        + jwt
//        );
//
//    }
//}
