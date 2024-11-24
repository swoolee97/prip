package com.ssafy.prip.global.config;

import com.ssafy.prip.auth.application.UserDetailsServiceImpl;
import com.ssafy.prip.auth.filter.CustomAuthenticationEntryPoint;
import com.ssafy.prip.auth.filter.JwtAuthenticationFilter;
import com.ssafy.prip.jwt.application.JwtService;
import com.ssafy.prip.jwt.application.JwtValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandlerImpl;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtValidator jwtValidator;
    private final JwtService jwtService;
    private final UserDetailsServiceImpl userDetailsService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable) // CSRF 비활성화
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/**").permitAll()
                        .requestMatchers("/api/auth/sign-in", "/api/auth/sign-up").permitAll() // 로그인, 회원가입 허용
                        .requestMatchers("/api/auth/logout", "/api/users/**").authenticated() // 인증 필요
                        .requestMatchers("/api/festival").permitAll()
                        .requestMatchers("/api/login", "/api/register").permitAll() // 로그인, 회원가입 허용
                        .requestMatchers("/api/auth/logout", "/api/users/**")

                        .authenticated() // 로그아웃, users 하위 api는 인증 필요
                        .anyRequest().authenticated() // 나머지 요청 인증 필요
                )
                .addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);

        // 예외 처리 핸들러
        http.exceptionHandling(manager -> manager
                .authenticationEntryPoint(new CustomAuthenticationEntryPoint())
                .accessDeniedHandler(new AccessDeniedHandlerImpl()));

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration)
            throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    // JwtAuthenticationFilter를 스프링 빈으로 등록
    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter() {
        return new JwtAuthenticationFilter(jwtValidator, jwtService, userDetailsService);
    }

    // CORS 설정 추가
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.addAllowedOrigin("http://localhost:5173"); // 허용할 Origin
        configuration.addAllowedHeader("*"); // 허용할 Header
        configuration.addAllowedMethod("*"); // 허용할 HTTP Method
        configuration.setAllowCredentials(true); // 자격 증명 허용 (withCredentials)
        configuration.addExposedHeader("Authorization"); // 클라이언트에 노출할 헤더 추가

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration); // 모든 경로에 대해 CORS 설정 적용
        return source;
    }
}
