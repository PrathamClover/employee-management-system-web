package com.employeemanagement.controller;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RoleTestController {

    @GetMapping("/admin")
    public ResponseEntity<?> adminPublic() {
        return ResponseEntity.ok(Map.of(
            "role", "ADMIN",
            "message", "Public admin endpoint",
            "timestamp", LocalDateTime.now().toString()
        ));
    }

    @GetMapping("/manager")
    public ResponseEntity<?> managerProtected() {
        return ResponseEntity.ok(Map.of(
            "role", "MANAGER",
            "message", "Manager endpoint with JWT required",
            "timestamp", LocalDateTime.now().toString()
        ));
    }
}
