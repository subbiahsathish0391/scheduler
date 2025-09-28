package com.acme.scheduler.service.impl;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.acme.scheduler.domain.TimeSlot;
import com.acme.scheduler.domain.TimeSlot.Status;
import com.acme.scheduler.repository.TimeSlotRepository;
import com.acme.scheduler.service.SlotService;

@Service
public class SlotServiceImpl implements SlotService {

	private final TimeSlotRepository repository;

	public SlotServiceImpl(TimeSlotRepository repository) {
		this.repository = repository;
	}

	@Override
	public TimeSlot create(UUID calendarId, Instant startAt, Instant endAt) {
		TimeSlot slot = new TimeSlot();
		slot.setId(UUID.randomUUID());
		slot.setCalendarId(calendarId);
		slot.setStartAt(startAt);
		slot.setEndAt(endAt);
		slot.setStatus(TimeSlot.Status.FREE);
		return repository.save(slot);
	}

	@Override
	public List<TimeSlot> getSlots(UUID calendarId, Instant from, Instant to, Status status) {
		if (status != null) {
			return repository.findOverlappingSlotsByStatus(calendarId, from, to, status);
		} else {
			return repository.findOverlappingSlots(calendarId, from, to);
		}
	}

	@Override
	public Optional<TimeSlot> update(UUID slotId, Instant startAt, Instant endAt) {
		return repository.findById(slotId).map(slot -> {
			if (slot.getStatus() == TimeSlot.Status.FREE) {
				slot.setStartAt(startAt);
				slot.setEndAt(endAt);
				return repository.save(slot);
			}
			return slot;
		});
	}

	@Override
	public void delete(UUID slotId) {
		repository.findById(slotId).ifPresent(slot -> {
			if (slot.getStatus() == TimeSlot.Status.FREE) {
				repository.deleteById(slotId);
			}
		});

	}

}
