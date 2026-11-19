package com.bookingcinema.api.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.bookingcinema.api.types.ParserJwtUserType;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

@Component
public class JwtDecoderTools {
    @Value("${jwt.token.secret}")
    public String secretKey;

    public ParserJwtUserType decodeJwtUser(String token) {
        Claims claims = Jwts.parserBuilder().setSigningKey(secretKey.getBytes()).build().parseClaimsJws(token)
                .getBody();
        ParserJwtUserType user = new ParserJwtUserType();

        user.setId(claims.getId());
        user.setName(claims.get("name", String.class));
        user.setId(claims.getId());
        user.setEmail(claims.getSubject());

        return user;
    }

}
