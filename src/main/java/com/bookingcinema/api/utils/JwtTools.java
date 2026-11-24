package com.bookingcinema.api.utils;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtTools {

    @Value("${jwt.token.secret}")
    public String secretKey;

    @Value("${jwt.token.expires}")
    public int expireMinute;

    public String generateToken(String username, String name, String userId) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", userId);
        claims.put("name", name);
        return createToken(claims, username);

    }

    private String createToken(Map<String, Object> claims, String username) {

        long nowMillis = System.currentTimeMillis();
        Date now = new Date(nowMillis);

        // 30 menit = 1800000 milidetik
        long expiryMillis = nowMillis + (1000 * 60 * expireMinute);
        Date validity = new Date(expiryMillis);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(now)
                .setExpiration(validity)
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Key getSignKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    @SuppressWarnings("null")
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    @SuppressWarnings("null")
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .setAllowedClockSkewSeconds(60)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public Boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        // Lakukan trim dan pastikan tidak sensitif terhadap huruf kapital
        boolean isUsernameMatch = username.trim().equalsIgnoreCase(userDetails.getUsername().trim());

        return (isUsernameMatch && !isTokenExpired(token));
    }

}
