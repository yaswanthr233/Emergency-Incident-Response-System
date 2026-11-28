<<<<<<< HEAD
package com.klu.filter;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
=======

package com.klu.filter;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
import reactor.core.publisher.Mono;

@Component
public class JwtGatewayFilter implements GlobalFilter, Ordered {

<<<<<<< HEAD
    private final String jwtSecret;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private SecretKey signingKey;

    public JwtGatewayFilter(@Value("${jwt.secret}") String jwtSecret) {
        this.jwtSecret = jwtSecret;
    }

    @PostConstruct
    public void init() {
        if (jwtSecret == null || jwtSecret.isBlank()) {
            throw new IllegalStateException(
                    "JWT_SECRET environment variable (jwt.secret) must be configured.");
        }
        byte[] keyBytes = jwtSecret.getBytes(StandardCharsets.UTF_8);
        if (keyBytes.length < 32) {
            throw new IllegalStateException(
                    "jwt.secret must be at least 32 bytes long for HMAC-SHA signing.");
        }
        this.signingKey = Keys.hmacShaKeyFor(keyBytes);
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getURI().getPath();
        HttpMethod method = request.getMethod();

        // Allow CORS preflight and public authentication endpoints
        if (HttpMethod.OPTIONS.equals(method)
                || path.equals("/auth/signup")
                || path.equals("/auth/login")
                || path.equals("/auth/register")) {
            return chain.filter(exchange);
        }

        String authHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return writeErrorResponse(exchange, HttpStatus.UNAUTHORIZED,
                    "Missing or malformed Authorization Bearer token");
        }

        String token = authHeader.substring(7).trim();
        if (token.isEmpty()) {
            return writeErrorResponse(exchange, HttpStatus.UNAUTHORIZED,
                    "Bearer token must not be empty");
=======
    // Must exactly match the secret used by UserService.
    private static final String SECRET_KEY =
            "ChangeThisDemoSecretKeyToA32ByteMinimumKey123456";

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(
                SECRET_KEY.getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public Mono<Void> filter(
            ServerWebExchange exchange,
            GatewayFilterChain chain) {

        String path = exchange.getRequest()
                .getURI().getPath();

        // Public authentication endpoints
        if (path.equals("/auth/signup")
                || path.equals("/auth/login")) {
            return chain.filter(exchange);
        }

        String authHeader = exchange.getRequest()
                .getHeaders()
                .getFirst(HttpHeaders.AUTHORIZATION);

        if (authHeader == null
                || !authHeader.startsWith("Bearer ")) {
            return unauthorized(exchange);
        }

        String token = authHeader.substring(7).trim();

        if (token.isEmpty()) {
            return unauthorized(exchange);
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
        }

        try {
            Claims claims = Jwts.parser()
<<<<<<< HEAD
                    .verifyWith(signingKey)
=======
                    .verifyWith(getSigningKey())
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();

            String username = claims.getSubject();
            Date expiration = claims.getExpiration();

            if (username == null || username.isBlank()
                    || expiration == null
                    || !expiration.after(new Date())) {
<<<<<<< HEAD
                return writeErrorResponse(exchange, HttpStatus.UNAUTHORIZED,
                        "JWT token is invalid or expired");
            }

            String role = normalizeRole(claims.get("role"));

            if (requiresAdmin(method, path) && !"ADMIN".equals(role)) {
                return writeErrorResponse(exchange, HttpStatus.FORBIDDEN,
                        "Access denied: ADMIN role required for " + method + " " + path);
            }

            // Strip any client-spoofed headers and forward verified identity headers
            ServerHttpRequest mutatedRequest = request.mutate()
                    .headers(headers -> {
                        headers.remove("X-Authenticated-User");
                        headers.add("X-Authenticated-User", username);
                        headers.remove("X-Authenticated-Role");
                        headers.add("X-Authenticated-Role", role);
                        headers.remove("X-Internal-Service-Secret");
                    })
                    .build();

            return chain.filter(exchange.mutate().request(mutatedRequest).build());
        } catch (ExpiredJwtException ex) {
            return writeErrorResponse(exchange, HttpStatus.UNAUTHORIZED,
                    "JWT token has expired");
        } catch (JwtException | IllegalArgumentException ex) {
            return writeErrorResponse(exchange, HttpStatus.UNAUTHORIZED,
                    "Invalid JWT token");
        }
    }

    private String normalizeRole(Object roleClaim) {
        if (roleClaim == null) {
            return "USER";
        }
        String raw = roleClaim.toString().trim().toUpperCase(Locale.ROOT);
        if (raw.startsWith("ROLE_")) {
            raw = raw.substring(5);
        }
        return "ADMIN".equals(raw) ? "ADMIN" : "USER";
    }

    private boolean requiresAdmin(HttpMethod method, String path) {
        if (path.startsWith("/auth/users") || path.startsWith("/auth/admin")) {
            return true;
        }
        if (path.startsWith("/incidents")) {
            return HttpMethod.PUT.equals(method) || HttpMethod.DELETE.equals(method);
        }
        if (path.startsWith("/resources")) {
            return HttpMethod.POST.equals(method)
                    || HttpMethod.PUT.equals(method)
                    || HttpMethod.DELETE.equals(method);
        }
        if (path.startsWith("/responses")) {
            return HttpMethod.POST.equals(method) || HttpMethod.DELETE.equals(method);
        }
        if (path.startsWith("/notifications")) {
            if (HttpMethod.GET.equals(method) && path.equals("/notifications/failed")) {
                return true;
            }
            return HttpMethod.POST.equals(method)
                    || HttpMethod.PUT.equals(method)
                    || HttpMethod.DELETE.equals(method);
        }
        if (path.startsWith("/reports")) {
            return HttpMethod.POST.equals(method) || HttpMethod.PUT.equals(method) || HttpMethod.DELETE.equals(method);
        }
        if (path.startsWith("/locations")) {
            return HttpMethod.POST.equals(method) || HttpMethod.PUT.equals(method)
                    || HttpMethod.DELETE.equals(method);
        }
        return false;
    }

    private Mono<Void> writeErrorResponse(ServerWebExchange exchange, HttpStatus status, String message) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(status);
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", Instant.now().toString());
        body.put("status", status.value());
        body.put("error", status.getReasonPhrase());
        body.put("message", message);
        body.put("path", exchange.getRequest().getURI().getPath());

        byte[] bytes;
        try {
            bytes = objectMapper.writeValueAsBytes(body);
        } catch (JsonProcessingException e) {
            bytes = ("{\"status\":" + status.value() + ",\"message\":\"" + message + "\"}")
                    .getBytes(StandardCharsets.UTF_8);
        }

        DataBuffer buffer = response.bufferFactory().wrap(bytes);
        return response.writeWith(Mono.just(buffer));
=======
                return unauthorized(exchange);
            }

            // Forward the authenticated user's email to the service.
            ServerHttpRequest request = exchange.getRequest()
                    .mutate()
                    .headers(headers -> {
                        headers.remove("X-Authenticated-User");
                        headers.add("X-Authenticated-User", username);
                    })
                    .build();

            return chain.filter(
                    exchange.mutate().request(request).build());

        } catch (Exception exception) {
            return unauthorized(exchange);
        }
    }

    private Mono<Void> unauthorized(ServerWebExchange exchange) {
        exchange.getResponse()
                .setStatusCode(HttpStatus.UNAUTHORIZED);

        return exchange.getResponse().setComplete();
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
