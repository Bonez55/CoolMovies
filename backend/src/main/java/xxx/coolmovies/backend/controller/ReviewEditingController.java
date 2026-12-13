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

/** «control» „Komentaro/vertinimoRedagavimoValdiklis". */
@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class ReviewEditingController {

    private final ReviewService reviewService;
    private final CurrentUser currentUser;

    public ReviewEditingController(ReviewService reviewService, CurrentUser currentUser) {
        this.reviewService = reviewService;
        this.currentUser = currentUser;
    }

    // Komentarų ir vertinimų sąrašo langui („Mano vertinimai")
    @GetMapping("/mine")
    public ResponseEntity<List<MyReviewDTO>> getMyReviews(Authentication auth) {
        return ResponseEntity.ok(reviewService.getMyReviews(currentUser.get(auth)));
    }

    // Redaguoti savo komentarą
    @PutMapping("/comments/{commentId}")
    public ResponseEntity<CommentDTO> editComment(@PathVariable Long commentId, @RequestBody CommentRequestDTO dto,
                                                  Authentication auth) {
        return ResponseEntity.ok(reviewService.editComment(currentUser.get(auth), commentId, dto));
    }

    // Redaguoti savo įvertinimą
    @PutMapping("/movies/{movieId}/rate")
    public ResponseEntity<RatingDTO> editRating(@PathVariable Long movieId, @RequestBody RatingRequestDTO dto,
                                                Authentication auth) {
        return ResponseEntity.ok(reviewService.rateMovie(currentUser.get(auth), movieId, dto));
    }
}
