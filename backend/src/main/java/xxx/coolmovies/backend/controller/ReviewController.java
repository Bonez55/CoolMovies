package xxx.coolmovies.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import xxx.coolmovies.backend.dto.CommentDTO;
import xxx.coolmovies.backend.dto.CommentRequestDTO;
import xxx.coolmovies.backend.dto.MyReviewDTO;
import xxx.coolmovies.backend.dto.RatingDTO;
import xxx.coolmovies.backend.dto.RatingRequestDTO;
import xxx.coolmovies.backend.security.CurrentUser;
import xxx.coolmovies.backend.service.ReviewService;

import java.util.List;

/** Komentarai ir vertinimai. Naudotojas nustatomas pagal JWT tokeną (Authorization: Bearer ...). */
@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class ReviewController {

    private final ReviewService reviewService;
    private final CurrentUser currentUser;

    public ReviewController(ReviewService reviewService, CurrentUser currentUser) {
        this.reviewService = reviewService;
        this.currentUser = currentUser;
    }

    // --- KOMENTARAI ---

    // Rašyti komentarą
    @PostMapping("/movies/{movieId}/comments")
    public ResponseEntity<CommentDTO> addComment(@PathVariable Long movieId, @RequestBody CommentRequestDTO dto,
                                                 Authentication auth) {
        return ResponseEntity.ok(reviewService.addComment(currentUser.get(auth), movieId, dto));
    }

    // Redaguoti komentarą
    @PutMapping("/comments/{commentId}")
    public ResponseEntity<CommentDTO> editComment(@PathVariable Long commentId, @RequestBody CommentRequestDTO dto,
                                                  Authentication auth) {
        return ResponseEntity.ok(reviewService.editComment(currentUser.get(auth), commentId, dto));
    }

    // Ištrinti komentarą
    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<String> deleteComment(@PathVariable Long commentId, Authentication auth) {
        reviewService.deleteComment(currentUser.get(auth), commentId);
        return ResponseEntity.ok("Komentaras sėkmingai ištrintas");
    }

    // Gauti filmo komentarus (galima ir neprisijungus)
    @GetMapping("/movies/{movieId}/comments")
    public ResponseEntity<List<CommentDTO>> getComments(@PathVariable Long movieId) {
        return ResponseEntity.ok(reviewService.getMovieComments(movieId));
    }

    // „Mano vertinimai": prisijungusio naudotojo vertinimai ir komentarai
    @GetMapping("/mine")
    public ResponseEntity<List<MyReviewDTO>> getMyReviews(Authentication auth) {
        return ResponseEntity.ok(reviewService.getMyReviews(currentUser.get(auth)));
    }

    // --- VERTINIMAI ---

    // Mano įvertinimas šiam filmui (score = null, jei dar nevertinta)
    @GetMapping("/movies/{movieId}/rate")
    public ResponseEntity<RatingDTO> getMyRating(@PathVariable Long movieId, Authentication auth) {
        return ResponseEntity.ok(reviewService.getMyRating(currentUser.get(auth), movieId));
    }

    // Vertinti filmą (arba pakeisti savo įvertinimą)
    @PostMapping("/movies/{movieId}/rate")
    public ResponseEntity<RatingDTO> rateMovie(@PathVariable Long movieId, @RequestBody RatingRequestDTO dto,
                                               Authentication auth) {
        return ResponseEntity.ok(reviewService.rateMovie(currentUser.get(auth), movieId, dto));
    }

    // Pašalinti savo įvertinimą
    @DeleteMapping("/movies/{movieId}/rate")
    public ResponseEntity<RatingDTO> removeRating(@PathVariable Long movieId, Authentication auth) {
        return ResponseEntity.ok(reviewService.removeRating(currentUser.get(auth), movieId));
    }
}
