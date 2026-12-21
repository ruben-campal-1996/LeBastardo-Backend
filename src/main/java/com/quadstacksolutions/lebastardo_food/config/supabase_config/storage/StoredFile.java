package com.quadstacksolutions.lebastardo_food.config.supabase_config.storage;

import java.util.Objects;

// Representa la referencia persistible de un fichero almacenado externamente.

public record StoredFile(String bucket, String path, String contentType, long size) {

	public StoredFile {
		bucket = requireText(bucket, "bucket");
		path = requireText(path, "path");
		contentType = requireText(contentType, "contentType");
		if (size < 0) {
			throw new IllegalArgumentException("size must not be negative");
		}
	}

	private static String requireText(String value, String field) {
		if (Objects.requireNonNull(value, field + " must not be null").isBlank()) {
			throw new IllegalArgumentException(field + " must not be blank");
		}
		return value;
	}
}
