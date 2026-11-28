package com.klu;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.klu.dto.AuthResponse;
import com.klu.dto.LoginRequest;
import com.klu.dto.SignupRequest;
import com.klu.dto.UserResponse;
import com.klu.entity.User;
import com.klu.exception.DuplicateUserException;
import com.klu.exception.InvalidCredentialsException;
import com.klu.repository.UserRepository;
import com.klu.service.JwtService;
import com.klu.service.UserAuthService;

class UserServiceApplicationTests {

    private PasswordEncoder passwordEncoder;
    private JwtService jwtService;
    private UserAuthService userAuthService;

    @BeforeEach
    void setUp() {
        Map<String, User> store = new HashMap<>();
        AtomicLong idGen = new AtomicLong(1L);

        UserRepository repo = (UserRepository) Proxy.newProxyInstance(
                UserRepository.class.getClassLoader(),
                new Class<?>[] { UserRepository.class },
                (proxy, method, args) -> switch (method.getName()) {
                    case "existsByEmailIgnoreCase" ->
                        store.containsKey(((String) args[0]).toLowerCase());
                    case "findByEmailIgnoreCase" ->
                        Optional.ofNullable(store.get(((String) args[0]).toLowerCase()));
                    case "save" -> {
                        User u = (User) args[0];
                        if (u.getId() == null) {
                            u.setId(idGen.getAndIncrement());
                        }
                        store.put(u.getEmail().toLowerCase(), u);
                        yield u;
                    }
                    default -> throw new UnsupportedOperationException(method.getName());
                });

        passwordEncoder = new BCryptPasswordEncoder();
        jwtService = new JwtService("test-only-jwt-secret-key-at-least-32-bytes-long", 3600000L);
        jwtService.init();
        userAuthService = new UserAuthService(repo, passwordEncoder, jwtService);
    }

    @Test
    void signupHashesPasswordAndAssignsDefaultRole() {
        SignupRequest req = new SignupRequest();
        req.setName("Alice Responder");
        req.setEmail("alice@example.com");
        req.setPassword("secret123");

        UserResponse res = userAuthService.signup(req);
        assertEquals(1L, res.getId());
        assertEquals("alice@example.com", res.getEmail());
        assertEquals("USER", res.getRole());

        assertThrows(DuplicateUserException.class, () -> userAuthService.signup(req));
    }

    @Test
    void loginReturnsValidJwtAndPublicSignupCannotSelfAssignAdmin() {
        SignupRequest req = new SignupRequest();
        req.setName("Alice");
        req.setEmail("alice@example.com");
        req.setPassword("secret123");
        req.setRole("ADMIN");
        userAuthService.signup(req);

        LoginRequest okReq = new LoginRequest();
        okReq.setEmail("alice@example.com");
        okReq.setPassword("secret123");

        AuthResponse auth = userAuthService.login(okReq);
        assertNotNull(auth.getToken());
        assertTrue(jwtService.isTokenValid(auth.getToken()));
        assertEquals("alice@example.com", jwtService.extractEmail(auth.getToken()));
        assertEquals("USER", auth.getUser().getRole());

        LoginRequest badReq = new LoginRequest();
        badReq.setEmail("alice@example.com");
        badReq.setPassword("wrongpass");
        assertThrows(InvalidCredentialsException.class, () -> userAuthService.login(badReq));
    }

    @Test
    void signupNormalizesUppercaseAndWhitespaceEmail() {
        SignupRequest req = new SignupRequest();
        req.setName("Dispatcher");
        req.setEmail("  DISPATCHER@EXAMPLE.COM  ");
        req.setPassword("secret123");

        UserResponse result = userAuthService.signup(req);
        assertEquals("dispatcher@example.com", result.getEmail());
        assertThrows(DuplicateUserException.class, () -> {
            SignupRequest duplicate = new SignupRequest();
            duplicate.setName("Duplicate");
            duplicate.setEmail("dispatcher@example.com");
            duplicate.setPassword("secret123");
            userAuthService.signup(duplicate);
        });
    }
}
