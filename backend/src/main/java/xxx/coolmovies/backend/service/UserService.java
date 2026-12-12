package xxx.coolmovies.backend.service;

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

    public UserService(UserRepository userRepository, MovieRepository movieRepository) {
        this.userRepository = userRepository;
        this.movieRepository = movieRepository;
    }

    // PA: Peržiūrėti profilį
    public UserProfileDTO getUserProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Vartotojas nerastas"));

        UserProfileDTO dto = new UserProfileDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setProfilePictureUrl(user.getProfilePictureUrl());
        return dto;
    }

    // PA: Redaguoti profilį
    public UserProfileDTO updateUserProfile(Long userId, UserProfileDTO dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Vartotojas nerastas"));

        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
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
        if (!user.getFavoriteMovies().contains(movie)) {
            user.getFavoriteMovies().add(movie);
            userRepository.save(user);
        }
    }

    // PA: Ištrinti filmą iš mėgstamų
    public void removeFavoriteMovie(Long userId, Long movieId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Vartotojas nerastas"));
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Filmas nerastas"));

        user.getFavoriteMovies().remove(movie);
        userRepository.save(user);
    }

    // PA: Gauti mėgstamų filmų sąrašą
    public List<Movie> getFavoriteMovies(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Vartotojas nerastas"));
        return user.getFavoriteMovies();
    }
}