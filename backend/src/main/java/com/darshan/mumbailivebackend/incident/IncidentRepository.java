package com.darshan.mumbailivebackend.incident;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Data access for incidents.
 * JpaRepository gives save, findById, findAll, delete and more for free.
 */
public interface IncidentRepository extends JpaRepository<Incident, Long> {
}
