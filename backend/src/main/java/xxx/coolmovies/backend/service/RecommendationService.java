package xxx.coolmovies.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import xxx.coolmovies.backend.dto.MovieDTO;
import xxx.coolmovies.backend.entity.Genre;
import xxx.coolmovies.backend.entity.Movie;
import xxx.coolmovies.backend.entity.Rating;
import xxx.coolmovies.backend.entity.Recommendation;
import xxx.coolmovies.backend.entity.User;
import xxx.coolmovies.backend.repository.MovieRepository;
import xxx.coolmovies.backend.repository.RatingRepository;
import xxx.coolmovies.backend.repository.RecommendationRepository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.stream.Collectors;

/** Rekomendacijos pagal žanrus, kuriuos naudotojas vertina geriausiai. */
@Service
public class RecommendationService {

    private static final int MAX_RECOMMENDATIONS = 8;
    /** Žanras laikomas patinkančiu, jei naudotojo vertinimų vidurkis jame ne mažesnis. */
    private static final double LIKED_FROM = 6;

    private final RatingRepository ratingRepository;
    private final MovieRepository movieRepository;
    private final RecommendationRepository recommendationRepository;

    public RecommendationService(RatingRepository ratingRepository, MovieRepository movieRepository,
                                 RecommendationRepository recommendationRepository) {
        this.ratingRepository = ratingRepository;
        this.movieRepository = movieRepository;
        this.recommendationRepository = recommendationRepository;
    }

    // PA: Gauti rekomendacijas
    @Transactional
    public List<MovieDTO> getRecommendations(User user) {
        List<Rating> ratings = ratingRepository.findByUserId(user.getId());
        Set<Long> rated = ratings.stream().map(r -> r.getMovie().getId()).collect(Collectors.toSet());
        List<Movie> unrated = movieRepository.findAll().stream()
                .filter(m -> !m.isArchived() && !rated.contains(m.getId()))
                .toList();

        // Kiekvieno žanro naudotojo vertinimų vidurkis
        Map<Long, Double> genreAverages = ratings.stream()
                .flatMap(r -> r.getMovie().getGenres().stream().map(g -> Map.entry(g.getId(), r.getScore())))
                .collect(Collectors.groupingBy(Map.Entry::getKey, Collectors.averagingInt(Map.Entry::getValue)));

        List<Recommendation> picks = unrated.stream()
                .map(m -> recommendation(user, m, genreMatch(m, genreAverages)))
                .filter(r -> r.getMatchScore() * 10 >= LIKED_FROM)
                .toList();

        // alt: pomėgiai dar nežinomi arba jų neatitinka nė vienas filmas - siūlomi geriausiai įvertinti
        // filmai iš dar nevertintų žanrų (nepatikę žanrai praleidžiami)
        if (picks.isEmpty()) {
            picks = unrated.stream()
                    .filter(m -> genreMatch(m, genreAverages) == 0)
                    .map(m -> recommendation(user, m, averageOf(m) / 10)).toList();
        }
        picks = picks.stream()
                .sorted(Comparator.comparing(Recommendation::getMatchScore)
                        .thenComparing(r -> averageOf(r.getMovie())).reversed()
                        .thenComparing(r -> r.getMovie().getId()))
                .limit(MAX_RECOMMENDATIONS)
                .toList();

        // Naujos rekomendacijos pakeičia ankstesnes
        recommendationRepository.deleteByUserId(user.getId());
        recommendationRepository.saveAll(picks);
        return picks.stream().map(r -> MovieService.toDTO(r.getMovie())).toList();
    }

    /** Filmo žanrų, kuriuos naudotojas jau vertino, vidurkis nuo 0 iki 1 (0, jei tokių žanrų nėra). */
    private static double genreMatch(Movie movie, Map<Long, Double> genreAverages) {
        OptionalDouble average = movie.getGenres().stream().map(Genre::getId).map(genreAverages::get)
                .filter(Objects::nonNull).mapToDouble(Double::doubleValue).average();
        return average.orElse(0) / 10;
    }

    private static double averageOf(Movie movie) {
        return movie.getAverageRating() == null ? 0 : movie.getAverageRating();
    }

    private static Recommendation recommendation(User user, Movie movie, double matchScore) {
        Recommendation recommendation = new Recommendation();
        recommendation.setUser(user);
        recommendation.setMovie(movie);
        recommendation.setMatchScore(matchScore);
        return recommendation;
    }
}
