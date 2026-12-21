package com.quadstacksolutions.lebastardo_food.supabase.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.quadstacksolutions.lebastardo_food.supabase.infrastructure.SupabasePublicImageUrls;
import com.quadstacksolutions.lebastardo_food.supabase.service.PublicImageService;

class PublicImageControllerTest {

	private MockMvc mvc;

	@BeforeEach
	void setUp() {
		var urls = new SupabasePublicImageUrls("https://example.supabase.co", "images");
		mvc = MockMvcBuilders.standaloneSetup(new PublicImageController(new PublicImageService(urls)))
				.addPlaceholderValue("api-endpoint", "/api/v1").build();
	}

	@Test
	void returnsProductImageUrl() throws Exception {
		mvc.perform(get("/api/v1/images/url").param("path", "Platos/jammy-hendrick.jpeg"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.url").value(
						"https://example.supabase.co/storage/v1/object/public/images/Platos/jammy-hendrick.jpeg"));
	}

	@Test
	void rejectsInvalidPath() throws Exception {
		mvc.perform(get("/api/v1/images/url").param("path", "../private/file.png"))
				.andExpect(status().isBadRequest());
	}

	@Test
	void requiresPath() throws Exception {
		mvc.perform(get("/api/v1/images/url")).andExpect(status().isBadRequest());
	}
}
