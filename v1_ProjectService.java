package com.labourhand.service;

import com.labourhand.dto.ProjectDTO;
import com.labourhand.entity.Project;
import com.labourhand.entity.User;
import com.labourhand.exception.ResourceNotFoundException;
import com.labourhand.exception.UnauthorizedException;
import com.labourhand.repository.ProjectRepository;
import com.labourhand.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public Project createProject(ProjectDTO projectDTO, Long ownerId) {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Owner not found"));

        if (!owner.getRole().equals(User.UserRole.OWNER)) {
            throw new UnauthorizedException("Only owners can create projects");
        }

        Project project = new Project();
        project.setOwner(owner);
        project.setTitle(projectDTO.getTitle());
        project.setDescription(projectDTO.getDescription());
        project.setBudget(projectDTO.getBudget());
        project.setLocation(projectDTO.getLocation());
        project.setDeadline(projectDTO.getDeadline());
        project.setStatus(Project.ProjectStatus.OPEN);

        return projectRepository.save(project);
    }

    public Project getProjectById(Long projectId) {
        return projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + projectId));
    }

    public List<Project> getProjectsByOwner(Long ownerId) {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Owner not found"));
        return projectRepository.findByOwnerOrderByCreatedAtDesc(owner);
    }

    public List<Project> getOpenProjects() {
        return projectRepository.findByStatus(Project.ProjectStatus.OPEN);
    }

    public List<Project> getProjectsByLocation(String location) {
        return projectRepository.findOpenProjectsByLocation(location);
    }

    public void updateProject(Long projectId, ProjectDTO projectDTO, Long ownerId) {
        Project project = getProjectById(projectId);

        if (!project.getOwner().getId().equals(ownerId)) {
            throw new UnauthorizedException("You can only edit your own projects");
        }

        if (projectDTO.getTitle() != null) project.setTitle(projectDTO.getTitle());
        if (projectDTO.getDescription() != null) project.setDescription(projectDTO.getDescription());
        if (projectDTO.getBudget() != null) project.setBudget(projectDTO.getBudget());
        if (projectDTO.getLocation() != null) project.setLocation(projectDTO.getLocation());
        if (projectDTO.getDeadline() != null) project.setDeadline(projectDTO.getDeadline());

        projectRepository.save(project);
    }

    public void selectWorker(Long projectId, Long workerId, Long ownerId) {
        Project project = getProjectById(projectId);

        if (!project.getOwner().getId().equals(ownerId)) {
            throw new UnauthorizedException("You can only select workers for your own projects");
        }

        User worker = userRepository.findById(workerId)
                .orElseThrow(() -> new ResourceNotFoundException("Worker not found"));

        if (!worker.getRole().equals(User.UserRole.WORKER)) {
            throw new UnauthorizedException("Selected user is not a worker");
        }

        project.setSelectedWorkerId(workerId);
        project.setStatus(Project.ProjectStatus.IN_PROGRESS);
        projectRepository.save(project);
    }

    public void completeProject(Long projectId, Long ownerId) {
        Project project = getProjectById(projectId);

        if (!project.getOwner().getId().equals(ownerId)) {
            throw new UnauthorizedException("You can only complete your own projects");
        }

        project.setStatus(Project.ProjectStatus.COMPLETED);
        projectRepository.save(project);
    }

    public void cancelProject(Long projectId, Long ownerId) {
        Project project = getProjectById(projectId);

        if (!project.getOwner().getId().equals(ownerId)) {
            throw new UnauthorizedException("You can only cancel your own projects");
        }

        project.setStatus(Project.ProjectStatus.CANCELLED);
        projectRepository.save(project);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

}