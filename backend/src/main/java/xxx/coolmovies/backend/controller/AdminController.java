package xxx.coolmovies.backend.controller;

import xxx.coolmovies.backend.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import xxx.coolmovies.backend.dto.GenreRequestDTO;
import xxx.coolmovies.backend.dto.MovieDTO;
import xxx.coolmovies.backend.dto.MovieRequestDTO;
import xxx.coolmovies.backend.entity.Genre;
import xxx.coolmovies.backend.service.AdminService;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // --- FILMŲ VALDYMAS ---

    @PostMapping("/movies")
    public ResponseEntity<MovieDTO> createMovie(@RequestBody MovieRequestDTO dto) {
        return ResponseEntity.ok(adminService.addMovie(dto));
    }

    @PutMapping("/movies/{id}")
    public ResponseEntity<MovieDTO> editMovie(@PathVariable Long id, @RequestBody MovieRequestDTO dto) {
        return ResponseEntity.ok(adminService.updateMovie(id, dto));
    }

    @DeleteMapping("/movies/{id}")
    public ResponseEntity<String> deleteMovie(@PathVariable Long id) {
        adminService.deleteMovie(id);
        return ResponseEntity.ok("Filmas sėkmingai archyvuotas");
    }

    // --- ŽANRŲ VALDYMAS ---

    @GetMapping("/genres")
    public ResponseEntity<List<Genre>> getAllGenres() {
        return ResponseEntity.ok(adminService.getAllGenres());
    }

    @PostMapping("/genres")
    public ResponseEntity<Genre> createGenre(@RequestBody GenreRequestDTO dto) {
        return ResponseEntity.ok(adminService.addGenre(dto));
    }

    @PutMapping("/genres/{id}")
    public ResponseEntity<Genre> updateGenre(@PathVariable Long id, @RequestBody GenreRequestDTO dto) {
        return ResponseEntity.ok(adminService.updateGenre(id, dto));
    }

    @DeleteMapping("/genres/{id}")
    public ResponseEntity<String> deleteGenre(@PathVariable Long id) {
        adminService.deleteGenre(id);
        return ResponseEntity.ok("Žanras sėkmingai ištrintas");
    }

    // --- NAUDOTOJŲ VALDYMAS ---


    @PutMapping("/users/{userId}/role")
    public ResponseEntity<String> changeUserRole(
            @PathVariable Long userId,
            @RequestParam String newRole,
            @RequestParam(required = false, defaultValue = "") String comment) {
        return ResponseEntity.ok(adminService.changeUserRole(userId, newRole, comment));
    }

    // Gauti visus vartotojus
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }
}