package xxx.coolmovies.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import xxx.coolmovies.backend.dto.PopularityReportDTO;
import xxx.coolmovies.backend.entity.Movie;
import xxx.coolmovies.backend.service.ModeratorService;

import java.util.List;

@RestController
@RequestMapping("/api/moderator")
@CrossOrigin(origins = "*")
public class ModeratorController {

    private final ModeratorService moderatorService;

    public ModeratorController(ModeratorService moderatorService) {
        this.moderatorService = moderatorService;
    }

    // Komentarų tvirtinimas
    @PutMapping("/comments/{commentId}/approve")
    public ResponseEntity<String> approveComment(@PathVariable Long commentId) {
        moderatorService.approveComment(commentId);
        return ResponseEntity.ok("Komentaras patvirtintas");
    }

    // Komentarų slėpimas
    @PutMapping("/comments/{commentId}/hide")
    public ResponseEntity<String> hideComment(@PathVariable Long commentId) {
        moderatorService.hideComment(commentId);
        return ResponseEntity.ok("Komentaras paslėptas");
    }

    // Filmų aprašymų tvarkymas
    @PutMapping("/movies/{movieId}/description")
    public ResponseEntity<Movie> updateDescription(@PathVariable Long movieId, @RequestBody String newDescription) {
        return ResponseEntity.ok(moderatorService.updateMovieDescription(movieId, newDescription));
    }

    // Aktorių priskyrimas filmui
    @PostMapping("/movies/{movieId}/actors/{actorId}")
    public ResponseEntity<Movie> addActor(@PathVariable Long movieId, @PathVariable Long actorId,
                                          @RequestParam(defaultValue = "Nenurodyta") String characterName) {
        return ResponseEntity.ok(moderatorService.addActorToMovie(movieId, actorId, characterName));
    }

    // Populiarumo ataskaita
    @GetMapping("/reports/popularity")
    public ResponseEntity<List<PopularityReportDTO>> getPopularityReport() {
        return ResponseEntity.ok(moderatorService.generatePopularityReport());
    }
}