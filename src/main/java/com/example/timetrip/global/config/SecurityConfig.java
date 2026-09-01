package com.example.timetrip.global.config;

import com.example.timetrip.global.apiPayload.code.ErrorReasonDTO;
import com.example.timetrip.global.exception.SecurityErrorCode;
import com.example.timetrip.global.jwt.BlacklistTokenRepository;
import com.example.timetrip.global.jwt.JwtAuthenticationFilter;
import com.example.timetrip.global.jwt.JwtProvider;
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

    @Value("${app.swagger.basic-auth.enabled:false}")
    private boolean swaggerBasicAuthEnabled;

    @Value("${app.swagger.basic-auth.username:}")
    private String swaggerBasicAuthUsername;

    @Value("${app.swagger.basic-auth.password:}")
    private String swaggerBasicAuthPassword;

    private static final String[] WHITELIST = {
            "/swagger-ui/**",
            "/v3/api-docs/**",
            "/swagger-ui.html",
            "/auth/token/reissue",
            "/users/kakao",
            "/users/google",
            "/users/dev",
            "/users/kakao/withdraw",
            "/users/google/withdraw",
            "/privacy",
            "/privacy.html",
            "/account-deletion.html"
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
                    auth.requestMatchers(HttpMethod.GET,
                            "/api/spots", "/api/spots/*", "/api/spots/*/stories",
                            "/api/spots/*/story", "/api/spots/*/audio-guide", "/api/stories/*/audio-guide"
                    ).permitAll();
                    auth.anyRequest().authenticated();
                })
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(unauthorizedEntryPoint())
                )
                .addFilterBefore(new SwaggerBasicAuthenticationFilter(
                                swaggerBasicAuthEnabled,
                                swaggerBasicAuthUsername,
                                swaggerBasicAuthPassword
                        ),
                        UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(new JwtAuthenticationFilter(jwtProvider, blacklistTokenRepository),
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    private AuthenticationEntryPoint unauthorizedEntryPoint() {
        return (request, response, authException) -> {
            SecurityErrorCode errorCode = (SecurityErrorCode) request.getAttribute(JwtAuthenticationFilter.AUTH_ERROR_ATTRIBUTE);
            if (errorCode == null) {
                errorCode = SecurityErrorCode.UNAUTHORIZED;
            }
            ErrorReasonDTO reason = errorCode.getReasonHttpStatus();

            response.setStatus(reason.getHttpStatus().value());
            response.setContentType(MediaType.APPLICATION_JSON_VALUE + ";charset=UTF-8");
            java.util.Map<String, Object> bodyMap = new java.util.LinkedHashMap<>();
            bodyMap.put("isSuccess", false);
            bodyMap.put("code", reason.getCode());
            bodyMap.put("message", reason.getMessage());
            bodyMap.put("result", null);
            String body = new ObjectMapper().writeValueAsString(bodyMap);
            response.getWriter().write(body);
        };
    }
}
