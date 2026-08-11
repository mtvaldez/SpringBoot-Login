package com.example.demo.security;


import java.time.Instant;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.exceptions.InvalidToken;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;


@Service
public class JwtService {
    
    @Value("${jwt.secret}")
    private String SECRET;

    @Value("${jwt.expiration}")
    private Long EXP_T;

    SecretKey key;

    @PostConstruct
    public void init(){
        this.key = Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    public String generateToken(String username, String role) {
        return Jwts.builder()
                .issuer("mamaguebo")
                .subject(username)
                .issuedAt(Date.from(Instant.now()))
                .expiration(Date.from(Instant.now().plusSeconds(EXP_T)))
                .claim("scope", role)
                .signWith(key , Jwts.SIG.HS256)
                .compact();
    }

    private Jws<Claims> readToken(String token) throws InvalidToken{
        try {
            
            return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token);

        } catch (JwtException e) {
            throw new InvalidToken("Invalid Token");
        } 
    }

    public String getSubject(String token) throws InvalidToken{
        return readToken(token).getPayload().getSubject();
    }

    public String getScope(String token) throws InvalidToken{
        return readToken(token).getPayload().get("scope", String.class);
    }

}
