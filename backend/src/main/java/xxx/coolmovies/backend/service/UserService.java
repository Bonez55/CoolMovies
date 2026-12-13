package xxx.coolmovies.backend.service;

import xxx.coolmovies.backend.entity.FavoriteMovie;
import xxx.coolmovies.backend.repository.FavoriteMovieRepository;
import org.springframework.stereotype.Service;
import xxx.coolmovies.backend.entity.Movie;
import xxx.coolmovies.backend.entity.User;
import xxx.coolmovies.backend.repository.MovieRepository;
import xxx.coolmovies.backend.repository.UserRepository;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final MovieRepository movieRepository;
    private final FavoriteMovieRepository favoriteMovieRepository;

    public UserService(UserRepository userRepository, MovieRepository movieRepository,
                       FavoriteMovieRepository favoriteMovieRepository) {
        this.userRepository = userRepository;
        this.movieRepository = movieRepository;
        this.favoriteMovieRepository = favoriteMovieRepository;
    }

    // PA: Pridėti filmą į mėgstamus
    public void addFavoriteMovie(Long userId, Long movieId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Vartotojas nerastas"));
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Filmas nerastas"));

        // Tikriname, ar filmas jau nepridėtas (kad nebūtų dublikatų)
        if (!favoriteMovieRepository.existsByUserIdAndMovieId(userId, movieId)) {
            FavoriteMovie favorite = new FavoriteMovie();
            favorite.setUser(user);
            favorite.setMovie(movie);
            favoriteMovieRepository.save(favorite);
        }
    }

    // PA: Ištrinti filmą iš mėgstamų
    public void removeFavoriteMovie(Long userId, Long movieId) {
        favoriteMovieRepository.deleteByUserIdAndMovieId(userId, movieId);
    }

    // PA: Gauti mėgstamų filmų sąrašą
    public List<Movie> getFavoriteMovies(Long userId) {
        return favoriteMovieRepository.findByUserId(userId).stream()
                .map(FavoriteMovie::getMovie)
                .toList();
    }
}
