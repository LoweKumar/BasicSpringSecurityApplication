package com.example.videorental.config;

import com.example.videorental.model.Role;
import com.example.videorental.model.User;
import com.example.videorental.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * Optional data loader that creates a default admin user if none exists.
 */
@Configuration
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.findByEmail("admin@example.com").isEmpty()) {
            User u = new User();
            u.setEmail("admin@example.com");
            u.setPassword(passwordEncoder.encode("adminpass"));
            u.setFirstName("Admin");
            u.setLastName("User");
            u.setRole(Role.ROLE_ADMIN);
            userRepository.save(u);
            System.out.println("Created default admin: admin@example.com / adminpass");
        }
    }
}
