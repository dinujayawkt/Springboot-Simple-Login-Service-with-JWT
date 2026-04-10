package com.example.demo.config;

import com.example.demo.security.JwtFilter;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.DefaultSecurityFilterChain;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Slf4j
@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtFilter JwtFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        try {
            
            log.info("Configuring security filter chain...");

            

            http
                    .csrf(csrf -> csrf.disable())
                    .authorizeHttpRequests(auth -> auth
                            .requestMatchers("/auth/login").permitAll()
                            .anyRequest().permitAll()
                    )
                    .addFilterBefore(JwtFilter, UsernamePasswordAuthenticationFilter.class);


            DefaultSecurityFilterChain var1 = http.build();
            return var1;

        } catch (Exception e) {
            log.error("Error configuring security filter chain: ");
            throw new RuntimeException(e);
            
        }
        

    }
}