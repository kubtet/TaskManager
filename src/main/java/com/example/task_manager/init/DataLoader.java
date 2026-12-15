package com.example.task_manager.init;

import com.example.task_manager.model.Role;
import com.example.task_manager.model.Task;
import com.example.task_manager.model.User;
import com.example.task_manager.repository.TaskRepository;
import com.example.task_manager.repository.UserRepository;
import com.example.task_manager.service.TaskService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    public DataLoader(PasswordEncoder passwordEncoder, UserRepository userRepository, TaskRepository taskRepository) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            User admin = new User("admin", passwordEncoder.encode("admin123"), "admin@email.com", Role.ADMIN);
            User user = new User("user", passwordEncoder.encode("user123"), "user@email.com", Role.USER);

            userRepository.saveAll(List.of(admin, user));
            System.out.println("Users loaded");

            Task adminTask1 = new Task("Manage Users", "Create, update, and delete user accounts and manage their roles and permissions.", admin);
            Task adminTask2 = new Task("Manage Categories", "Create, edit, and delete categories to keep the system content properly organized.", admin);
            Task adminTask3 = new Task("Review User Reports", "Review reports submitted by users and take appropriate action when necessary.", admin);
            Task adminTask4 = new Task("Manage Content", "Create, update, review, and remove inappropriate or outdated content from the system.", admin);
            Task adminTask5 = new Task("Monitor System Activity", "Monitor system activity, track user actions, and identify potential security issues.", admin);
            Task adminTask6 = new Task("Generate Reports", "Generate reports containing statistics about users, system activity, and overall platform performance.", admin);
            Task adminTask7 = new Task("Configure System Settings", "Manage application settings, update system configurations, and ensure the platform operates correctly.", admin);

            Task userTask1 = new Task("Update Profile", "View and edit personal information, including username, email address, and profile details.", user);
            Task userTask2 = new Task("Browse Content", "Browse available content and explore different categories within the application.", user);
            Task userTask3 = new Task("Create Content", "Create and publish new content that can be viewed by other users.", user);
            Task userTask4 = new Task("Edit Own Content", "View, update, or delete content previously created by the user.", user);
            Task userTask5 = new Task("Submit Feedback", "Submit feedback, suggestions, or complaints to help improve the application.", user);
            Task userTask6 = new Task("View Notifications", "View notifications about account activity, content updates, and important system announcements.", user);
            Task userTask7 = new Task("Manage Account Security", "Change the account password and review security-related account information.", user);

            taskRepository.saveAll(List.of(adminTask1, adminTask2, adminTask3, adminTask4, adminTask5, adminTask6, adminTask7, userTask1, userTask2, userTask3, userTask4, userTask5, userTask6, userTask7));
            System.out.println("Tasks loaded");
        }
    }
}
