package com.acme.scheduler.web;

import com.acme.scheduler.domain.TimeSlot;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class SlotControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	public void testCreateAndGetSlot() throws Exception {
	    UUID calendarId = UUID.randomUUID();
	    Instant startAt = Instant.parse("2025-09-29T10:00:00Z");
	    Instant endAt = Instant.parse("2025-09-29T10:30:00Z");

	    // 1. Create
	    String response = mockMvc.perform(post("/api/v1/calendars/" + calendarId + "/slots")
	                    .param("startAt", startAt.toString())
	                    .param("endAt", endAt.toString()))
	            .andExpect(status().isOk())
	            .andReturn().getResponse().getContentAsString();

	    System.out.println("Create Response: " + response);

	    // 2. Retrieve with exact range
	    mockMvc.perform(get("/api/v1/calendars/" + calendarId + "/slots")
	                    .param("from", startAt.toString())
	                    .param("to", endAt.toString()))
	            .andExpect(status().isOk());
	}

	@Test
	public void testUpdateNonExistentSlot() throws Exception {
		UUID slotId = UUID.randomUUID();

		mockMvc.perform(put("/api/v1/calendars/slots/" + slotId).param("startAt", "2025-09-29T12:00:00Z").param("endAt",
				"2025-09-29T12:30:00Z")).andExpect(status().isNotFound());
	}

	@Test
	public void testDeleteSlot() throws Exception {
		UUID calendarId = UUID.randomUUID();
		Instant startAt = Instant.parse("2025-09-29T14:00:00Z");
		Instant endAt = Instant.parse("2025-09-29T14:30:00Z");

		String response = mockMvc
				.perform(post("/api/v1/calendars/" + calendarId + "/slots").param("startAt", startAt.toString())
						.param("endAt", endAt.toString()))
				.andExpect(status().isOk()).andReturn().getResponse().getContentAsString();

		TimeSlot slot = objectMapper.readValue(response, TimeSlot.class);

		mockMvc.perform(delete("/api/v1/calendars/slots/" + slot.getId())).andExpect(status().isNoContent());
	}
}