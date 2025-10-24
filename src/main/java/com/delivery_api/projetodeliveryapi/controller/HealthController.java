package com.delivery_api.projetodeliveryapi.controller;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
                "Status", "Up",
                "timestamp", LocalDateTime.now().toString(),
                "Service", "Delivery API"

        );

    }

}
