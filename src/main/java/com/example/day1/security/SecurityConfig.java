package com.example.day1.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    @Bean
    SecurityFilterChain securityFilterChain(final HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth
                        .anyRequest()
                        .permitAll()
                )
                .csrf(csrf -> csrf.disable())
                .formLogin(form -> form.disable())   // disable login page
                .httpBasic(httpBasic -> httpBasic.disable());         // enable basic auth
        return http.build();
    }
}