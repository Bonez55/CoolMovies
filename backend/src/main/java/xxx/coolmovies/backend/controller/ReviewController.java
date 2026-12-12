package xxx.coolmovies.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import xxx.coolmovies.backend.dto.CommentRequestDTO;
import xxx.coolmovies.backend.dto.RatingRequestDTO;
import xxx.coolmovies.backend.entity.Comment;
import xxx.coolmovies.backend.entity.Rating;
import xxx.coolmovies.backend.service.ReviewService;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    // --- KOMENTARAI ---

    // Rašyti komentarą (kol kas userId siunčiame per URL, vėliau naudosime JWT)
    @PostMapping("/movies/{movieId}/comments")
    public ResponseEntity<Comment> addComment(@PathVariable Long movieId, @RequestParam Long userId, @RequestBody CommentRequestDTO dto) {
        return ResponseEntity.ok(reviewService.addComment(userId, movieId, dto));
    }

    // Redaguoti komentarą
    @PutMapping("/comments/{commentId}")
    public ResponseEntity<Comment> editComment(@PathVariable Long commentId, @RequestParam Long userId, @RequestBody CommentRequestDTO dto) {
        return ResponseEntity.ok(reviewService.editComment(userId, commentId, dto));
    }

    // Ištrinti komentarą
    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<String> deleteComment(@PathVariable Long commentId, @RequestParam Long userId) {
        reviewService.deleteComment(userId, commentId);
        return ResponseEntity.ok("Komentaras sėkmingai ištrintas");
    }

    // Gauti filmo komentarus
    @GetMapping("/movies/{movieId}/comments")
    public ResponseEntity<List<Comment>> getComments(@PathVariable Long movieId) {
        return ResponseEntity.ok(reviewService.getMovieComments(movieId));
    }

    // --- VERTINIMAI ---

    // Vertinti filmą
    @PostMapping("/movies/{movieId}/rate")
    public ResponseEntity<Rating> rateMovie(@PathVariable Long movieId, @RequestParam Long userId, @RequestBody RatingRequestDTO dto) {
        return ResponseEntity.ok(reviewService.rateMovie(userId, movieId, dto));
    }
}