package com.practica.backend.common.config;

import com.practica.backend.auth.Role;
import com.practica.backend.auth.UserRepository;
import com.practica.backend.auth.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner init(@Value("${app.admin.username}")  String username, @Value("${app.admin.password}")String password) {
        return args -> {
            if(!userRepository.findByUsername(username).isPresent()) {
                Usuario user = new Usuario();
                user.setUsername(username);
                user.setPassword(passwordEncoder.encode(password));
                user.setRole(Role.ROL_ADMIN);
                userRepository.save(user);
            }
        };
    }
}
