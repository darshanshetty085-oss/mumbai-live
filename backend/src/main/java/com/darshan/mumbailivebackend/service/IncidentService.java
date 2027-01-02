package com.darshan.mumbailivebackend.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.darshan.mumbailivebackend.dto.CreateIncidentRequest;
import com.darshan.mumbailivebackend.dto.IncidentResponse;
import com.darshan.mumbailivebackend.incident.Incident;
import com.darshan.mumbailivebackend.incident.IncidentRepository;
import com.darshan.mumbailivebackend.incident.IncidentType;

/**
 * Business logic for incidents.
 * Constructor injection: the repository is given by Spring when the service is created.
 */
@Service
public class IncidentService {

	private final IncidentRepository repository;

	public IncidentService(IncidentRepository repository) {
		this.repository = repository;
	}

	@Transactional
	public IncidentResponse create(CreateIncidentRequest request) {
		Incident incident = new Incident();
		incident.setType(request.type());
		incident.setTitle(request.title());
		incident.setDescription(request.description());
		incident.setLatitude(request.latitude());
		incident.setLongitude(request.longitude());
		incident.setLocationName(request.locationName());
		// id, confirmationCount, createdAt, expiresAt and active use the server defaults.
		Incident saved = repository.save(incident);
		return IncidentResponse.from(saved);
	}

	@Transactional(readOnly = true)
	public List<IncidentResponse> listActive(IncidentType type) {
		LocalDateTime now = LocalDateTime.now();
		List<Incident> incidents = (type != null)
				? repository.findByTypeAndExpiresAtAfterOrderByCreatedAtDesc(type, now)
				: repository.findByExpiresAtAfterOrderByCreatedAtDesc(now);
		return incidents.stream()
				.map(IncidentResponse::from)
				.toList();
	}
}
