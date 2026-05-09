package com.isyeon.elkproject.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class ApiController {

    @GetMapping("/api")
    public Map<String, Object> healthCheck() {
        return Map.of(
                "status", "OK",
                "message", "ELK Project is running successfully",
                "timestamp", LocalDateTime.now().toString()
        );
    }
}
