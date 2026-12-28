package com.darshan.mumbailivebackend.incident;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * One crowdsourced disruption report.
 * The type is stored as a STRING, so the database stays readable and
 * adding a new type later does not break old rows.
 */
@Entity
@Table(name = "incidents")
@Getter
@Setter
@NoArgsConstructor
public class Incident {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private IncidentType type;

	@Column(nullable = false, length = 120)
	private String title;

	@Column(length = 500)
	private String description;

	@Column(nullable = false)
	private String area;

	@Column(nullable = false)
	private Double latitude;

	@Column(nullable = false)
	private Double longitude;

	@Column(nullable = false)
	private int confirmationCount = 1;

	private LocalDateTime reportedAt;

	private LocalDateTime expiresAt;

	@Column(nullable = false)
	private boolean active = true;

	@PrePersist
	void onCreate() {
		LocalDateTime now = LocalDateTime.now();
		if (reportedAt == null) {
			reportedAt = now;
		}
		if (expiresAt == null) {
			expiresAt = reportedAt.plusHours(3);
		}
	}
}
