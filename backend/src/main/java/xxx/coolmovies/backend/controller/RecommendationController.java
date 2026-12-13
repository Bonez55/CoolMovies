package xxx.coolmovies.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import xxx.coolmovies.backend.dto.MovieDTO;
import xxx.coolmovies.backend.security.CurrentUser;
import xxx.coolmovies.backend.service.RecommendationService;

import java.util.List;

/** «control» „RekomendacijųValdiklis" (use case „Gauti rekomendacijas"). */
@RestController
@RequestMapping("/api/recommendations")
@CrossOrigin(origins = "*")
public class RecommendationController {

    private final RecommendationService recommendationService;
    private final CurrentUser currentUser;

    public RecommendationController(RecommendationService recommendationService, CurrentUser currentUser) {
        this.recommendationService = recommendationService;
        this.currentUser = currentUser;
    }

    @GetMapping
    public ResponseEntity<List<MovieDTO>> getRecommendations(Authentication auth) {
        return ResponseEntity.ok(recommendationService.getRecommendations(currentUser.get(auth)));
    }
}
