package com.quadstacksolutions.lebastardo_food.config.supabase_config.storage;

import java.net.URI;

// Define cómo obtener la dirección pública de una imagen.
public interface PublicImageUrls {

	URI getPublicUrl(String path);
}
