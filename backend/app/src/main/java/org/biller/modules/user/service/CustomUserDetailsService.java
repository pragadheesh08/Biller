package org.biller.modules.user.service;

import java.sql.SQLException;

import org.biller.modules.user.model.User;
import org.biller.modules.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@Service
public class CustomUserDetailsService
        implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(
            UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        User user;
        try {
            user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                    new UsernameNotFoundException("User not found"));
        } catch (SQLException e) {
            throw new UsernameNotFoundException("SQL Error Occured", e);
        }

        return org.springframework.security.core.userdetails.User
            .withUsername(user.username())
            .password(user.passwordHash())
            .roles(user.role().name())
            .build();
    }
}