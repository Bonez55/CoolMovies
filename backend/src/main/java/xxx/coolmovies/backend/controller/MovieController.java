package xxx.coolmovies.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import xxx.coolmovies.backend.dto.MovieDTO;
import xxx.coolmovies.backend.service.MovieService;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@CrossOrigin(origins = "*")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    // PA: Peržiūrėti filmų sąrašą
    @GetMapping
    public ResponseEntity<List<MovieDTO>> getMovies(@RequestParam(required = false) String search) {
        if (search != null && !search.isEmpty()) {
            // PA: Ieškoti filmo pagal pavadinimą
            return ResponseEntity.ok(movieService.searchMovies(search));
        }
        return ResponseEntity.ok(movieService.getAllMovies());
    }
}