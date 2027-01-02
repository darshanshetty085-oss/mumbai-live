package com.darshan.mumbailivebackend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.darshan.mumbailivebackend.dto.CreateIncidentRequest;
import com.darshan.mumbailivebackend.dto.IncidentResponse;
import com.darshan.mumbailivebackend.incident.IncidentType;
import com.darshan.mumbailivebackend.service.IncidentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/incidents")
public class IncidentController {

	private final IncidentService service;

	public IncidentController(IncidentService service) {
		this.service = service;
	}

	@PostMapping
	public ResponseEntity<IncidentResponse> create(@Valid @RequestBody CreateIncidentRequest request) {
		IncidentResponse created = service.create(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}

	@GetMapping
	public List<IncidentResponse> listActive(@RequestParam(required = false) IncidentType type) {
		return service.listActive(type);
	}
}
