package com.paypal.user_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.paypal.user_service.entity.User;

import com.paypal.user_service.repository.UserRepository;

import com.paypal.user_service.ENUM.UserStatus;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User createUser(User user) {
        if(userRepository.existsByEmail(user.getEmail()))
            throw new IllegalArgumentException("Email exists");
        return userRepository.save(user);
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    @Override 
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    public User updateUser(Long id, User updatedUser) {
        User  existingUser = userRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("User not found"));
        existingUser.setName(updatedUser.getName());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setPhoneNumber(updatedUser.getPhoneNumber());

        return userRepository.save(existingUser);
    }

    @Override
    public User updateUserStatus(Long id, UserStatus status) {
        User existingUser = userRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("User not found"));
        existingUser.setStatus(status);
        return userRepository.save(existingUser);
    }
}
