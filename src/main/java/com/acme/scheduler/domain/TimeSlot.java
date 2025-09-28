package com.acme.scheduler.domain;

import lombok.*;

import javax.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "time_slots")
@Getter
@Setter
@NoArgsConstructor
public class TimeSlot {
	@Id
	private UUID id;

	private UUID calendarId;
	private Instant startAt;
	private Instant endAt;

	@Enumerated(EnumType.STRING)
	private Status status;

	public enum Status {
		FREE, BUSY
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public UUID getCalendarId() {
		return calendarId;
	}

	public void setCalendarId(UUID calendarId) {
		this.calendarId = calendarId;
	}

	public Instant getStartAt() {
		return startAt;
	}

	public void setStartAt(Instant startAt) {
		this.startAt = startAt;
	}

	public Instant getEndAt() {
		return endAt;
	}

	public void setEndAt(Instant endAt) {
		this.endAt = endAt;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}
}
