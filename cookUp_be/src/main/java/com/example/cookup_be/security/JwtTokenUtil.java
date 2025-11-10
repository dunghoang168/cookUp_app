package com.example.cookup_be.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtTokenUtil {

    // Ưu tiên đọc từ .env (JWT_SECRET), nếu không có thì lấy từ application.properties (jwt.secret)
    @Value("${jwt.secret:${JWT_SECRET}}")
    private String secretKey;

    private Key signingKey;

    @PostConstruct
    public void init() {
        if (secretKey == null || secretKey.isEmpty()) {
            throw new IllegalStateException("❌ JWT secret key is missing! Hãy thêm vào .env hoặc application.properties");
        }

        try {
            // Nếu key ở dạng Base64 thì decode
            byte[] decoded = Base64.getDecoder().decode(secretKey);
            this.signingKey = Keys.hmacShaKeyFor(decoded);
        } catch (IllegalArgumentException e) {
            // Nếu không phải Base64 thì dùng UTF-8 bytes
            this.signingKey = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
        }

        System.out.println("✅ JWT key loaded successfully (length: " + secretKey.length() + ")");
    }

    public String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 86400000)) // 1 ngày
                .signWith(signingKey, SignatureAlgorithm.HS256)
                .compact();
    }
}
