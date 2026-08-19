package com.banking.application.service;

import com.banking.application.dto.UserDto;
import com.banking.application.entity.User;
import java.util.List;

public interface UserService {
    UserDto createUser(User user);
    UserDto updateUser(Long id, User user);
    void deleteUser(Long id);
    List<UserDto> findAllUsers();
    UserDto findById(Long id);
    UserDto findByUsername(String username);
}
