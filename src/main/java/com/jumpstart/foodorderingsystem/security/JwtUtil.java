package com.jumpstart.foodorderingsystem.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

/*
 * JwtUtil is responsible for
 * creating and validating JWT tokens.
 *
 * Think of it as the application's
 * ID card machine.
 *
 * Email
 * ↓
 * Create Token
 *
 * Token
 * ↓
 * Read Email
 *
 * Token
 * ↓
 * Check if expired
 */
@Component
public class JwtUtil {

    /*
     * Secret key from application.properties
     */
    @Value("${jwt.secret}")
    private String secret;

    /*
     * Token expiry time.
     */
    @Value("${jwt.expiration}")
    private long expiration;

    /*
     * SecretKey object used
     * by the JWT library.
     */
    private SecretKey key;

    /*
     * Runs automatically once
     * Spring creates this class.
     *
     * Converts our String secret
     * into a SecretKey.
     */
    @PostConstruct
    public void init() {

        key = Keys.hmacShaKeyFor(secret.getBytes());

    }

    /*
     * Create a JWT token.
     */
    public String generateToken(String email) {

        Date now = new Date();

        Date expiryDate =
                new Date(now.getTime() + expiration);

        return Jwts.builder()

                .subject(email)

                .issuedAt(now)

                .expiration(expiryDate)

                .signWith(key)

                .compact();

    }

    /*
     * Extract all information
     * inside the token.
     */
    public Claims getClaims(String token) {

        return Jwts.parser()

                .verifyWith(key)

                .build()

                .parseSignedClaims(token)

                .getPayload();

    }

    /*
     * Extract the user's email.
     */
    public String extractEmail(String token) {

        return getClaims(token).getSubject();

    }

    /*
     * Returns true if the token
     * has expired.
     */
    public boolean isTokenExpired(String token) {

        return getClaims(token)

                .getExpiration()

                .before(new Date());

    }

    /*
     * Returns true if
     * the token is still valid.
     */
    public boolean validateToken(String token) {

        return !isTokenExpired(token);

    }

}