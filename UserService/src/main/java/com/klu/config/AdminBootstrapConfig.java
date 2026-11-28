package com.klu.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.klu.dto.AdminCreateUserRequest;
import com.klu.repository.UserRepository;
import com.klu.service.UserAuthService;

/** Creates the first administrator only when all bootstrap values are explicitly supplied. */
@Configuration
public class AdminBootstrapConfig {
    @Bean
    CommandLineRunner bootstrapAdmin(UserRepository repository, UserAuthService users,
            @Value("${admin.bootstrap.name:System Administrator}") String name,
            @Value("${admin.bootstrap.email:}") String email,
            @Value("${admin.bootstrap.password:}") String password) {
        return args -> {
            if (email.isBlank() || password.isBlank() || repository.existsByEmailIgnoreCase(email)) return;
            AdminCreateUserRequest request = new AdminCreateUserRequest();
            request.setName(name);
            request.setEmail(email);
            request.setPassword(password);
            request.setRole("ADMIN");
            users.createByAdmin(request);
        };
    }
}
