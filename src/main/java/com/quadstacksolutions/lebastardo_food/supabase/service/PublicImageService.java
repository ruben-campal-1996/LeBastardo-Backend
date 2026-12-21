package com.quadstacksolutions.lebastardo_food.supabase.service;

import java.net.URI;

import org.springframework.stereotype.Service;

import com.quadstacksolutions.lebastardo_food.config.supabase_config.storage.PublicImageUrls;

// Facilita la URL pública de una imagen a partir de su ruta de almacenamiento.
@Service
public class PublicImageService {

	private final PublicImageUrls imageUrls;

	public PublicImageService(PublicImageUrls imageUrls) {
		this.imageUrls = imageUrls;
	}

	public URI getUrl(String path) {
		return imageUrls.getPublicUrl(path);
	}
}
