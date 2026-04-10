package com.example.demo.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

import java.util.Date;



@Slf4j
@Component
public class JwtUtil {


    //read value from application.properties file
    @Value("${jwt.secret}")
    private String secret;


    //read value from  application.properties file
    @Value("${jwt.expiration}")
    private long expirationMs;


    //function for convert given  string for secret key
    private SecretKey getSigningKey() {
        // HS256 requires at least 32 bytes of key material.
        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }


    //token generation
    public String generateToken(String username) {

          try{

              log.info("Generating JWT token for user: {}", username);
              String var1 = Jwts.builder()
                      .setSubject(username)
                      .setIssuedAt(new Date())
                      .setExpiration(new Date(System.currentTimeMillis() + expirationMs))
                      .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                      .compact();
              return var1;

          }catch (Exception e){

              log.error("Error generating JWT token: {}", e.getMessage());
              e.printStackTrace();
              return null;
          }
    }



    //function for extract name..
    public String extractUsername(String token) {

        try{

            log.info("Extracting username from JWT token");
            String var2 = Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject();
            return var2;
        }catch (Exception e){
            log.error("Error extracting username from JWT token: {}", e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}