package com.banking.application.service.impl;

import com.banking.application.dto.UserDto;
import com.banking.application.entity.Role;
import com.banking.application.entity.User;
import com.banking.application.exception.ResourceNotFoundException;
import com.banking.application.mapper.AppMapper;
import com.banking.application.repository.RoleRepository;
import com.banking.application.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private AppMapper mapper;

    @InjectMocks
    private UserServiceImpl userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createUser_shouldThrowWhenRoleMissing() {
        User user = new User();
        user.setRole(new Role());
        when(roleRepository.findById(anyLong())).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> userService.createUser(user));

        assertEquals("Role not found.", exception.getMessage());
    }

    @Test
    void createUser_shouldSaveUserWhenRoleExists() {
        User user = new User();
        Role role = new Role();
        role.setId(1L);
        user.setRole(role);
        user.setUsername("test");
        user.setEmail("test@example.com");
        user.setMobile("1234567890");
        user.setPassword("password");

        when(roleRepository.findById(1L)).thenReturn(Optional.of(role));
        when(userRepository.save(user)).thenReturn(user);
        when(mapper.toUserDto(user)).thenReturn(new UserDto());

        UserDto result = userService.createUser(user);

        assertNotNull(result);
        verify(userRepository, times(1)).save(user);
    }

    @Test
    void findByUsername_shouldThrowWhenNotFound() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> userService.findByUsername("missing"));

        assertEquals("User not found.", exception.getMessage());
    }
}
