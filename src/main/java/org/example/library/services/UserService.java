
package org.example.library.services;

import jakarta.transaction.Transactional;
import org.example.library.dto.RegisterDto;
import org.example.library.models.User;
import org.example.library.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User registerUser(RegisterDto registerDto) {

        if (userRepository.existsByEmail(registerDto.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        if (this.userRepository.existsByUsername(registerDto.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }

        if (!registerDto.getPassword().equals(registerDto.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not match");
        }

        String encodedPassword = passwordEncoder.encode(
                registerDto.getPassword()
        );

        User newUser = new User(
                registerDto.getUsername(),
                registerDto.getFirstName(),
                registerDto.getLastName(),
                registerDto.getEmail(),
                encodedPassword
        );

        return userRepository.save(newUser);
    }
}
