package com.nikhil.hrm.config;

import com.nikhil.hrm.service.CustomUserDetailsService;
import com.nikhil.hrm.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

    @Component
    @RequiredArgsConstructor
    public class JwtFilter extends OncePerRequestFilter {


        private final JwtService jwtService;
        private final CustomUserDetailsService userService;

        @Override
        protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
                throws ServletException, IOException {

            String authHeader = request.getHeader("Authorization");

            if(authHeader == null ||
                    !authHeader.startsWith("Bearer ")){

                filterChain.doFilter(request,response);
                return;
            }

            String token = authHeader.substring(7);

            String email = jwtService.extractUsername(token);

            if(email!=null && SecurityContextHolder.getContext().getAuthentication()==null){

                UserDetails user = userService.loadUserByUsername(email);

                UsernamePasswordAuthenticationToken auth=
                        new UsernamePasswordAuthenticationToken(
                                user,
                                null,
                                user.getAuthorities()
                        );

                SecurityContextHolder
                        .getContext()
                        .setAuthentication(auth);

            }

            filterChain.doFilter(request,response);

        }
    }

