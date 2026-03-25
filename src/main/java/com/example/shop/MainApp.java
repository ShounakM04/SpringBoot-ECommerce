package com.example.shop;

import com.example.shop.model.Role;
import com.example.shop.model.RoleName;
import com.example.shop.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
@EnableMethodSecurity
public class MainApp {

    public static void main(String[] args) {
        SpringApplication.run(MainApp.class, args);
    }
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    CommandLineRunner init(RoleRepository roleRepository) {
        return args -> {
            System.out.println("Checking roles in database...");
            if (roleRepository.count() == 0) {
                Role userRole = new Role();
                userRole.setName(RoleName.ROLE_USER);
                roleRepository.saveAndFlush(userRole);

                Role adminRole = new Role();
                adminRole.setName(RoleName.ROLE_ADMIN);
                roleRepository.saveAndFlush(adminRole);

                System.out.println("✅ SUCCESS: roles table populated with USER and ADMIN");
            } else {
                System.out.println("ℹ️ Roles already exist, skipping initialization.");
            }
        };
    }
}