package xxx.coolmovies.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import xxx.coolmovies.backend.dto.RatingDTO;
import xxx.coolmovies.backend.security.CurrentUser;
import xxx.coolmovies.backend.service.ReviewService;

/** «control» „Komentaro/vertinimoŠalinimoValdiklis". */
@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class ReviewDeletionController {

    private final ReviewService reviewService;
    private final CurrentUser currentUser;

    public ReviewDeletionController(ReviewService reviewService, CurrentUser currentUser) {
        this.reviewService = reviewService;
        this.currentUser = currentUser;
    }

    // Ištrinti savo komentarą
    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<String> deleteComment(@PathVariable Long commentId, Authentication auth) {
        reviewService.deleteComment(currentUser.get(auth), commentId);
        return ResponseEntity.ok("Komentaras sėkmingai ištrintas");
    }

    // Pašalinti savo įvertinimą
    @DeleteMapping("/movies/{movieId}/rate")
    public ResponseEntity<RatingDTO> removeRating(@PathVariable Long movieId, Authentication auth) {
        return ResponseEntity.ok(reviewService.removeRating(currentUser.get(auth), movieId));
    }
}
