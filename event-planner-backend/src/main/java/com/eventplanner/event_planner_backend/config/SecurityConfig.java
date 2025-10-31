package com.eventplanner.event_planner_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // Best practice for hashing passwords
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable) // Disable CSRF for REST APIs
            
            .authorizeHttpRequests(auth -> auth
                // Allow public access to Auth endpoints for Signup/Login
                .requestMatchers("/api/auth/**").permitAll() 
                
                // ONLY Admins can access /api/admin endpoints (Event CRUD)
                .requestMatchers("/api/admin/**").hasRole("ADMIN") 
                
                // All other API requests require authenticated user (USER or ADMIN)
                .requestMatchers("/api/**").hasAnyRole("USER", "ADMIN")
                
                // Require authentication for all remaining requests
                .anyRequest().authenticated()
            )
            
            // Use HTTP Basic Authentication (Fastest for this deadline)
            .httpBasic(httpBasic -> httpBasic.realmName("Event Planner")); 

        return http.build();
    }
}
