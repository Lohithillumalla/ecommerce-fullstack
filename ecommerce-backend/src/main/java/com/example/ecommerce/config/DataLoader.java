package com.example.ecommerce.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.ecommerce.entity.Role;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.repository.UserRepository;

@Configuration
public class DataLoader {

    @Bean
    public org.springframework.boot.CommandLineRunner loadData(UserRepository repo) {
        return args -> {
            repo.save(new User(null, "admin", "admin123", "admin@gmail.com", Role.ROLE_ADMIN));
            repo.save(new User(null, "user", "user123", "user@gmail.com", Role.ROLE_USER));
        };
    }
}