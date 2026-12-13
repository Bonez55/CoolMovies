package xxx.coolmovies.backend.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.MailException;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import xxx.coolmovies.backend.boundary.EmailGateway;
import xxx.coolmovies.backend.dto.FriendRecommendationRequest;
import xxx.coolmovies.backend.entity.FriendRecommendation;
import xxx.coolmovies.backend.entity.Movie;
import xxx.coolmovies.backend.entity.User;
import xxx.coolmovies.backend.repository.FriendRecommendationRepository;
import xxx.coolmovies.backend.repository.MovieRepository;
import xxx.coolmovies.backend.repository.UserRepository;

import java.util.Map;
import java.util.regex.Pattern;

/** «control» „RekomendavimoValdiklis" (use case „Rekomenduoti filmą draugui"). */
@RestController
@RequestMapping("/api/friend-recommendations")
@CrossOrigin(origins = "*")
public class FriendRecommendationController {

    private static final Logger log = LoggerFactory.getLogger(FriendRecommendationController.class);
    private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    private final FriendRecommendationRepository friendRecommendationRepository;
    private final MovieRepository movieRepository;
    private final UserRepository userRepository;
    private final EmailGateway emailGateway;

    public FriendRecommendationController(FriendRecommendationRepository friendRecommendationRepository,
                                          MovieRepository movieRepository, UserRepository userRepository,
                                          EmailGateway emailGateway) {
        this.friendRecommendationRepository = friendRecommendationRepository;
        this.movieRepository = movieRepository;
        this.userRepository = userRepository;
        this.emailGateway = emailGateway;
    }

    @PostMapping
    public ResponseEntity<?> recommend(Authentication authentication,
                                       @RequestBody FriendRecommendationRequest request) {
        String friendEmail = request.getFriendEmail() == null ? "" : request.getFriendEmail().trim();
        String message = request.getMessage() == null ? "" : request.getMessage().trim();

        // alt: duomenys neteisingi
        if (friendEmail.length() > 255 || !EMAIL.matcher(friendEmail).matches()) {
            return error(HttpStatus.BAD_REQUEST, "Neteisingas el. pašto adresas");
        }
        if (message.length() > 255) {
            return error(HttpStatus.BAD_REQUEST, "Žinutė negali būti ilgesnė nei 255 simboliai");
        }
        Movie movie = request.getMovieId() == null ? null
                : movieRepository.findById(request.getMovieId()).orElse(null);
        if (movie == null) {
            return error(HttpStatus.BAD_REQUEST, "Filmas nerastas");
        }
        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("Naudotojas nerastas"));

        // alt: duomenys teisingi - laiškas perduodamas el. pašto serveriui
        try {
            emailGateway.sendFriendRecommendation(friendEmail, user.getUsername(),
                    movie.getId(), movie.getTitle(), movie.getReleaseYear(), message);
        } catch (MailException e) {
            log.warn("Nepavyko išsiųsti rekomendacijos", e);
            return error(HttpStatus.SERVICE_UNAVAILABLE, "Laiško išsiųsti nepavyko. Bandykite vėliau.");
        }

        // Išsaugoma tik sėkmingai išsiųsta rekomendacija
        FriendRecommendation recommendation = new FriendRecommendation();
        recommendation.setFriendEmail(friendEmail);
        recommendation.setMessage(message.isEmpty() ? null : message);
        recommendation.setUser(user);
        recommendation.setMovie(movie);
        friendRecommendationRepository.save(recommendation);

        return ResponseEntity.ok(Map.of("message", "Rekomendacija išsiųsta adresu " + friendEmail));
    }

    private ResponseEntity<?> error(HttpStatus status, String text) {
        return ResponseEntity.status(status).body(text);
    }
}
