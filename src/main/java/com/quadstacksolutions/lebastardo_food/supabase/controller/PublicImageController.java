package com.quadstacksolutions.lebastardo_food.supabase.controller;

import java.net.URI;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.quadstacksolutions.lebastardo_food.supabase.service.PublicImageService;

// Expone la URL pública de una imagen a partir de su ruta en el bucket.
@RestController
@RequestMapping("${api-endpoint}/images")
public class PublicImageController {

	private final PublicImageService imageService;

	public PublicImageController(PublicImageService imageService) {
		this.imageService = imageService;
	}

	@GetMapping("/url")
	public ImageUrlResponse getUrl(@RequestParam String path) {
		try {
			return new ImageUrlResponse(imageService.getUrl(path));
		} catch (IllegalArgumentException ex) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid image path", ex);
		}
	}

	public record ImageUrlResponse(URI url) {}
}
