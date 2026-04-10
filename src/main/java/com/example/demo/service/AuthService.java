package com.example.demo.service;


import com.example.demo.entity.User;
import com.example.demo.model.LoginRequest;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;



    public String login(LoginRequest request) {

        try {

            log.info("Attempting login for user: {}", request.getUsername());
            User user = userRepository.findByUsername(request.getUsername())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

            if (!user.getPassword().equals(request.getPassword())) {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid password");
            }

            //generate the token return t to the display
            String var1 = jwtUtil.generateToken(user.getUsername());

            return var1;
        }catch (ResponseStatusException e){
            log.error("Login failed for user: {}. Reason: {}", request.getUsername(), e.getReason());
            throw e;
        }catch (Exception e){
            log.error("An unexpected error occurred during login for user: {}. Error: {}", request.getUsername(), e.getMessage());
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred during login");
        }
    }
}
