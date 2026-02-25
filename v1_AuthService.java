package com.labourhand.service;

import com.labourhand.dto.UserDTO;
import com.labourhand.entity.User;
import com.labourhand.exception.ValidationException;
import com.labourhand.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public User registerUser(UserDTO userDTO) {
        Optional<User> existingUser = userRepository.findByEmail(userDTO.getEmail());
        if (existingUser.isPresent()) {
            throw new ValidationException("Email already registered");
        }

        User user = new User();
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setRole(User.UserRole.valueOf(userDTO.getRole().toUpperCase()));
        user.setLocation(userDTO.getLocation());
        user.setIsActive(true);

        return userRepository.save(user);
    }

    public User loginUser(String email, String password) {
        Optional<User> user = userRepository.findByEmailAndIsActiveTrue(email);
        if (user.isEmpty()) {
            throw new ValidationException("Invalid email or password");
        }

        if (!passwordEncoder.matches(password, user.get().getPassword())) {
            throw new ValidationException("Invalid email or password");
        }

        return user.get();
    }

    public void updateProfile(Long userId, UserDTO userDTO) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ValidationException("User not found"));

        if (userDTO.getName() != null && !userDTO.getName().isEmpty()) {
            user.setName(userDTO.getName());
        }
        if (userDTO.getLocation() != null && !userDTO.getLocation().isEmpty()) {
            user.setLocation(userDTO.getLocation());
        }
        if (userDTO.getSkills() != null && !userDTO.getSkills().isEmpty()) {
            user.setSkills(userDTO.getSkills());
        }
        if (userDTO.getExperience() != null && !userDTO.getExperience().isEmpty()) {
            user.setExperience(userDTO.getExperience());
        }

        userRepository.save(user);
    }

}