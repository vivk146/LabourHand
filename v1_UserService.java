package com.labourhand.service;

import com.labourhand.entity.User;
import com.labourhand.exception.ResourceNotFoundException;
import com.labourhand.repository.RatingRepository;
import com.labourhand.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final RatingRepository ratingRepository;

    public User getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
    }

    public List<User> getAllWorkers() {
        return userRepository.findByRole(User.UserRole.WORKER);
    }

    public List<User> getNearbyWorkers(String location) {
        return userRepository.findNearbyWorkers(location);
    }

    public List<User> getWorkersByLocation(String location) {
        return userRepository.findByLocationAndRole(location, User.UserRole.WORKER);
    }

    public void updateUserRating(Long userId) {
        User user = getUserById(userId);
        Double avgRating = ratingRepository.getAverageRatingByWorkerId(userId);
        Integer ratingCount = ratingRepository.getRatingCountByWorkerId(userId);

        if (avgRating != null) {
            user.setRating(avgRating);
            user.setRatingCount(ratingCount != null ? ratingCount : 0);
            userRepository.save(user);
        }
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void deactivateUser(Long userId) {
        User user = getUserById(userId);
        user.setIsActive(false);
        userRepository.save(user);
    }

    public void activateUser(Long userId) {
        User user = getUserById(userId);
        user.setIsActive(true);
        userRepository.save(user);
    }

}