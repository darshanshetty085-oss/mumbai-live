package com.darshan.mumbailivebackend.dto;

import com.darshan.mumbailivebackend.incident.IncidentType;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Input contract for creating an incident.
 * The client cannot set id, confirmationCount, createdAt or expiresAt.
 * Those fields are controlled by the server.
 */
public record CreateIncidentRequest(
		@NotNull IncidentType type,
		@NotBlank @Size(max = 120) String title,
		@Size(max = 1000) String description,
		@NotNull @DecimalMin("-90") @DecimalMax("90") Double latitude,
		@NotNull @DecimalMin("-180") @DecimalMax("180") Double longitude,
		@NotBlank @Size(max = 120) String locationName
) {
}
