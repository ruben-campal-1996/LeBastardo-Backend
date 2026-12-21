package com.quadstacksolutions.lebastardo_food.supabase.infrastructure;

import java.net.URI;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

import com.quadstacksolutions.lebastardo_food.config.supabase_config.storage.PublicImageUrls;

// Construye enlaces públicos a imágenes del bucket configurado en Supabase.
@Component
public class SupabasePublicImageUrls implements PublicImageUrls {

	private final String baseUrl;
	private final String bucket;

	public SupabasePublicImageUrls(@Value("${supabase.url}") String baseUrl,
			@Value("${supabase.bucket.images}") String bucket) {
		this.baseUrl = baseUrl;
		this.bucket = bucket;
	}

	@Override
	public URI getPublicUrl(String path) {
		if (path == null || path.isBlank() || Arrays.stream(path.split("/", -1))
				.anyMatch(segment -> segment.isBlank() || segment.equals(".") || segment.equals("..")
						|| segment.contains("\\"))) {
			throw new IllegalArgumentException("Invalid image path");
		}
		UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(baseUrl)
				.pathSegment("storage", "v1", "object", "public", bucket);
		for (String segment : path.split("/")) {
			builder.pathSegment(segment);
		}
		return builder.build().encode().toUri();
	}
}
