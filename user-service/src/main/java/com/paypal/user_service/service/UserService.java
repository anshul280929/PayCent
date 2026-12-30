package com.paypal.user_service.service;

import java.util.List;
import java.util.Optional;

import com.paypal.user_service.ENUM.UserStatus;
import com.paypal.user_service.entity.User;

public interface UserService {
    // Create a new user
    User createUser(User user);

    // Get user by ID
    Optional<User> getUserById(Long id);

    //Get User by  email
    Optional<User> getUserByEmail(String email);

    // Get all users
    List<User> getAllUsers();

    // Check if email already exists
    boolean existsByEmail(String email);

    // Update user details
    User updateUser(Long id, User user);

    // Update user account status
    User updateUserStatus(Long id, UserStatus status);
}
