package com.banking.application.controller;

import com.banking.application.dto.UserDto;
import com.banking.application.entity.Role;
import com.banking.application.entity.User;
import com.banking.application.payload.ApiResponse;
import com.banking.application.payload.CreateUserRequest;
import com.banking.application.payload.UpdateUserRequest;
import com.banking.application.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<UserDto>> createUser(@Valid @RequestBody CreateUserRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setMobile(request.getMobile());
        Role role = new Role();
        role.setId(request.getRoleId());
        user.setRole(role);
        UserDto created = userService.createUser(user);
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "User created successfully.", created));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<UserDto>> updateUser(@PathVariable Long id,
                                                           @Valid @RequestBody UpdateUserRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setMobile(request.getMobile());
        user.setEnabled(request.getEnabled());
        user.setBlocked(request.getBlocked());
        user.setDeactivated(request.getDeactivated());
        Role role = new Role();
        role.setId(request.getRoleId());
        user.setRole(role);
        UserDto updated = userService.updateUser(id, user);
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "User updated successfully.", updated));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse<Object>> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "User deleted successfully.", null));
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_BANK_USER')")
    public ResponseEntity<ApiResponse<List<UserDto>>> findAllUsers() {
        List<UserDto> users = userService.findAllUsers();
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "Users fetched successfully.", users));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_BANK_USER')")
    public ResponseEntity<ApiResponse<UserDto>> findById(@PathVariable Long id) {
        UserDto user = userService.findById(id);
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "User fetched successfully.", user));
    }
}
