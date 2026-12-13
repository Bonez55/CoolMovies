package xxx.coolmovies.backend.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import xxx.coolmovies.backend.dto.MovieDTO;
import xxx.coolmovies.backend.entity.Genre;
import xxx.coolmovies.backend.entity.Movie;
import xxx.coolmovies.backend.repository.GenreRepository;
import xxx.coolmovies.backend.repository.MovieRepository;

import java.util.Comparator;
import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final GenreRepository genreRepository;

    public MovieService(MovieRepository movieRepository, GenreRepository genreRepository) {
        this.movieRepository = movieRepository;
        this.genreRepository = genreRepository;
    }

    @Transactional(readOnly = true)
    public List<MovieDTO> getAllMovies() {
        return movieRepository.findAll().stream()
                .filter(m -> !m.isArchived())
                .sorted(Comparator.comparing(Movie::getId))
                .map(MovieService::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public List<MovieDTO> searchMovies(String title) {
        return movieRepository.findByTitleContainingIgnoreCase(title).stream()
                .filter(m -> !m.isArchived())
                .map(MovieService::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public MovieDTO getMovie(Long id) {
        return movieRepository.findById(id)
                .filter(m -> !m.isArchived())
                .map(MovieService::toDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Filmas nerastas"));
    }

    @Transactional(readOnly = true)
    public List<String> getGenreNames() {
        return genreRepository.findAll().stream().map(Genre::getName).sorted().toList();
    }

    /** Kviesti transakcijos viduje: skaito žanrus ir aktorius. */
    public static MovieDTO toDTO(Movie movie) {
        MovieDTO dto = new MovieDTO();
        dto.setId(movie.getId());
        dto.setTitle(movie.getTitle());
        dto.setDescription(movie.getDescription());
        dto.setReleaseYear(movie.getReleaseYear());
        dto.setPosterUrl(movie.getPosterUrl());
        dto.setAverageRating(round(movie.getAverageRating()));
        dto.setGenres(movie.getGenres().stream().map(Genre::getName).sorted().toList());
        dto.setActors(movie.getActors().stream().map(a -> a.getActor().getName()).sorted().toList());
        return dto;
    }

    /** Vidurkis su vienu skaitmeniu po kablelio (pvz. 7.3). */
    public static Double round(Double value) {
        return value == null ? null : Math.round(value * 10) / 10.0;
    }
}
