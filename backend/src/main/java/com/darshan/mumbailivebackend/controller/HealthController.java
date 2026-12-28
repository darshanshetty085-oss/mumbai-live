package com.darshan.mumbailivebackend.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Health endpoint.
 * A controller receives the HTTP request and returns the response.
 * Later the service layer will hold the business logic.
 */
@RestController
@RequestMapping("/api")
public class HealthController {

	@GetMapping("/health")
	public Map<String, String> health() {
		return Map.of(
				"status", "UP",
				"service", "mumbai-live-backend",
				"message", "Mumbai Live backend is running");
	}

}
