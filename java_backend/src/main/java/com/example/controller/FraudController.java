package com.example.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/fraud")
public class FraudController {

    @PostMapping("/score")
    public ResponseEntity<Map<String, Object>> score(@RequestBody(required = false) Map<String, Object> payload) {
        return ResponseEntity.ok(Map.of("fraud_score", 0.0));
    }
}