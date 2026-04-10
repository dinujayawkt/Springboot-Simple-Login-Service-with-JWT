package com.example.demo.controller;


import com.example.demo.model.LoginRequest;
import com.example.demo.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {


    private final AuthService authService;






    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        try {
            log.info("Received login request for username: " + request.getUsername());

            String var1 = authService.login(request);
            return var1;

        } catch (Exception e) {
            log.debug("Login failed for username: " + request.getUsername() + " with error: " + e.getMessage());
            throw new RuntimeException("Login failed: " + e.getMessage(), e);
        }



    }


}
