package com.labourhand.controller;

import com.labourhand.entity.User;
import com.labourhand.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/owners")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OwnerController {

    private final UserService userService;

    @GetMapping("/{ownerId}")
    public ResponseEntity<User> getOwnerById(@PathVariable Long ownerId) {
        User owner = userService.getUserById(ownerId);
        return ResponseEntity.ok(owner);
    }

}