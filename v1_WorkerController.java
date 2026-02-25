package com.labourhand.controller;

import com.labourhand.entity.User;
import com.labourhand.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workers")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class WorkerController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<User>> getAllWorkers() {
        List<User> workers = userService.getAllWorkers();
        return ResponseEntity.ok(workers);
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<List<User>> getWorkersByLocation(@PathVariable String location) {
        List<User> workers = userService.getWorkersByLocation(location);
        return ResponseEntity.ok(workers);
    }

    @GetMapping("/nearby/{location}")
    public ResponseEntity<List<User>> getNearbyWorkers(@PathVariable String location) {
        List<User> workers = userService.getNearbyWorkers(location);
        return ResponseEntity.ok(workers);
    }

    @GetMapping("/{workerId}")
    public ResponseEntity<User> getWorkerById(@PathVariable Long workerId) {
        User worker = userService.getUserById(workerId);
        return ResponseEntity.ok(worker);
    }

}