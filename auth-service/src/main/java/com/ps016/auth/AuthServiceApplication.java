package com.ps016.auth;

import com.ps016.auth.model.User;
import com.ps016.auth.repo.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class AuthServiceApplication {
    public static void main(String[] args) { SpringApplication.run(AuthServiceApplication.class, args); }

    @Bean
    CommandLineRunner seedUsers(UserRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.findByEmail("admin@ps016.com").isEmpty()) {
                repo.save(new User(null, "PS016 Admin", "admin@ps016.com", encoder.encode("Admin@123"), "ADMIN", "+91 9000000000"));
            }
            if (repo.findByEmail("user@ps016.com").isEmpty()) {
                repo.save(new User(null, "Demo Customer", "user@ps016.com", encoder.encode("User@123"), "USER", "+91 9111111111"));
            }
        };
    }
}
