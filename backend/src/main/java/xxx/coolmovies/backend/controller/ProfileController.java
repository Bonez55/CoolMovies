package xxx.coolmovies.backend.controller;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import xxx.coolmovies.backend.dto.UserProfileDTO;
import xxx.coolmovies.backend.entity.User;
import xxx.coolmovies.backend.repository.UserRepository;
import xxx.coolmovies.backend.service.PhotoStorage;

import java.io.IOException;
import java.nio.file.Path;
import java.util.regex.Pattern;

/** «control» „ProfilioValdiklis" (use case „Redaguoti profilį"). */
@RestController
@CrossOrigin(origins = "*")
public class ProfileController {

    private static final Pattern PHONE = Pattern.compile("\\+?[0-9 ]{6,20}");

    private final UserRepository userRepository;
    private final PhotoStorage photoStorage;

    public ProfileController(UserRepository userRepository, PhotoStorage photoStorage) {
        this.userRepository = userRepository;
        this.photoStorage = photoStorage;
    }

    // The user is always taken from the token, so nobody can read or change another profile
    @GetMapping("/api/profile")
    public ResponseEntity<UserProfileDTO> load(Authentication authentication) {
        return ResponseEntity.ok(toDto(currentUser(authentication)));
    }

    @PutMapping(value = "/api/profile", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> update(Authentication authentication,
                                    @RequestParam String username,
                                    @RequestParam(defaultValue = "") String phone,
                                    @RequestParam(required = false) MultipartFile photo) throws IOException {
        String newUsername = username.trim();
        String newPhone = phone.trim();
        boolean changePhoto = photo != null && !photo.isEmpty();

        // alt: duomenys neteisingi - nieko neišsaugoma
        String error = null;
        if (newUsername.length() < 3 || newUsername.length() > 50) {
            error = "Slapyvardį turi sudaryti nuo 3 iki 50 simbolių";
        } else if (!newPhone.isEmpty() && !PHONE.matcher(newPhone).matches()) {
            error = "Neteisingas telefono numeris";
        } else if (changePhoto) {
            error = photoStorage.check(photo);
        }
        if (error != null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        // alt: duomenys teisingi - išsaugoma
        User user = currentUser(authentication);
        user.setUsername(newUsername);
        user.setPhone(newPhone.isEmpty() ? null : newPhone);

        // opt: naudotojas nori pakeisti nuotrauką
        String oldPhoto = user.getProfilePictureUrl();
        if (changePhoto) {
            user.setProfilePictureUrl(photoStorage.save(photo));
        }
        userRepository.save(user);
        if (changePhoto) {
            photoStorage.delete(oldPhoto);
        }
        return ResponseEntity.ok(toDto(user));
    }

    // Open without a token, because an <img> tag cannot send one; the names are random
    @GetMapping("/api/photos/{name}")
    public ResponseEntity<Resource> photo(@PathVariable String name) {
        Path file = photoStorage.find(name);
        if (file == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        MediaType type = name.endsWith(".png") ? MediaType.IMAGE_PNG : MediaType.IMAGE_JPEG;
        return ResponseEntity.ok().contentType(type).body(new FileSystemResource(file));
    }

    private User currentUser(Authentication authentication) {
        return userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("Naudotojas nerastas"));
    }

    private UserProfileDTO toDto(User user) {
        UserProfileDTO dto = new UserProfileDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setUsername(user.getUsername());
        dto.setPhone(user.getPhone());
        dto.setProfilePictureUrl(user.getProfilePictureUrl());
        return dto;
    }
}
