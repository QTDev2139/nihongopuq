package com.nihongopuq.identity_server.security.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    private Key getSigningKey() {
        byte[] keyBytes = Base64.getDecoder().decode(secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .setClaims(claims)      // Thêm dữ liệu tùy chỉnh
                .setSubject(subject)    // Đưa username vào sub
                .setIssuedAt(new Date(System.currentTimeMillis()))  // Thiết lập thời điểm tạo
                .setExpiration(new Date(System.currentTimeMillis() + expiration )) // Thiết lập thời điểm hết hạn
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)    // Ký JWT bằng secret key
                .compact();     // Chuyển thành chuỗi JWT hoàn chỉnh
    }

    // Create token
    // Giả sử AuthController truyền vào một UserDetails: username = "admin"; role = "ROLE_ADMIN"
    public String generateToken(UserDetails userDetails) {

        // Hiện tại chưa đauw role vào JWT vì claims đang là một HashMap rỗng
        Map<String, Object> claims = new HashMap<>();
        // You can add role: claims.put("roles", userDetails.getAuthorities()));
        return createToken(claims, userDetails.getUsername());
    }


    // Get userName to token
    public String extractUsername(String token) {
        return extractClaims(token, Claims::getSubject);
    }

    public <T> T extractClaims(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // Check token exprire
    public Boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExprired(token));
    }

    private Boolean isTokenExprired(String token) {
        Date expiration = extractClaims(token, Claims::getExpiration);
        return expiration.before(new Date());
    }
}

// JwtService: Tạo JWT, đọc thông tin từ JWT, kiểm tra chữ ký và thời hạn sử dụng của token.