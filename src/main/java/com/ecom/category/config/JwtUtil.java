package com.ecom.category.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public List<SimpleGrantedAuthority> extractRoles(String token) {
        Claims claims = extractAllClaims(token);

        // If token contains single "role"
        String role = claims.get("role", String.class);
        if (role != null) {
            return List.of(new SimpleGrantedAuthority(role));
        }

        // If token contains "roles" array
        List<String> roles = claims.get("roles", List.class);
        if (roles != null) {
            return roles.stream().map(SimpleGrantedAuthority::new).toList();
        }

        // Default: no roles
        return List.of();
    }

    public boolean validateToken(String token) {
        try {
            extractAllClaims(token); // will throw exception if invalid
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public Long extractUserId(String token) {
        Claims claims = extractAllClaims(token);
        Object id = claims.get("userId");
        return (id != null) ? Long.parseLong(id.toString()) : null;
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .setSigningKey(secret.getBytes())
                .parseClaimsJws(token)
                .getBody();
    }
}
