package cooksystem.server.controllers;

import cooksystem.server.services.HealthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// temporary test endpoint - should display "Server is running"

@RestController
@RequestMapping("/")
@RequiredArgsConstructor
public class HealthController {
    private final HealthService healthService;

    @GetMapping
    public String healthCheck() {
        return healthService.checkHealth();
    }
}
