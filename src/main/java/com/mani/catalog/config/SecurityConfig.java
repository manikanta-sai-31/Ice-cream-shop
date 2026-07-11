package com.mani.catalog.config;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;
@Configuration
public class SecurityConfig {
    @Bean
    public UserDetailsService userDetailsService() {
        // 1. Create a user object with a username, password, and role
        UserDetails admin = User.withDefaultPasswordEncoder()
                .username("admin")      // The login name
                .password("password123") // The login password
                .roles("ADMIN")          // The "Badge" that gives special access
                .build();

        // 2. Give this user to Spring's "User Manager"
        return new InMemoryUserDetailsManager(admin);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // Use the new "Customizer" syntax
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/ice-creams/admin/**").hasRole("ADMIN")
                        .anyRequest().permitAll()
                )
                .httpBasic(Customizer.withDefaults()); // Standard for Basic Auth

        return http.build();
    }
}