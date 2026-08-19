package com.banking.application.config;

import com.banking.application.entity.Role;
import com.banking.application.entity.User;
import com.banking.application.repository.RoleRepository;
import com.banking.application.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseGet(() -> {
                    Role role = new Role();
                    role.setName("ROLE_ADMIN");
                    role.setDescription("Administrator role with full system access");
                    return roleRepository.save(role);
                });

        if (!userRepository.existsByUsername("admin")) {
            User adminUser = new User();
            adminUser.setUsername("admin");
            adminUser.setPassword(passwordEncoder.encode("Admin@123"));
            adminUser.setEmail("admin@example.com");
            adminUser.setMobile("0000000000");
            adminUser.setRole(adminRole);
            adminUser.setEnabled(true);
            adminUser.setBlocked(false);
            adminUser.setDeactivated(false);
            userRepository.save(adminUser);
        }
    }
}
