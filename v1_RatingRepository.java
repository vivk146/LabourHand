package com.labourhand.repository;

import com.labourhand.entity.Rating;
import com.labourhand.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {

    List<Rating> findByWorkerUser(User worker);

    @Query("SELECT AVG(r.rating) FROM Rating r WHERE r.workerUser.id = :workerId")
    Double getAverageRatingByWorkerId(@Param("workerId") Long workerId);

    @Query("SELECT COUNT(r) FROM Rating r WHERE r.workerUser.id = :workerId")
    Integer getRatingCountByWorkerId(@Param("workerId") Long workerId);

}