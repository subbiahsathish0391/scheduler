package com.acme.scheduler.web;

import com.acme.scheduler.domain.TimeSlot;
import com.acme.scheduler.repository.TimeSlotRepository;
import com.acme.scheduler.service.SlotService;
import com.acme.scheduler.service.impl.SlotServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Import(SlotServiceImpl.class) // import the actual implementation
public class SlotServiceTest {

	@Autowired
	private SlotService service; // use real bean

	@Autowired
	private TimeSlotRepository repository;

	@Autowired
	private TestEntityManager em;

	private UUID calendarId;
	private Instant now;

	@BeforeEach
	void setup() {
		calendarId = UUID.randomUUID();
		now = Instant.parse("2025-09-29T09:00:00Z");
	}

	@Test
	void createSlot() {
		TimeSlot slot = service.create(calendarId, now, now.plusSeconds(1800));
		assertThat(slot.getId()).isNotNull();
		assertThat(slot.getCalendarId()).isEqualTo(calendarId);
		assertThat(slot.getStatus()).isEqualTo(TimeSlot.Status.FREE);
	}

	@Test
	void updateExistingSlot() {
		TimeSlot original = service.create(calendarId, now, now.plusSeconds(1800));
		Instant newStart = now.plusSeconds(3600);
		Optional<TimeSlot> updated = service.update(original.getId(), newStart, newStart.plusSeconds(1800));
		assertThat(updated).isPresent();
		assertThat(updated.get().getStartAt()).isEqualTo(newStart);
	}

	@Test
	void updateNonExistentSlot() {
		Optional<TimeSlot> result = service.update(UUID.randomUUID(), now, now.plusSeconds(900));
		assertThat(result).isEmpty();
	}

	@Test
	void deleteFreeSlot() {
		TimeSlot slot = service.create(calendarId, now, now.plusSeconds(1800));
		service.delete(slot.getId());
		assertThat(repository.findById(slot.getId())).isEmpty();
	}

	@Test
	void deleteBusySlotShouldNotDelete() {
		TimeSlot slot = service.create(calendarId, now, now.plusSeconds(1800));
		slot.setStatus(TimeSlot.Status.BUSY);
		repository.save(slot);
		service.delete(slot.getId());
		assertThat(repository.findById(slot.getId())).isPresent();
	}
}
