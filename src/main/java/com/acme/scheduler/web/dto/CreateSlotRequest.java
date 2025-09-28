package com.acme.scheduler.web.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.time.Instant;

@Data
public class CreateSlotRequest {
	@NotNull
	private Instant startAt;
	@NotNull
	private Instant endAt;
}
