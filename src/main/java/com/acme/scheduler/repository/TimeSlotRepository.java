package com.acme.scheduler.repository;

import com.acme.scheduler.domain.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface TimeSlotRepository extends JpaRepository<TimeSlot, UUID> {

	@Query("SELECT s FROM TimeSlot s " + "WHERE s.calendarId = :calendarId " + "AND s.startAt <= :to "
			+ "AND s.endAt >= :from")
	List<TimeSlot> findOverlappingSlots(@Param("calendarId") UUID calendarId, @Param("from") Instant from,
			@Param("to") Instant to);

	@Query("SELECT s FROM TimeSlot s " + "WHERE s.calendarId = :calendarId " + "AND s.startAt <= :to "
			+ "AND s.endAt >= :from " + "AND (:status IS NULL OR s.status = :status)")
	List<TimeSlot> findOverlappingSlotsByStatus(@Param("calendarId") UUID calendarId, @Param("from") Instant from,
			@Param("to") Instant to, @Param("status") TimeSlot.Status status);

	// still here if you want legacy calls
	List<TimeSlot> findByCalendarId(UUID calendarId);
}
