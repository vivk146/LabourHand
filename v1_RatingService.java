package com.labourhand.service;

import com.labourhand.dto.RatingDTO;
import com.labourhand.entity.Rating;
import com.labourhand.entity.User;
import com.labourhand.entity.Project;
import com.labourhand.exception.ResourceNotFoundException;
import com.labourhand.exception.UnauthorizedException;
import com.labourhand.repository.RatingRepository;
import com.labourhand.repository.UserRepository;
import com.labourhand.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RatingService {

    private final RatingRepository ratingRepository;
    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    private final UserService userService;

    public Rating rateWorker(RatingDTO ratingDTO, Long ownerId) {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Owner not found"));

        User worker = userRepository.findById(ratingDTO.getWorkerId())
                .orElseThrow(() -> new ResourceNotFoundException("Worker not found"));

        Project project = projectRepository.findById(ratingDTO.getProjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        if (!project.getOwner().getId().equals(ownerId)) {
            throw new UnauthorizedException("You can only rate workers on your own projects");
        }

        Rating rating = new Rating();
        rating.setWorkerUser(worker);
        rating.setOwnerUser(owner);
        rating.setProject(project);
        rating.setRating(ratingDTO.getRating());
        rating.setFeedback(ratingDTO.getFeedback());

        Rating savedRating = ratingRepository.save(rating);

        // Update worker's average rating
        userService.updateUserRating(worker.getId());

        return savedRating;
    }

    public List<Rating> getWorkerRatings(Long workerId) {
        User worker = userRepository.findById(workerId)
                .orElseThrow(() -> new ResourceNotFoundException("Worker not found"));
        return ratingRepository.findByWorkerUser(worker);
    }

    public Double getWorkerAverageRating(Long workerId) {
        userRepository.findById(workerId)
                .orElseThrow(() -> new ResourceNotFoundException("Worker not found"));
        return ratingRepository.getAverageRatingByWorkerId(workerId);
    }

}