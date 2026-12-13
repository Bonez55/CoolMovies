package xxx.coolmovies.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import xxx.coolmovies.backend.dto.RatingDTO;
import xxx.coolmovies.backend.dto.RatingRequestDTO;
import xxx.coolmovies.backend.security.CurrentUser;
import xxx.coolmovies.backend.service.ReviewService;

/** «control» „FilmoVertinimoValdiklis". */
@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class MovieRatingController {

    private final ReviewService reviewService;
    private final CurrentUser currentUser;

    public MovieRatingController(ReviewService reviewService, CurrentUser currentUser) {
        this.reviewService = reviewService;
        this.currentUser = currentUser;
    }

    // Mano įvertinimas šiam filmui (score = null, jei dar nevertinta)
    @GetMapping("/movies/{movieId}/rate")
    public ResponseEntity<RatingDTO> getMyRating(@PathVariable Long movieId, Authentication auth) {
        return ResponseEntity.ok(reviewService.getMyRating(currentUser.get(auth), movieId));
    }

    // Vertinti filmą (jei jau vertinta, įvertinimas pakeičiamas)
    @PostMapping("/movies/{movieId}/rate")
    public ResponseEntity<RatingDTO> rateMovie(@PathVariable Long movieId, @RequestBody RatingRequestDTO dto,
                                               Authentication auth) {
        return ResponseEntity.ok(reviewService.rateMovie(currentUser.get(auth), movieId, dto));
    }
}
