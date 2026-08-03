package com.example.timetrip.global.config;

import com.example.timetrip.global.jwt.BlacklistTokenRepository;
import com.example.timetrip.global.jwt.JwtAuthenticationFilter;
import com.example.timetrip.global.jwt.JwtProvider;
import com.example.timetrip.global.oauth2.CustomOAuth2UserService;
import com.example.timetrip.global.oauth2.OAuth2SuccessHandler;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Slf4j
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtProvider jwtProvider;
    private final BlacklistTokenRepository blacklistTokenRepository;
    private final CustomOAuth2UserService customOAuth2UserService;
    private final OAuth2SuccessHandler oAuth2SuccessHandler;

    @Value("${app.security.allow-test-user:false}")
    private boolean allowTestUser;

    private static final String[] WHITELIST = {
            "/swagger-ui/**",
            "/v3/api-docs/**",
            "/swagger-ui.html",
            "/auth/token",
            "/oauth2/**",
            "/login/oauth2/**",
            "/login",
            "/home"
    };

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))
                .authorizeHttpRequests(auth -> {
                    auth.requestMatchers(WHITELIST).permitAll();
                    auth.requestMatchers(HttpMethod.GET, "/api/spots", "/api/spots/*", "/api/spots/*/stories").permitAll();
                    if (allowTestUser) {
                        auth.requestMatchers(
                                "/api/spots/*/collection-items",
                                "/api/spots/*/collection-items/**",
                                "/api/selfie-photos/**"
                        ).permitAll();
                    }
                    auth.anyRequest().authenticated();
                })
                .oauth2Login(oauth2 -> oauth2
                        .userInfoEndpoint(endpoint ->
                                endpoint.userService(customOAuth2UserService))
                        .successHandler(oAuth2SuccessHandler)
                        .failureHandler((request, response, exception) -> {
                            log.error("OAuth2 로그인 실패: {}", exception.getMessage(), exception);
                            response.setStatus(400);
                            response.setContentType(MediaType.APPLICATION_JSON_VALUE + ";charset=UTF-8");
                            java.util.Map<String, Object> body = new java.util.LinkedHashMap<>();
                            body.put("isSuccess", false);
                            body.put("code", "SEC400_0");
                            body.put("message", "OAuth2 로그인 실패: " + exception.getMessage());
                            body.put("result", null);
                            response.getWriter().write(new ObjectMapper().writeValueAsString(body));
                        })
                )
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(unauthorizedEntryPoint())
                )
                .addFilterBefore(new JwtAuthenticationFilter(jwtProvider, blacklistTokenRepository),
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    private AuthenticationEntryPoint unauthorizedEntryPoint() {
        return (request, response, authException) -> {
            response.setStatus(401);
            response.setContentType(MediaType.APPLICATION_JSON_VALUE + ";charset=UTF-8");
            java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
            bodyMap.put("isSuccess", false);
            bodyMap.put("code", "SEC401_0");
            bodyMap.put("message", "인증 자격 증명이 제공되지 않았거나 유효하지 않습니다.");
            bodyMap.put("result", null);
            String body = new ObjectMapper().writeValueAsString(bodyMap);
            response.getWriter().write(body);
        };
    }
}
