package com.sergio.oets.config;

import com.sergio.oets.model.Role;
import com.sergio.oets.model.User;
import com.sergio.oets.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner seedUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByEmail("admin@oets.com").isEmpty()) {
                User admin = new User();
                admin.setName("System Admin");
                admin.setEmail("admin@oets.com");
                admin.setPassword(passwordEncoder.encode("Admin123!"));
                admin.setRole(Role.ADMIN);
                userRepository.save(admin);
            }

            if (userRepository.findByEmail("user@oets.com").isEmpty()) {
                User user = new User();
                user.setName("Standard User");
                user.setEmail("user@oets.com");
                user.setPassword(passwordEncoder.encode("User123!"));
                user.setRole(Role.USER);
                userRepository.save(user);
            }
        };
    }
}