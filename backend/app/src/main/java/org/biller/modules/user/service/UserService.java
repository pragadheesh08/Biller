package org.biller.modules.user.service;

import java.sql.SQLException;

import org.biller.modules.user.model.User;
import org.biller.modules.user.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
import org.biller.modules.user.dto.UserResponse;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(String username, String email, String password, String role) {

        try {
            if (userRepository.existsByUsername(username)) {
                throw new IllegalArgumentException(
                    "Username already exists"
                );
            }
            return userRepository.create(username, email, passwordEncoder.encode(password));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return  null;
    }
    public List<UserResponse> getAllUsers() {

    try {
        return userRepository.findAll()
            .stream()
            .map(user -> new UserResponse(
                user.id(),
                user.username(),
                user.email(),
                user.role(),
                user.createdAt()
            ))
            .collect(Collectors.toList());

    } catch (SQLException e) {
        throw new RuntimeException("Failed to retrieve users", e);
    }
    }
}