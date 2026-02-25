package com.labourhand.repository;

import com.labourhand.entity.Project;
import com.labourhand.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByOwner(User owner);

    List<Project> findByLocation(String location);

    @Query("SELECT p FROM Project p WHERE p.status = 'OPEN' AND p.location = :location")
    List<Project> findOpenProjectsByLocation(@Param("location") String location);

    List<Project> findByStatus(Project.ProjectStatus status);

    List<Project> findByOwnerOrderByCreatedAtDesc(User owner);

}