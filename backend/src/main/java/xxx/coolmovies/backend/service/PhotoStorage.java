package xxx.coolmovies.backend.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import java.util.regex.Pattern;

/** Keeps profile photos on disk; the database stores only their address. */
@Component
public class PhotoStorage {

    private static final long MAX_BYTES = 2 * 1024 * 1024;
    private static final String URL_PREFIX = "/api/photos/";
    private static final Pattern NAME = Pattern.compile("[0-9a-f-]{36}\\.(jpg|png)");

    private final Path directory;

    public PhotoStorage(@Value("${app.upload-dir}") String directory) {
        this.directory = Path.of(directory);
    }

    /** Returns null if the file is acceptable, otherwise a message for the user. */
    public String check(MultipartFile photo) throws IOException {
        if (photo.getSize() > MAX_BYTES) {
            return "Nuotrauka per didelė (daugiausia 2 MB)";
        }
        return extension(photo.getBytes()) == null ? "Nuotrauka turi būti JPG arba PNG formato" : null;
    }

    /** Saves a checked photo and returns its address. */
    public String save(MultipartFile photo) throws IOException {
        byte[] content = photo.getBytes();
        String name = UUID.randomUUID() + "." + extension(content);
        Files.createDirectories(directory);
        Files.write(directory.resolve(name), content);
        return URL_PREFIX + name;
    }

    public void delete(String url) throws IOException {
        Path file = url == null || !url.startsWith(URL_PREFIX) ? null : find(url.substring(URL_PREFIX.length()));
        if (file != null) {
            Files.deleteIfExists(file);
        }
    }

    /** The stored file, or null if there is no photo with this name. */
    public Path find(String name) {
        if (!NAME.matcher(name).matches()) {
            return null;
        }
        Path file = directory.resolve(name);
        return Files.exists(file) ? file : null;
    }

    // The type is decided by the file's first bytes, not by its name
    private static String extension(byte[] b) {
        if (b.length > 3 && b[0] == (byte) 0xFF && b[1] == (byte) 0xD8 && b[2] == (byte) 0xFF) {
            return "jpg";
        }
        if (b.length > 8 && b[0] == (byte) 0x89 && b[1] == 'P' && b[2] == 'N' && b[3] == 'G') {
            return "png";
        }
        return null;
    }
}
