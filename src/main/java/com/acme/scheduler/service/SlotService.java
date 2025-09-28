package com.acme.scheduler.service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.acme.scheduler.domain.TimeSlot;

public interface SlotService {
	TimeSlot create(UUID calendarId, Instant startAt, Instant endAt);
	List<TimeSlot> getSlots(UUID calendarId, Instant from, Instant to, TimeSlot.Status status);
	Optional<TimeSlot> update(UUID slotId, Instant startAt, Instant endAt);
	void delete(UUID slotId);
}
