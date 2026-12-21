package com.quadstacksolutions.lebastardo_food.config.supabase_config.storage;

import java.net.URI;
import java.time.Duration;
import java.util.List;

// Define las operaciones comunes que debe ofrecer cualquier almacenamiento de ficheros.
public interface FileStorage {

	List<StoredFile> list(String bucket, String prefix, int limit, int offset);

	StoredFile upload(FileUpload file);

	// Sustituye el contenido de un fichero existente conservando su ruta.
	StoredFile replace(FileUpload file);

	byte[] download(StoredFile file);

	void delete(StoredFile file);

	URI createSignedUrl(StoredFile file, Duration validFor);

	// Devuelve la URL estable de un fichero cuyo bucket permite lectura pública.
	URI getPublicUrl(StoredFile file);

	StoredFile rename(StoredFile file, String newPath);
}
