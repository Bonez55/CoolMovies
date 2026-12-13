package xxx.coolmovies.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import xxx.coolmovies.backend.dto.GenreRequestDTO;
import xxx.coolmovies.backend.dto.MovieDTO;
import xxx.coolmovies.backend.dto.MovieRequestDTO;
import xxx.coolmovies.backend.entity.*;
import xxx.coolmovies.backend.repository.*;

import java.util.HashSet;
import java.util.List;

@Service
public class AdminService {

    private final MovieRepository movieRepository;
    private final GenreRepository genreRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final EmailService emailService;

    // --- BŪTINI FILMO TRYNIMUI ---
    private final CommentRepository commentRepository;
    private final RatingRepository ratingRepository;
    private final FavoriteMovieRepository favoriteMovieRepository;
    private final MovieActorRepository movieActorRepository;
    private final RecommendationRepository recommendationRepository;
    private final FriendRecommendationRepository friendRecommendationRepository;

    public AdminService(MovieRepository movieRepository,
                        GenreRepository genreRepository,
                        UserRepository userRepository,
                        RoleRepository roleRepository,
                        EmailService emailService,
                        CommentRepository commentRepository,
                        RatingRepository ratingRepository,
                        FavoriteMovieRepository favoriteMovieRepository,
                        MovieActorRepository movieActorRepository,
                        RecommendationRepository recommendationRepository,
                        FriendRecommendationRepository friendRecommendationRepository) {
        this.movieRepository = movieRepository;
        this.genreRepository = genreRepository;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.emailService = emailService;
        this.commentRepository = commentRepository;
        this.ratingRepository = ratingRepository;
        this.favoriteMovieRepository = favoriteMovieRepository;
        this.movieActorRepository = movieActorRepository;
        this.recommendationRepository = recommendationRepository;
        this.friendRecommendationRepository = friendRecommendationRepository;
    }

    // --- FILMŲ VALDYMAS ---
    @Transactional
    public MovieDTO addMovie(MovieRequestDTO dto) {
        Movie movie = new Movie();
        movie.setTitle(requiredTitle(dto.getTitle()));
        movie.setDescription(dto.getDescription());
        movie.setReleaseYear(requiredYear(dto.getReleaseYear()));
        movie.setPosterUrl(dto.getPosterUrl());

        if (dto.getGenreIds() != null) {
            List<Genre> genres = genreRepository.findAllById(dto.getGenreIds());
            if (genres.size() != dto.getGenreIds().size()) {
                throw new IllegalArgumentException("Vienas ar keli pasirinkti žanrai nerasti");
            }
            movie.setGenres(new HashSet<>(genres));
        }
        return MovieService.toDTO(movieRepository.save(movie));
    }

    @Transactional
    public MovieDTO updateMovie(Long movieId, MovieRequestDTO dto) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Filmas nerastas"));

        movie.setTitle(requiredTitle(dto.getTitle()));
        movie.setDescription(dto.getDescription());
        movie.setReleaseYear(requiredYear(dto.getReleaseYear()));
        movie.setPosterUrl(dto.getPosterUrl());

        if (dto.getGenreIds() != null) {
            List<Genre> genres = genreRepository.findAllById(dto.getGenreIds());
            if (genres.size() != dto.getGenreIds().size()) {
                throw new IllegalArgumentException("Vienas ar keli pasirinkti žanrai nerasti");
            }
            movie.setGenres(new HashSet<>(genres));
        }
        return MovieService.toDTO(movieRepository.save(movie));
    }

    // PA: Ištrinti filmą (Atitinka diagramos 5, 6, 7 žingsnius)
    @Transactional
    public void deleteMovie(Long movieId) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Filmas nerastas"));

        // 5. Pašalinti susijusius komentarus ir vertinimus
        commentRepository.deleteByMovieId(movieId);
        ratingRepository.deleteByMovieId(movieId);

        // 6. Pašalinti filmą iš mėgstamų sąrašų ir kitų susijusių lentelių
        favoriteMovieRepository.deleteByMovieId(movieId);
        movieActorRepository.deleteByMovieId(movieId);
        recommendationRepository.deleteByMovieId(movieId);
        friendRecommendationRepository.deleteByMovieId(movieId);

        // 7. Pašalinti filmo įrašą iš duomenų bazės
        movieRepository.delete(movie);
    }

    private static String requiredTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Įveskite filmo pavadinimą");
        }
        return title.trim();
    }

    private static Integer requiredYear(Integer year) {
        if (year == null || year < 1888 || year > java.time.Year.now().getValue() + 5) {
            throw new IllegalArgumentException("Įveskite tinkamus filmo išleidimo metus");
        }
        return year;
    }

    // --- ŽANRŲ VALDYMAS ---
    public List<Genre> getAllGenres() {
        return genreRepository.findAll();
    }

    public Genre addGenre(GenreRequestDTO dto) {
        if (genreRepository.existsByName(dto.getName())) {
            throw new RuntimeException("Toks žanras jau egzistuoja");
        }
        Genre genre = new Genre();
        genre.setName(dto.getName());
        return genreRepository.save(genre);
    }

    public Genre updateGenre(Long genreId, GenreRequestDTO dto) {
        Genre genre = genreRepository.findById(genreId)
                .orElseThrow(() -> new RuntimeException("Žanras nerastas"));
        genre.setName(dto.getName());
        return genreRepository.save(genre);
    }

    public void deleteGenre(Long genreId) {
        Genre genre = genreRepository.findById(genreId)
                .orElseThrow(() -> new RuntimeException("Žanras nerastas"));

        List<Movie> moviesWithGenre = movieRepository.findByGenresId(genreId);
        if (!moviesWithGenre.isEmpty()) {
            String movieTitles = moviesWithGenre.stream()
                    .map(Movie::getTitle)
                    .collect(java.util.stream.Collectors.joining(", "));
            throw new RuntimeException("Negalima ištrinti žanro. Jis naudojamas šiuose filmuose: " + movieTitles);
        }

        genreRepository.delete(genre);
    }

    // --- NAUDOTOJŲ VAIDMENŲ VALDYMAS ---
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public String changeUserRole(Long userId, String newRole, String comment) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Vartotojas nerastas"));

        Role role = roleRepository.findByName(newRole)
                .orElseThrow(() -> new RuntimeException("Vaidmuo nerastas"));

        if (Role.ADMIN.equals(user.getRole().getName()) && !Role.ADMIN.equals(newRole)) {
            long adminCount = userRepository.countByRoleName(Role.ADMIN);
            if (adminCount <= 1) {
                throw new RuntimeException("Negalima pakeisti vaidmens. Tai paskutinis administratorius sistemoje.");
            }
        }

        user.setRole(role);
        userRepository.save(user);

        emailService.sendRoleChangeConfirmation(user.getEmail(), newRole, comment);

        return "Vaidmuo sėkmingai pakeistas į " + newRole;
    }
}