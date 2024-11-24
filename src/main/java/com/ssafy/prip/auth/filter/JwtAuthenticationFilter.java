package com.ssafy.prip.auth.filter;

import com.ssafy.prip.auth.application.UserDetailsServiceImpl;
import com.ssafy.prip.jwt.application.JwtService;
import com.ssafy.prip.jwt.application.JwtValidator;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.filter.OncePerRequestFilter;

@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtValidator jwtValidator;
    private final JwtService jwtService;
    private final UserDetailsServiceImpl userDetailsService; // 사용자 정보 서비스

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        // 특정 URL을 필터링하지 않도록 설정
        String path = request.getRequestURI();
        return path.equals("/api/auth/sign-in") ||
                path.equals("/api/auth/sign-up") ||
                path.equals("/api/auth/refresh");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // 모든 헤더 출력 (디버깅용)
        System.out.println("=== Request Headers ===");
        request.getHeaderNames().asIterator().forEachRemaining(headerName -> {
            System.out.println(headerName + ": " + request.getHeader(headerName));
        });
        System.out.println("=======================");

        try {
            // 헤더에서 토큰을 가져옴
            String token = resolveToken(request);
            System.out.println(jwtValidator.validateToken(token));
            System.out.println(jwtService.extractId(token));

            if (token != null && jwtValidator.validateToken(token)) {
                // 토큰에서 사용자 ID 추출
                String userId = jwtService.extractId(token);

                // 사용자 정보 조회
                UserDetails userDetails = userDetailsService.loadUserByUsername(userId);

                // 인증 객체 생성 및 SecurityContext에 설정
                UsernamePasswordAuthenticationToken authenticationToken =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }

            // 다음 필터로 요청 전달
            filterChain.doFilter(request, response);
        } catch (ExpiredJwtException e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // 401
            response.getWriter().write("Token expired");
        } catch (MalformedJwtException | IllegalArgumentException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST); // 400
            response.getWriter().write("Invalid token");
        } catch (JwtException e) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN); // 403
            response.getWriter().write("Authentication failed");
        }
    }

    // 헤더에서 Bearer 토큰 추출
    private String resolveToken(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
}
