package com.quadstacksolutions.lebastardo_food.config.supabase_config.storage;

import java.util.Arrays;
import java.util.Objects;

// Agrupa el contenido y los metadatos de un fichero listo para ser almacenado.

public record FileUpload(String bucket, String path, String contentType, byte[] content) {

	public FileUpload {
		bucket = requireText(bucket, "bucket");
		path = requireText(path, "path");
		contentType = requireText(contentType, "contentType");
		content = Arrays.copyOf(Objects.requireNonNull(content, "content must not be null"), content.length);
	}

	@Override
	public byte[] content() {
		return Arrays.copyOf(content, content.length);
	}

	private static String requireText(String value, String field) {
		if (Objects.requireNonNull(value, field + " must not be null").isBlank()) {
			throw new IllegalArgumentException(field + " must not be blank");
		}
		return value;
	}
}
