package xxx.coolmovies.backend.service;

import xxx.coolmovies.backend.entity.FavoriteMovie;
import xxx.coolmovies.backend.repository.FavoriteMovieRepository;
import org.springframework.stereotype.Service;
import xxx.coolmovies.backend.dto.UserProfileDTO;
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

    // PA: Peržiūrėti profilį
    public UserProfileDTO getUserProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Vartotojas nerastas"));

        UserProfileDTO dto = new UserProfileDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setUsername(user.getUsername());
        dto.setPhone(user.getPhone());
        dto.setProfilePictureUrl(user.getProfilePictureUrl());
        return dto;
    }

    // PA: Redaguoti profilį
    public UserProfileDTO updateUserProfile(Long userId, UserProfileDTO dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Vartotojas nerastas"));

        user.setUsername(dto.getUsername());
        user.setPhone(dto.getPhone());
        user.setProfilePictureUrl(dto.getProfilePictureUrl());

        userRepository.save(user);
        return getUserProfile(userId); // Grąžiname atnaujintus duomenis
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
