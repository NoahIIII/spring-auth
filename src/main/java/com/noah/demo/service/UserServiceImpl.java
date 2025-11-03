package com.noah.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.noah.demo.dto.UserDto;
import com.noah.demo.exceptions.FieldValidationException;
import com.noah.demo.exceptions.NotFoundException;
import com.noah.demo.model.User;
import com.noah.demo.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    // Constructor Injection
    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User createUser(UserDto userDto) {
        User user = new User();
        if (userRepository.existsByEmail(userDto.getEmail())) {
            throw new FieldValidationException("email", "Email already exists");
        }
        if (userRepository.existsByPhone(userDto.getPhone())) {
            throw new FieldValidationException("phone", "Phone is already in use");
        }
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPhone(userDto.getPhone());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id " + id));
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public void deleteUser(Long id) {
        this.getUserById(id);
        userRepository.deleteById(id);
    }
}
