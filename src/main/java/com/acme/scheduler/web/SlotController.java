package com.acme.scheduler.web;

import com.acme.scheduler.domain.TimeSlot;
import com.acme.scheduler.service.SlotService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/calendars")
public class SlotController {

	private final SlotService service;

	public SlotController(SlotService service) {
		this.service = service;
	}

	@PostMapping("/{calendarId}/slots")
	public TimeSlot create(@PathVariable UUID calendarId, @RequestParam Instant startAt, @RequestParam Instant endAt) {
		return service.create(calendarId, startAt, endAt);
	}

	@GetMapping("/{calendarId}/slots")
	public List<TimeSlot> get(@PathVariable UUID calendarId, @RequestParam Instant from, @RequestParam Instant to,
			@RequestParam(required = false) TimeSlot.Status status) {
		return service.getSlots(calendarId, from, to, status);
	}

	@PutMapping("/slots/{slotId}")
	public ResponseEntity<TimeSlot> update(@PathVariable UUID slotId, @RequestParam Instant startAt,
			@RequestParam Instant endAt) {
		return service.update(slotId, startAt, endAt).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/slots/{slotId}")
	public ResponseEntity<Void> delete(@PathVariable UUID slotId) {
		service.delete(slotId);
		return ResponseEntity.noContent().build();
	}

}
