package com.quadstacksolutions.lebastardo_food.config.supabase_config.storage;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class FileUploadTest {

	@Test
	void rejectsNullOrBlankMetadataAndNullContent() {
		assertThrows(NullPointerException.class, () -> new FileUpload(null, "a.jpg", "image/jpeg", new byte[0]));
		assertThrows(IllegalArgumentException.class, () -> new FileUpload(" ", "a.jpg", "image/jpeg", new byte[0]));
		assertThrows(NullPointerException.class, () -> new FileUpload("images", null, "image/jpeg", new byte[0]));
		assertThrows(IllegalArgumentException.class, () -> new FileUpload("images", " ", "image/jpeg", new byte[0]));
		assertThrows(NullPointerException.class, () -> new FileUpload("images", "a.jpg", null, new byte[0]));
		assertThrows(IllegalArgumentException.class, () -> new FileUpload("images", "a.jpg", " ", new byte[0]));
		assertThrows(NullPointerException.class, () -> new FileUpload("images", "a.jpg", "image/jpeg", null));
	}

	@Test
	void contentIsProtectedFromExternalChanges() {
		byte[] original = {1, 2};
		var upload = new FileUpload("images", "a.jpg", "image/jpeg", original);
		original[0] = 9;
		byte[] returned = upload.content();
		returned[1] = 9;
		assertArrayEquals(new byte[] {1, 2}, upload.content());
	}
}
