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

    public AdminService(MovieRepository movieRepository, GenreRepository genreRepository,
                        UserRepository userRepository, RoleRepository roleRepository) {
        this.movieRepository = movieRepository;
        this.genreRepository = genreRepository;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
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

    // PA: Ištrinti filmą (Atitinka 8 pav.)
    @Transactional
    public void deleteMovie(Long movieId) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Filmas nerastas"));

        movie.setArchived(true);
        movieRepository.save(movie);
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
    public String changeUserRole(Long userId, String newRole) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Vartotojas nerastas"));

        Role role = roleRepository.findByName(newRole)
                .orElseThrow(() -> new RuntimeException("Vaidmuo nerastas"));

        // 3. Tikrinti vaidmens keitimo taisykles
        if (Role.ADMIN.equals(user.getRole().getName()) && !Role.ADMIN.equals(newRole)) {
            long adminCount = userRepository.countByRoleName(Role.ADMIN);
            if (adminCount <= 1) {
                // 4. Klaidos pranešimas
                throw new RuntimeException("Negalima pakeisti vaidmens. Tai paskutinis administratorius sistemoje.");
            }
        }

        // 5. Atnaujinti vartotojo duomenis
        user.setRole(role);
        userRepository.save(user);

        // 8. Siųsti el. laišką (Simuliuojame konsolėje)
        System.out.println("=== EL. PAŠTO SIMULIACIJA ===");
        System.out.println("Kam: " + user.getEmail());
        System.out.println("Tema: Jūsų vaidmuo sistemoje buvo pakeistas");
        System.out.println("Žinutė: Jūsų naujas vaidmuo yra " + newRole);
        System.out.println("============================");

        return "Vaidmuo sėkmingai pakeistas į " + newRole;
    }
}