package com.darshan.mumbailivebackend.incident;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Data access for incidents.
 * Expired reports are filtered by query (expiresAt > now), not deleted.
 */
public interface IncidentRepository extends JpaRepository<Incident, Long> {

	List<Incident> findByExpiresAtAfterOrderByCreatedAtDesc(LocalDateTime now);

	List<Incident> findByTypeAndExpiresAtAfterOrderByCreatedAtDesc(IncidentType type, LocalDateTime now);
}
