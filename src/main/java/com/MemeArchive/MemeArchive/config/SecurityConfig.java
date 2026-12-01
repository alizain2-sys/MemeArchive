package com.MemeArchive.MemeArchive.config;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth
                // 1. Public static frontend files & pages (admin.html removed!)
                .requestMatchers(
                    "/", "/index.html", "/explore.html", "/meme.html",
                    "/timeline.html", "/chatbot.html", "/login.html",
                    "/register.html", "/css/**", "/js/**", "/images/**"
                ).permitAll()

                // 2. Restrict admin dashboard page strictly to ADMIN role
                .requestMatchers("/admin.html").hasRole("ADMIN")

                // 3. Public authentication, AI Historian chat & health check endpoints
                .requestMatchers("/api/auth/**", "/api/chat", "/api/test").permitAll()

                // 4. Public read-only archive browsing & live favourite counts
                .requestMatchers(HttpMethod.GET, "/api/memes/**", "/api/categories/**", "/api/favourites/counts").permitAll()

                // 5. Admin-only write operations
                .requestMatchers(HttpMethod.POST, "/api/memes/**", "/api/categories/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/memes/**", "/api/categories/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/memes/**", "/api/categories/**").hasRole("ADMIN")

                // 6. Any other endpoint requires being logged in
                .anyRequest().authenticated()
            )

            .exceptionHandling(ex -> ex
                .authenticationEntryPoint((request, response, authException) -> {
                    if (request.getRequestURI().endsWith(".html")) {
                        response.sendRedirect("/login.html");
                        return;
                    }
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.setContentType("application/json");
                    response.getWriter().write("{\"error\": \"Authentication required. Please log in.\"}");
                })
                .accessDeniedHandler((request, response, accessDeniedException) -> {
                    if (request.getRequestURI().endsWith(".html")) {
                        response.sendRedirect("/index.html");
                        return;
                    }
                    response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                    response.setContentType("application/json");
                    response.getWriter().write("{\"error\": \"Admin clearance required for this action.\"}");
                })
            );

        return http.build();
    }
}