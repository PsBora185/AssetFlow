package com.assetflow.backend.config;

import com.assetflow.backend.entity.User;
import com.assetflow.backend.entity.UserRole;
import com.assetflow.backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedAdmin(UserRepository userRepository) {
        return args -> userRepository.findByEmailIgnoreCase("admin@assetflow.com")
                .orElseGet(() -> userRepository.save(User.builder()
                        .name("Admin")
                        .email("admin@assetflow.com")
                        .password("admin123")
                        .role(UserRole.ADMIN)
                        .department("System")
                        .status("ACTIVE")
                        .build()));
    }
}
