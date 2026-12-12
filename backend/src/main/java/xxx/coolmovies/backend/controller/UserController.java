package xxx.coolmovies.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import xxx.coolmovies.backend.dto.UserProfileDTO;
import xxx.coolmovies.backend.entity.Movie;
import xxx.coolmovies.backend.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Gauti profilio informaciją
    @GetMapping("/{userId}/profile")
    public ResponseEntity<UserProfileDTO> getProfile(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getUserProfile(userId));
    }

    // Atnaujinti profilio informaciją
    @PutMapping("/{userId}/profile")
    public ResponseEntity<UserProfileDTO> updateProfile(@PathVariable Long userId, @RequestBody UserProfileDTO dto) {
        return ResponseEntity.ok(userService.updateUserProfile(userId, dto));
    }

    // Pridėti filmą į mėgstamus
    @PostMapping("/{userId}/favorites/{movieId}")
    public ResponseEntity<String> addFavorite(@PathVariable Long userId, @PathVariable Long movieId) {
        userService.addFavoriteMovie(userId, movieId);
        return ResponseEntity.ok("Filmas sėkmingai pridėtas į mėgstamus");
    }

    // Ištrinti filmą iš mėgstamų
    @DeleteMapping("/{userId}/favorites/{movieId}")
    public ResponseEntity<String> removeFavorite(@PathVariable Long userId, @PathVariable Long movieId) {
        userService.removeFavoriteMovie(userId, movieId);
        return ResponseEntity.ok("Filmas pašalintas iš mėgstamų");
    }

    // Gauti visus mėgstamus filmus
    @GetMapping("/{userId}/favorites")
    public ResponseEntity<List<Movie>> getFavorites(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getFavoriteMovies(userId));
    }
}