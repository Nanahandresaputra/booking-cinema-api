package com.bookingcinema.api.utils;

import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.bookingcinema.api.types.ParserJwtUserType;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

@Component
public class JwtDecoderTools {
    @Value("${jwt.token.secret}")
    public String secretKey;

    public static String getAuthorizationHeader() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            return null;
        }
        return attributes.getRequest().getHeader("Authorization").replace("Bearer ", "");
    }

    public ParserJwtUserType decodeJwtUser() {

        String token = getAuthorizationHeader();

        Claims claims = Jwts.parserBuilder().setSigningKey(secretKey).build().parseClaimsJws(token)
                .getBody();
        ParserJwtUserType user = new ParserJwtUserType();

        user.setId(claims.getId());
        user.setName(claims.get("name", String.class));
        user.setId(claims.getId());
        user.setEmail(claims.getSubject());

        return user;
    }

}
