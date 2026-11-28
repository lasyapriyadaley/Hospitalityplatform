package com.ps016.room.config;

import com.ps016.room.security.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtService jwtService) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .addFilterBefore(
                new JwtFilter(jwtService),
                UsernamePasswordAuthenticationFilter.class
            )

            .authorizeHttpRequests(auth -> auth
            	    .requestMatchers("/actuator/**").permitAll()
            	    .requestMatchers("/api/rooms/**").permitAll()
            	    .anyRequest().authenticated()
            	);
        return http.build();
    }


    static class JwtFilter extends OncePerRequestFilter {

        private final JwtService jwtService;

        public JwtFilter(JwtService jwtService) {
            this.jwtService = jwtService;
        }

        @Override
        protected void doFilterInternal(
                HttpServletRequest request,
                HttpServletResponse response,
                FilterChain filterChain)
                throws ServletException, IOException {

            if (request.getRequestURI().startsWith("/api/rooms/")
                    || request.getRequestURI().equals("/api/rooms")) {

                filterChain.doFilter(request, response);
                return;
            }

            String authorization =
                    request.getHeader("Authorization");

            // Existing JWT code continues below...

            if (authorization == null ||
                    !authorization.startsWith("Bearer ")) {

                response.setStatus(
                        HttpServletResponse.SC_UNAUTHORIZED);

                response.setContentType("application/json");

                response.getWriter().write(
                        "{\"message\":\"Authorization token is required\"}"
                );

                return;
            }

            try {

                String token =
                        authorization.substring(7);

                var claims =
                        jwtService.parse(token);

                String username =
                        claims.getSubject();

                String role =
                        String.valueOf(
                                claims.get("role")
                        );

                SimpleGrantedAuthority authority =
                        new SimpleGrantedAuthority(
                                "ROLE_" + role
                        );

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                username,
                                null,
                                Collections.singletonList(authority)
                        );

                SecurityContextHolder
                        .getContext()
                        .setAuthentication(authentication);

                request.setAttribute(
                        "userId",
                        claims.get("userId")
                );

                request.setAttribute(
                        "role",
                        claims.get("role")
                );

                request.setAttribute(
                        "userName",
                        claims.get("name")
                );

                request.setAttribute(
                        "email",
                        claims.getSubject()
                );

                filterChain.doFilter(
                        request,
                        response
                );

            } catch (Exception e) {

                SecurityContextHolder.clearContext();

                response.setStatus(
                        HttpServletResponse.SC_UNAUTHORIZED
                );

                response.setContentType(
                        "application/json"
                );

                response.getWriter().write(
                        "{\"message\":\"Invalid or expired token\"}"
                );
            }
        }
    }
}