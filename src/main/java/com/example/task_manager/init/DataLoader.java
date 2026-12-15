package com.example.task_manager.init;

import com.example.task_manager.model.Role;
import com.example.task_manager.model.User;
import com.example.task_manager.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public DataLoader(PasswordEncoder passwordEncoder, UserRepository userRepository) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            User admin = new User("admin", passwordEncoder.encode("admin123"), "admin@email.com", Role.ADMIN);
            User user = new User("user", passwordEncoder.encode("user123"), "user@email.com", Role.USER);

            userRepository.saveAll(List.of(admin, user));
            System.out.println("Users loaded");
        }
    }
}
