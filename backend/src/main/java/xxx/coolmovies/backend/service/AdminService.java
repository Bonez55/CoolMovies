package xxx.coolmovies.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import xxx.coolmovies.backend.dto.GenreRequestDTO;
import xxx.coolmovies.backend.dto.MovieRequestDTO;
import xxx.coolmovies.backend.entity.*;
import xxx.coolmovies.backend.repository.*;

import java.util.HashSet;
import java.util.List;

@Service
public class AdminService {

    private final MovieRepository movieRepository;
    private final GenreRepository genreRepository;
    private final CommentRepository commentRepository;
    private final RatingRepository ratingRepository;
    private final UserRepository userRepository;

    public AdminService(MovieRepository movieRepository, GenreRepository genreRepository,
                        CommentRepository commentRepository, RatingRepository ratingRepository,
                        UserRepository userRepository) {
        this.movieRepository = movieRepository;
        this.genreRepository = genreRepository;
        this.commentRepository = commentRepository;
        this.ratingRepository = ratingRepository;
        this.userRepository = userRepository;
    }

    // --- FILMŲ VALDYMAS ---

    public Movie addMovie(MovieRequestDTO dto) {
        Movie movie = new Movie();
        movie.setTitle(dto.getTitle());
        movie.setDescription(dto.getDescription());
        movie.setReleaseDate(dto.getReleaseDate());
        movie.setPosterUrl(dto.getPosterUrl());

        if (dto.getGenreIds() != null) {
            List<Genre> genres = genreRepository.findAllById(dto.getGenreIds());
            movie.setGenres(new HashSet<>(genres));
        }
        return movieRepository.save(movie);
    }

    public Movie updateMovie(Long movieId, MovieRequestDTO dto) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Filmas nerastas"));

        movie.setTitle(dto.getTitle());
        movie.setDescription(dto.getDescription());
        movie.setReleaseDate(dto.getReleaseDate());
        movie.setPosterUrl(dto.getPosterUrl());

        if (dto.getGenreIds() != null) {
            List<Genre> genres = genreRepository.findAllById(dto.getGenreIds());
            movie.setGenres(new HashSet<>(genres));
        }
        return movieRepository.save(movie);
    }

    // PA: Ištrinti filmą (Atitinka 8 pav.)
    @Transactional
    public void deleteMovie(Long movieId) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Filmas nerastas"));

        // 5. Pašalinti susijusius komentarus ir vertinimus
        commentRepository.deleteByMovieId(movieId);
        ratingRepository.deleteByMovieId(movieId);

        // 6. Pašalinti filmą iš mėgstamų sąrašų
        List<User> users = userRepository.findAll();
        for (User user : users) {
            if (user.getFavoriteMovies() != null && user.getFavoriteMovies().contains(movie)) {
                user.getFavoriteMovies().remove(movie);
                userRepository.save(user);
            }
        }

        // 7. Pašalinti filmo įrašą iš duomenų bazės
        movieRepository.delete(movie);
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

    // PA: Redaguoti žanrą (Atitinka 9 pav.)
    public Genre updateGenre(Long genreId, GenreRequestDTO dto) {
        Genre genre = genreRepository.findById(genreId)
                .orElseThrow(() -> new RuntimeException("Žanras nerastas"));
        genre.setName(dto.getName());
        return genreRepository.save(genre);
    }

    // PA: Šalinti žanrą (Atitinka 9 pav.)
    public void deleteGenre(Long genreId) {
        Genre genre = genreRepository.findById(genreId)
                .orElseThrow(() -> new RuntimeException("Žanras nerastas"));

        // 14. Tikrinti, ar žanras naudojamas filmuose
        List<Movie> moviesWithGenre = movieRepository.findByGenresId(genreId);
        if (!moviesWithGenre.isEmpty()) {
            // 15. Pranešimas: negalima ištrinti
            throw new RuntimeException("Negalima ištrinti žanro, nes jis priskirtas filmams.");
        }

        // 18. Pašalinti žanro įrašą
        genreRepository.delete(genre);
    }

    // --- NAUDOTOJŲ VAIDMENŲ VALDYMAS ---

    // PA: Vaidmens keitimo patikra ir el. pranešimas (Atitinka 6 pav.)
    public String changeUserRole(Long userId, Role newRole) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Vartotojas nerastas"));

        // 3. Tikrinti vaidmens keitimo taisykles
        if (user.getRole() == Role.ADMIN && newRole != Role.ADMIN) {
            long adminCount = userRepository.countByRole(Role.ADMIN);
            if (adminCount <= 1) {
                // 4. Klaidos pranešimas
                throw new RuntimeException("Negalima pakeisti vaidmens. Tai paskutinis administratorius sistemoje.");
            }
        }

        // 5. Atnaujinti vartotojo duomenis
        user.setRole(newRole);
        userRepository.save(user);

        // 8. Siųsti el. laišką (Simuliuojame konsolėje)
        System.out.println("=== EL. PAŠTO SIMULIACIJA ===");
        System.out.println("Kam: " + user.getEmail());
        System.out.println("Tema: Jūsų vaidmuo sistemoje buvo pakeistas");
        System.out.println("Žinutė: Jūsų naujas vaidmuo yra " + newRole.name());
        System.out.println("============================");

        return "Vaidmuo sėkmingai pakeistas į " + newRole.name();
    }
}