package com.quadstacksolutions.lebastardo_food.supabase.infrastructure;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class SupabasePublicImageUrlsTest {

	private final SupabasePublicImageUrls imageUrls =
			new SupabasePublicImageUrls("https://example.supabase.co", "images");

	@Test
	void encodesImagePathWithoutChangingItsFolders() {
		assertEquals("https://example.supabase.co/storage/v1/object/public/images/products/caf%C3%A9%20%231.png",
				imageUrls.getPublicUrl("products/café #1.png").toASCIIString());
	}

	@Test
	void rejectsPathsThatCouldChangeTheTarget() {
		assertThrows(IllegalArgumentException.class, () -> imageUrls.getPublicUrl("../private/file.png"));
		assertThrows(IllegalArgumentException.class, () -> imageUrls.getPublicUrl("/file.png"));
		assertThrows(IllegalArgumentException.class, () -> imageUrls.getPublicUrl("folder\\file.png"));
	}
}
