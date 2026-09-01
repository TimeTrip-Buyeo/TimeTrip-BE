package com.example.timetrip.global.config;

import jakarta.servlet.FilterChain;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

class SwaggerBasicAuthenticationFilterTest {

    @Test
    void doFilter_whenDisabled_allowsSwaggerRequestWithoutCredential() throws Exception {
        SwaggerBasicAuthenticationFilter filter = new SwaggerBasicAuthenticationFilter(false, "admin", "secret");
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/swagger-ui/index.html");
        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain filterChain = mock(FilterChain.class);

        filter.doFilter(request, response, filterChain);

        verify(filterChain).doFilter(request, response);
        assertThat(response.getStatus()).isEqualTo(200);
    }

    @Test
    void doFilter_whenEnabledAndCredentialMissing_blocksSwaggerRequest() throws Exception {
        SwaggerBasicAuthenticationFilter filter = new SwaggerBasicAuthenticationFilter(true, "admin", "secret");
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/v3/api-docs");
        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain filterChain = mock(FilterChain.class);

        filter.doFilter(request, response, filterChain);

        verify(filterChain, never()).doFilter(request, response);
        assertThat(response.getStatus()).isEqualTo(401);
        assertThat(response.getHeader(HttpHeaders.WWW_AUTHENTICATE)).contains("Basic");
    }

    @Test
    void doFilter_whenEnabledAndCredentialMatches_allowsSwaggerRequest() throws Exception {
        SwaggerBasicAuthenticationFilter filter = new SwaggerBasicAuthenticationFilter(true, "admin", "secret");
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/swagger-ui/index.html");
        request.addHeader(HttpHeaders.AUTHORIZATION, basic("admin", "secret"));
        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain filterChain = mock(FilterChain.class);

        filter.doFilter(request, response, filterChain);

        verify(filterChain).doFilter(request, response);
        assertThat(response.getStatus()).isEqualTo(200);
    }

    @Test
    void doFilter_whenEnabledAndNonSwaggerRequest_allowsRequestWithoutCredential() throws Exception {
        SwaggerBasicAuthenticationFilter filter = new SwaggerBasicAuthenticationFilter(true, "admin", "secret");
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/api/spots");
        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain filterChain = mock(FilterChain.class);

        filter.doFilter(request, response, filterChain);

        verify(filterChain).doFilter(request, response);
        assertThat(response.getStatus()).isEqualTo(200);
    }

    private String basic(String username, String password) {
        String credential = username + ":" + password;
        return "Basic " + Base64.getEncoder().encodeToString(credential.getBytes(StandardCharsets.UTF_8));
    }
}
