package com.fsad.skill14.service;

import com.fsad.skill14.model.AuthResponse;
import com.fsad.skill14.model.LoginRequest;
import com.fsad.skill14.model.User;
import com.fsad.skill14.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public AuthResponse register(User user) {
        userRepository.findByUsername(user.getUsername()).ifPresent(existingUser -> {
            throw new IllegalArgumentException("Username already exists");
        });
        User savedUser = userRepository.save(user);
        return new AuthResponse("Registration successful", savedUser.getId(), savedUser.getUsername());
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("Invalid username or password"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new IllegalArgumentException("Invalid username or password");
        }

        return new AuthResponse("Login successful", user.getId(), user.getUsername());
    }

    public User getProfile(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("User not found with id " + userId));
    }
}
