package com.labourhand.repository;

import com.labourhand.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    Optional<User> findByEmailAndIsActiveTrue(String email);

    List<User> findByRole(User.UserRole role);

    List<User> findByLocationAndRole(String location, User.UserRole role);

    List<User> findByIsActiveTrueOrderByRatingDesc();

    @Query("SELECT u FROM User u WHERE u.role = 'WORKER' AND u.location = :location AND u.isActive = true")
    List<User> findNearbyWorkers(@Param("location") String location);

}