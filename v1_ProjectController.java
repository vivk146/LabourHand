package com.labourhand.controller;

import com.labourhand.dto.ProjectDTO;
import com.labourhand.entity.Project;
import com.labourhand.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public ResponseEntity<Project> createProject(@Valid @RequestBody ProjectDTO projectDTO, @RequestParam Long ownerId) {
        Project project = projectService.createProject(projectDTO, ownerId);
        return ResponseEntity.status(HttpStatus.CREATED).body(project);
    }

    @GetMapping("/{projectId}")
    public ResponseEntity<Project> getProjectById(@PathVariable Long projectId) {
        Project project = projectService.getProjectById(projectId);
        return ResponseEntity.ok(project);
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Project>> getProjectsByOwner(@PathVariable Long ownerId) {
        List<Project> projects = projectService.getProjectsByOwner(ownerId);
        return ResponseEntity.ok(projects);
    }

    @GetMapping("/open")
    public ResponseEntity<List<Project>> getOpenProjects() {
        List<Project> projects = projectService.getOpenProjects();
        return ResponseEntity.ok(projects);
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<List<Project>> getProjectsByLocation(@PathVariable String location) {
        List<Project> projects = projectService.getProjectsByLocation(location);
        return ResponseEntity.ok(projects);
    }

    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {
        List<Project> projects = projectService.getAllProjects();
        return ResponseEntity.ok(projects);
    }

    @PutMapping("/{projectId}")
    public ResponseEntity<String> updateProject(@PathVariable Long projectId, @Valid @RequestBody ProjectDTO projectDTO, @RequestParam Long ownerId) {
        projectService.updateProject(projectId, projectDTO, ownerId);
        return ResponseEntity.ok("Project updated successfully");
    }

    @PutMapping("/{projectId}/select-worker")
    public ResponseEntity<String> selectWorker(@PathVariable Long projectId, @RequestParam Long workerId, @RequestParam Long ownerId) {
        projectService.selectWorker(projectId, workerId, ownerId);
        return ResponseEntity.ok("Worker selected successfully");
    }

    @PutMapping("/{projectId}/complete")
    public ResponseEntity<String> completeProject(@PathVariable Long projectId, @RequestParam Long ownerId) {
        projectService.completeProject(projectId, ownerId);
        return ResponseEntity.ok("Project completed successfully");
    }

    @PutMapping("/{projectId}/cancel")
    public ResponseEntity<String> cancelProject(@PathVariable Long projectId, @RequestParam Long ownerId) {
        projectService.cancelProject(projectId, ownerId);
        return ResponseEntity.ok("Project cancelled successfully");
    }

}