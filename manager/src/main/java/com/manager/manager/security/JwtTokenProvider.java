package com.manager.manager.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenProvider {

    // Chuỗi mã hóa bí mật (Phải dài tối thiểu 256-bit)
    private final String JWT_SECRET = "Chuoigaubimatquanlynhansutoi thieuhai_nam_sau_ky_tu_2026";
    private final long JWT_EXPIRATION = 86400000L; // Token có hiệu lực trong 1 ngày
    private final Key key = Keys.hmacShaKeyFor(JWT_SECRET.getBytes());

    // Tạo mã Token từ thông tin đăng nhập thành công
    public String generateToken(Authentication authentication) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + JWT_EXPIRATION);

        return Jwts.builder()
                .setSubject(userDetails.getUsername())
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // Trích xuất Email từ Token nhận được
    public String getEmailFromJWT(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject();
    }

    // Kiểm tra tính hợp lệ của mã Token
    public boolean validateToken(String authToken) {
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(authToken);
            return true;
        } catch (JwtException | IllegalArgumentException ex) {
            return false;
        }
    }
}