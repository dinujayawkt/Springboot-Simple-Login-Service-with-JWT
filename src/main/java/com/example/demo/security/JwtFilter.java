package com.example.demo.security;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import lombok.RequiredArgsConstructor;

import java.io.IOException;


@Slf4j
@Log
@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;




    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")) {

            String token = header.substring(7);

            try {
                jwtUtil.extractUsername(token);
                log.info("JWT token is valid for request: " + request.getRequestURI());
            } catch (Exception e) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                log.info("Invalid JWT token for request: " + request.getRequestURI() + " with error: " + e.getMessage());
                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}