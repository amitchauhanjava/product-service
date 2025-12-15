package com.ecom.category.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.List;

@Component
public class LoggedUserService {

    @Autowired
    private JwtUtil jwtUtil;

    private HttpServletRequest getCurrentRequest() {
        return ((ServletRequestAttributes) RequestContextHolder
                .getRequestAttributes())
                .getRequest();
    }

    // Get logged-in user's ID
    public Long getUserId() {
        HttpServletRequest request = getCurrentRequest();
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            return jwtUtil.extractUserId(token);  // ✅ use extractUserId
        }
        return null;
    }

    // Get username
    public String getUsername() {
        HttpServletRequest request = getCurrentRequest();
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            return jwtUtil.extractUsername(token);
        }
        return null;
    }

    // Get roles
    public List<String> getRoles() {
        HttpServletRequest request = getCurrentRequest();
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            return jwtUtil.extractRoles(token)
                    .stream().map(r -> r.getAuthority()).toList();
        }
        return List.of();
    }
}
