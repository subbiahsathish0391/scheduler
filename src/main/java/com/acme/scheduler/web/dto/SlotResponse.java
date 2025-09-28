package com.acme.scheduler.web.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
@AllArgsConstructor
public class SlotResponse {
	private UUID id;
	private UUID calendarId;
	private Instant startAt;
	private Instant endAt;
	private String status;
	private Integer version;
}
