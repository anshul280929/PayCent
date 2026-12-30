package com.paypal.user_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

import com.paypal.user_service.ENUM.UserStatus;
import com.paypal.user_service.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by email
    Optional<User> findByEmail(String email);

    // Check whether email already exists
    boolean existsByEmail(String email);

    // Find user by phone number
    Optional<User> findByPhoneNumber(String phoneNumber);

    // Check whether phone number already exists
    boolean existsByPhoneNumber(String phoneNumber);

    // Find users by account status
    Optional<User> findByStatus(UserStatus status);

    // Find users by email verification status
    Optional<User> findByEmailVerified(boolean emailVerified);

}
