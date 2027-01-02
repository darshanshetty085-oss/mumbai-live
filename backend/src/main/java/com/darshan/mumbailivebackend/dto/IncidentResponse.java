package com.darshan.mumbailivebackend.dto;

import java.time.LocalDateTime;

import com.darshan.mumbailivebackend.incident.Incident;
import com.darshan.mumbailivebackend.incident.IncidentType;

/**
 * Output contract for an incident.
 * The entity is never returned directly.
 */
public record IncidentResponse(
		Long id,
		IncidentType type,
		String title,
		String description,
		Double latitude,
		Double longitude,
		String locationName,
		int confirmationCount,
		LocalDateTime createdAt,
		LocalDateTime expiresAt
) {
	public static IncidentResponse from(Incident incident) {
		return new IncidentResponse(
				incident.getId(),
				incident.getType(),
				incident.getTitle(),
				incident.getDescription(),
				incident.getLatitude(),
				incident.getLongitude(),
				incident.getLocationName(),
				incident.getConfirmationCount(),
				incident.getCreatedAt(),
				incident.getExpiresAt());
	}
}
