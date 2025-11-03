package com.noah.demo.service;

import com.noah.demo.dto.UserDto;
import com.noah.demo.model.User;

import java.util.List;

public interface UserService {
    User createUser(UserDto userDto);
    User getUserById(Long id);
    List<User> getAllUsers();
    void deleteUser(Long id);
}
