package xxx.coolmovies.backend.controller;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import xxx.coolmovies.backend.dto.MovieDTO;
import xxx.coolmovies.backend.entity.FavoriteMovie;
import xxx.coolmovies.backend.entity.Movie;
import xxx.coolmovies.backend.entity.User;
import xxx.coolmovies.backend.repository.FavoriteMovieRepository;
import xxx.coolmovies.backend.repository.MovieRepository;
import xxx.coolmovies.backend.repository.UserRepository;

import java.util.List;

/** «control» „MėgstamųFilmųValdiklis" (use case „Tvarkyti mėgstamus filmus"). */
@RestController
@RequestMapping("/api/favorites")
@CrossOrigin(origins = "*")
public class FavoritesController {

    private final FavoriteMovieRepository favoriteMovieRepository;
    private final MovieRepository movieRepository;
    private final UserRepository userRepository;

    public FavoritesController(FavoriteMovieRepository favoriteMovieRepository,
                               MovieRepository movieRepository, UserRepository userRepository) {
        this.favoriteMovieRepository = favoriteMovieRepository;
        this.movieRepository = movieRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public ResponseEntity<List<MovieDTO>> list(Authentication authentication) {
        return ResponseEntity.ok(favoritesOf(currentUser(authentication)));
    }

    // alt [pridėti]; every change answers with the updated list
    @PostMapping("/{movieId}")
    public ResponseEntity<?> add(Authentication authentication, @PathVariable Long movieId) {
        User user = currentUser(authentication);
        Movie movie = movieRepository.findById(movieId).orElse(null);
        if (movie == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Filmas nerastas");
        }
        // opt: filmas jau sąraše
        if (favoriteMovieRepository.existsByUserIdAndMovieId(user.getId(), movieId)) {
            return alreadyAdded();
        }
        FavoriteMovie favorite = new FavoriteMovie();
        favorite.setUser(user);
        favorite.setMovie(movie);
        try {
            favoriteMovieRepository.save(favorite);
        } catch (DataIntegrityViolationException e) {
            return alreadyAdded();
        }
        return ResponseEntity.ok(favoritesOf(user));
    }

    // alt [šalinti]; the confirmation is asked by the Patvirtinimo langas
    @DeleteMapping("/{movieId}")
    public ResponseEntity<List<MovieDTO>> remove(Authentication authentication, @PathVariable Long movieId) {
        User user = currentUser(authentication);
        favoriteMovieRepository.deleteByUserIdAndMovieId(user.getId(), movieId);
        return ResponseEntity.ok(favoritesOf(user));
    }

    private ResponseEntity<?> alreadyAdded() {
        return ResponseEntity.status(HttpStatus.CONFLICT).body("Filmas jau pridėtas");
    }

    private List<MovieDTO> favoritesOf(User user) {
        return favoriteMovieRepository.findByUserId(user.getId()).stream()
                .map(favorite -> toDto(favorite.getMovie()))
                .toList();
    }

    private MovieDTO toDto(Movie movie) {
        MovieDTO dto = new MovieDTO();
        dto.setId(movie.getId());
        dto.setTitle(movie.getTitle());
        dto.setDescription(movie.getDescription());
        dto.setReleaseYear(movie.getReleaseYear());
        return dto;
    }

    private User currentUser(Authentication authentication) {
        return userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("Naudotojas nerastas"));
    }
}
