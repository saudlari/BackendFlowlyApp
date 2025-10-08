package com.flowly.flowlyApp.service;

import com.flowly.flowlyApp.dto.LoginRequest;
import com.flowly.flowlyApp.dto.LoginResponse;
import com.flowly.flowlyApp.model.User;
import com.flowly.flowlyApp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    public LoginResponse login(LoginRequest loginRequest) {
        Optional<User> userOptional = userRepository.findByUsername(loginRequest.getUsername());
        
        if (userOptional.isEmpty()) {
            return new LoginResponse(false, "User not found");
        }
        
        User user = userOptional.get();
        
        if (!user.getPassword().equals(loginRequest.getPassword())) {
            return new LoginResponse(false, "Password incorrect");
        }
        
        return new LoginResponse(
            true, 
            "Login successful", 
            user.getId(), 
            user.getUsername()
        );
    }
    
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public User registerUser(User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("User already exists");
        }
        
        return userRepository.save(user);
    }
}