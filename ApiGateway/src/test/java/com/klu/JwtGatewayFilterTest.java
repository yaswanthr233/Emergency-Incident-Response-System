package com.klu;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.mock.http.server.reactive.MockServerHttpRequest;
import org.springframework.mock.web.server.MockServerWebExchange;
import org.springframework.web.server.ServerWebExchange;

import com.klu.filter.JwtGatewayFilter;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import reactor.core.publisher.Mono;

class JwtGatewayFilterTest {

    private static final String SECRET = "test-only-jwt-secret-key-at-least-32-bytes-long";
    private JwtGatewayFilter filter;
    private SecretKey key;

    @BeforeEach
    void setUp() {
        filter = new JwtGatewayFilter(SECRET);
        filter.init();
        key = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
    }

    private String token(String email, String role, long offsetMs) {
        return Jwts.builder()
                .subject(email)
                .claim("role", role)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + offsetMs))
                .signWith(key, Jwts.SIG.HS256)
                .compact();
    }

    @Test
    void publicEndpointsBypassJwtValidation() {
        MockServerWebExchange exchange = MockServerWebExchange.from(
                MockServerHttpRequest.post("/auth/login").build());
        final boolean[] called = {false};
        GatewayFilterChain chain = ex -> {
            called[0] = true;
            return Mono.empty();
        };

        filter.filter(exchange, chain).block();
        assertThat(called[0]).isTrue();
    }

    @Test
    void missingInvalidAndExpiredTokensReturn401() {
        GatewayFilterChain chain = ex -> Mono.empty();

        MockServerWebExchange missing = MockServerWebExchange.from(
                MockServerHttpRequest.get("/incidents").build());
        filter.filter(missing, chain).block();
        assertThat(missing.getResponse().getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);

        MockServerWebExchange malformed = MockServerWebExchange.from(
                MockServerHttpRequest.get("/incidents")
                        .header(HttpHeaders.AUTHORIZATION, "Basic abc")
                        .build());
        filter.filter(malformed, chain).block();
        assertThat(malformed.getResponse().getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);

        MockServerWebExchange expired = MockServerWebExchange.from(
                MockServerHttpRequest.get("/incidents")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + token("user@test.com", "USER", -10000))
                        .build());
        filter.filter(expired, chain).block();
        assertThat(expired.getResponse().getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
    }

    @Test
    void userRoleBlockedFromAdminRoutesAndAllowedOnUserRoutes() {
        String userJwt = token("user@test.com", "USER", 60000);
        GatewayFilterChain chain = ex -> Mono.empty();

        MockServerWebExchange adminOnly = MockServerWebExchange.from(
                MockServerHttpRequest.post("/resources")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + userJwt)
                        .build());
        filter.filter(adminOnly, chain).block();
        assertThat(adminOnly.getResponse().getStatusCode()).isEqualTo(HttpStatus.FORBIDDEN);

        MockServerWebExchange userAllowed = MockServerWebExchange.from(
                MockServerHttpRequest.post("/incidents")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + userJwt)
                        .header("X-Authenticated-Role", "ADMIN")
                        .build());
        final ServerWebExchange[] forwarded = new ServerWebExchange[1];
        filter.filter(userAllowed, ex -> {
            forwarded[0] = ex;
            return Mono.empty();
        }).block();

        assertThat(forwarded[0]).isNotNull();
        assertThat(forwarded[0].getRequest().getHeaders().getFirst("X-Authenticated-User"))
                .isEqualTo("user@test.com");
        assertThat(forwarded[0].getRequest().getHeaders().getFirst("X-Authenticated-Role"))
                .isEqualTo("USER");
    }

    @Test
    void adminRoleAllowedOnAdminRoutes() {
        String adminJwt = token("admin@test.com", "ADMIN", 60000);
        MockServerWebExchange exchange = MockServerWebExchange.from(
                MockServerHttpRequest.post("/responses")
                        .header(HttpHeaders.AUTHORIZATION, "Bearer " + adminJwt)
                        .build());
        final boolean[] called = {false};
        filter.filter(exchange, ex -> {
            called[0] = true;
            return Mono.empty();
        }).block();

        assertThat(called[0]).isTrue();
    }
}
