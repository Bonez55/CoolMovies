package xxx.coolmovies.backend.service;

import java.time.LocalDate;
import org.springframework.stereotype.Service;
import xxx.coolmovies.backend.dto.PopularityReportDTO;
import xxx.coolmovies.backend.entity.*;
import xxx.coolmovies.backend.repository.*;

import java.util.ArrayList;
import java.util.List;

@Service
public class ModeratorService {

    private final CommentRepository commentRepository;
    private final MovieRepository movieRepository;
    private final ActorRepository actorRepository;
    private final RatingRepository ratingRepository;
    private final MovieActorRepository movieActorRepository;

    public ModeratorService(CommentRepository commentRepository, MovieRepository movieRepository,
                            ActorRepository actorRepository, RatingRepository ratingRepository,
                            MovieActorRepository movieActorRepository) {
        this.commentRepository = commentRepository;
        this.movieRepository = movieRepository;
        this.actorRepository = actorRepository;
        this.ratingRepository = ratingRepository;
        this.movieActorRepository = movieActorRepository;
    }

    // PA: Tvirtinti komentarą
    public void approveComment(Long commentId) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Komentaras nerastas"));
        comment.setStatus(CommentStatus.PATVIRTINTAS);
        comment.setModeratedAt(LocalDate.now());
        commentRepository.save(comment);
    }

    // PA: Slėpti netinkamą komentarą
    public void hideComment(Long commentId) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Komentaras nerastas"));
        comment.setStatus(CommentStatus.PASLEPTAS);
        comment.setModeratedAt(LocalDate.now());
        commentRepository.save(comment);
    }

    // PA: Tvarkyti filmų aprašymus (Redaguoti tik aprašymą)
    public Movie updateMovieDescription(Long movieId, String newDescription) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Filmas nerastas"));
        movie.setDescription(newDescription);
        return movieRepository.save(movie);
    }

    // PA: Tvarkyti aktorių sąrašą (Pridėti aktorių prie filmo)
    public Movie addActorToMovie(Long movieId, Long actorId, String characterName) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Filmas nerastas"));
        Actor actor = actorRepository.findById(actorId)
                .orElseThrow(() -> new RuntimeException("Aktorius nerastas"));

        if (!movieActorRepository.existsByMovieIdAndActorId(movieId, actorId)) {
            MovieActor movieActor = new MovieActor();
            movieActor.setMovie(movie);
            movieActor.setActor(actor);
            movieActor.setCharacterName(characterName);
            movie.getActors().add(movieActorRepository.save(movieActor));
        }
        return movie;
    }

    // PA: Generuoti populiarumo ataskaitas
    public List<PopularityReportDTO> generatePopularityReport() {
        List<Movie> movies = movieRepository.findAll();
        List<PopularityReportDTO> report = new ArrayList<>();

        for (Movie movie : movies) {
            List<Rating> ratings = ratingRepository.findByMovieId(movie.getId());

            // Skaičiuojame vidurkį
            double average = ratings.stream().mapToInt(Rating::getScore).average().orElse(0.0);

            // Skaičiuojame patvirtintus komentarus
            long commentCount = commentRepository.findByMovieId(movie.getId()).stream()
                    .filter(c -> c.getStatus() == CommentStatus.PATVIRTINTAS)
                    .count();

            report.add(new PopularityReportDTO(movie.getTitle(), average, commentCount));
        }
        return report;
    }
}