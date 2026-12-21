package com.quadstacksolutions.lebastardo_food.config.supabase_config.storage;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class StoredFileTest {

	@Test
	void acceptsZeroSize() {
		assertDoesNotThrow(() -> new StoredFile("images", "a.jpg", "image/jpeg", 0));
	}

	@Test
	void rejectsNullOrBlankMetadataAndNegativeSize() {
		assertThrows(NullPointerException.class, () -> new StoredFile(null, "a.jpg", "image/jpeg", 1));
		assertThrows(IllegalArgumentException.class, () -> new StoredFile(" ", "a.jpg", "image/jpeg", 1));
		assertThrows(NullPointerException.class, () -> new StoredFile("images", null, "image/jpeg", 1));
		assertThrows(IllegalArgumentException.class, () -> new StoredFile("images", " ", "image/jpeg", 1));
		assertThrows(NullPointerException.class, () -> new StoredFile("images", "a.jpg", null, 1));
		assertThrows(IllegalArgumentException.class, () -> new StoredFile("images", "a.jpg", " ", 1));
		assertThrows(IllegalArgumentException.class, () -> new StoredFile("images", "a.jpg", "image/jpeg", -1));
	}
}
