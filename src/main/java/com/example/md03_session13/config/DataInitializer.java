package com.example.md03_session13.config;

import com.example.md03_session13.model.User;
import com.example.md03_session13.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    /**
     * Tao san 2 user mau trong DB, password duoc ma hoa bang BCrypt.
     * admin/123456 (ROLE_ADMIN) va user/123456 (ROLE_USER).
     */
    @Bean
    public CommandLineRunner initUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                userRepository.save(new User("admin", passwordEncoder.encode("123456"), "ADMIN"));
            }
            if (userRepository.findByUsername("user").isEmpty()) {
                userRepository.save(new User("user", passwordEncoder.encode("123456"), "USER"));
            }
        };
    }
}
