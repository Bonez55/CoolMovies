package xxx.coolmovies.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import xxx.coolmovies.backend.dto.CommentDTO;
import xxx.coolmovies.backend.dto.CommentRequestDTO;
import xxx.coolmovies.backend.security.CurrentUser;
import xxx.coolmovies.backend.service.ReviewService;

import java.util.List;

/** «control» „KomentaroRašymoValdiklis". */
@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class CommentWritingController {

    private final ReviewService reviewService;
    private final CurrentUser currentUser;

    public CommentWritingController(ReviewService reviewService, CurrentUser currentUser) {
        this.reviewService = reviewService;
        this.currentUser = currentUser;
    }

    // Gauti filmo komentarus (galima ir neprisijungus)
    @GetMapping("/movies/{movieId}/comments")
    public ResponseEntity<List<CommentDTO>> getComments(@PathVariable Long movieId) {
        return ResponseEntity.ok(reviewService.getMovieComments(movieId));
    }

    // Rašyti komentarą
    @PostMapping("/movies/{movieId}/comments")
    public ResponseEntity<CommentDTO> addComment(@PathVariable Long movieId, @RequestBody CommentRequestDTO dto,
                                                 Authentication auth) {
        return ResponseEntity.ok(reviewService.addComment(currentUser.get(auth), movieId, dto));
    }
}
