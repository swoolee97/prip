package com.ssafy.prip.jwt.application;

import io.jsonwebtoken.Claims;
import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

@Component
public class JwtService {
    private final JwtProvider jwtProvider;
    private final JwtValidator jwtValidator;

    public JwtService(JwtProvider jwtProvider, JwtValidator jwtValidator) {
        this.jwtProvider = jwtProvider;
        this.jwtValidator = jwtValidator;
    }

    public Authentication getAuthentication(String accessToken) {
        Claims claims = jwtValidator.parseClaims(accessToken);

        if (claims.get("auth") == null) {
            throw new RuntimeException("권한 정보가 없는 토큰입니다.");
        }

        Collection<? extends GrantedAuthority> authorities =
                Arrays.stream(claims.get("auth").toString().split(","))
                        .map(SimpleGrantedAuthority::new)
                        .collect(Collectors.toList());

        UserDetails principal = new User(claims.getSubject(), "", authorities);
        return new UsernamePasswordAuthenticationToken(principal, "", authorities);
    }

    public String extractEmail(String token) {
        Claims claims = jwtValidator.parseClaims(token);
        return claims.getSubject();
    }
}

