package com.banking.application.service.impl;

import com.banking.application.constants.ErrorMessages;
import com.banking.application.dto.UserDto;
import com.banking.application.entity.Role;
import com.banking.application.entity.User;
import com.banking.application.exception.ResourceNotFoundException;
import com.banking.application.mapper.AppMapper;
import com.banking.application.repository.RoleRepository;
import com.banking.application.repository.UserRepository;
import com.banking.application.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final AppMapper mapper;

    @Override
    public UserDto createUser(User user) {
        Role role = roleRepository.findById(user.getRole().getId())
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ROLE_NOT_FOUND));
        user.setRole(role);
        return mapper.toUserDto(userRepository.save(user));
    }

    @Override
    public UserDto updateUser(Long id, User user) {
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.USER_NOT_FOUND));
        existing.setUsername(user.getUsername());
        existing.setEmail(user.getEmail());
        existing.setMobile(user.getMobile());
        existing.setEnabled(user.getEnabled());
        existing.setBlocked(user.getBlocked());
        existing.setDeactivated(user.getDeactivated());
        if (user.getRole() != null) {
            Role role = roleRepository.findById(user.getRole().getId())
                    .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ROLE_NOT_FOUND));
            existing.setRole(role);
        }
        return mapper.toUserDto(userRepository.save(existing));
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException(ErrorMessages.USER_NOT_FOUND);
        }
        userRepository.deleteById(id);
    }

    @Override
    public List<UserDto> findAllUsers() {
        return userRepository.findAll().stream()
                .map(mapper::toUserDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserDto findById(Long id) {
        return userRepository.findById(id)
                .map(mapper::toUserDto)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.USER_NOT_FOUND));
    }

    @Override
    public UserDto findByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(mapper::toUserDto)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.USER_NOT_FOUND));
    }
}
