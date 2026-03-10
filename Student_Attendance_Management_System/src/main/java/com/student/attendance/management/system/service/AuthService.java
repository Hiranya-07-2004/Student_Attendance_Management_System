package com.student.attendance.management.system.service;

import com.student.attendance.management.system.dto.LoginRequest;
import com.student.attendance.management.system.entity.User;
import com.student.attendance.management.system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    /**
     * Authenticates a user based on username and password.
     * Returns the User object including their role (FACULTY/STUDENT).
     */
    public Optional<User> authenticate(String username, String password) {
        // Find user by username and verify password
        return userRepository.findByUsername(username)
                .filter(user -> user.getPassword().equals(password));
    }

    /**
     * Alternative authentication method using the LoginRequest DTO.
     */
    public Optional<User> authenticate(LoginRequest request) {
        return authenticate(request.getUsername(), request.getPassword());
    }
}