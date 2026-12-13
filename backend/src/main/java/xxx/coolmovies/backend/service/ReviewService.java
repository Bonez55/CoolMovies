package xxx.coolmovies.backend.service;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import xxx.coolmovies.backend.dto.CommentDTO;
import xxx.coolmovies.backend.dto.CommentRequestDTO;
import xxx.coolmovies.backend.dto.MyReviewDTO;
import xxx.coolmovies.backend.dto.RatingDTO;
import xxx.coolmovies.backend.dto.RatingRequestDTO;
import xxx.coolmovies.backend.entity.Comment;
import xxx.coolmovies.backend.entity.CommentStatus;
import xxx.coolmovies.backend.entity.Movie;
import xxx.coolmovies.backend.entity.Rating;
import xxx.coolmovies.backend.entity.User;
import xxx.coolmovies.backend.repository.*;

@Service
public class ReviewService {

    /** Komentaro stulpelis DB yra varchar(255). */
    public static final int MAX_COMMENT_LENGTH = 255;

    private final CommentRepository commentRepository;
    private final RatingRepository ratingRepository;
    private final MovieRepository movieRepository;

    public ReviewService(CommentRepository commentRepository, RatingRepository ratingRepository,
                         MovieRepository movieRepository) {
        this.commentRepository = commentRepository;
        this.ratingRepository = ratingRepository;
        this.movieRepository = movieRepository;
    }

    // --- KOMENTARAI ---

    // PA: Rašyti komentarą
    @Transactional
    public CommentDTO addComment(User user, Long movieId, CommentRequestDTO dto) {
        Movie movie = findMovie(movieId);

        Comment comment = new Comment();
        comment.setText(validText(dto));
        comment.setUser(user);
        comment.setMovie(movie);
        return toDTO(commentRepository.save(comment));
    }

    // PA: Redaguoti savo komentarą
    @Transactional
    public CommentDTO editComment(User user, Long commentId, CommentRequestDTO dto) {
        Comment comment = findOwnComment(user, commentId, "Negalite redaguoti svetimo komentaro");
        String text = validText(dto);

        if (!text.equals(comment.getText())) {
            comment.setText(text);
            comment.setEditedAt(LocalDate.now());
            // Pakeistą paslėptą komentarą moderatorius turi peržiūrėti iš naujo
            if (comment.getStatus() == CommentStatus.PASLEPTAS) {
                comment.setStatus(CommentStatus.LAUKIA);
            }
        }
        return toDTO(commentRepository.save(comment));
    }

    // PA: Ištrinti savo komentarą
    @Transactional
    public void deleteComment(User user, Long commentId) {
        Comment comment = findOwnComment(user, commentId, "Negalite ištrinti svetimo komentaro");
        commentRepository.delete(comment);
    }

    // Filmo komentarai: rodomi visi, išskyrus moderatoriaus paslėptus
    @Transactional(readOnly = true)
    public List<CommentDTO> getMovieComments(Long movieId) {
        findMovie(movieId);
        return commentRepository.findByMovieIdAndStatusNotOrderByIdDesc(movieId, CommentStatus.PASLEPTAS)
                .stream().map(this::toDTO).toList();
    }

    // --- VERTINIMAI ---

    // PA: Vertinti filmą
    @Transactional
    public RatingDTO rateMovie(User user, Long movieId, RatingRequestDTO dto) {
        if (dto == null || dto.getScore() == null || dto.getScore() < 1 || dto.getScore() > 10) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Vertinimas turi būti nuo 1 iki 10");
        }
        Movie movie = findMovie(movieId);

        // Jei vartotojas jau vertino šį filmą, atnaujiname jo vertinimą, o ne kuriame naują
        Rating rating = ratingRepository.findByUserIdAndMovieId(user.getId(), movieId).orElseGet(Rating::new);
        if (rating.getId() != null) {
            rating.setEditedAt(LocalDate.now());
        }
        rating.setScore(dto.getScore());
        rating.setUser(user);
        rating.setMovie(movie);
        ratingRepository.saveAndFlush(rating);

        return new RatingDTO(movieId, rating.getScore(), updateAverage(movie));
    }

    // Pašalinti savo įvertinimą
    @Transactional
    public RatingDTO removeRating(User user, Long movieId) {
        Movie movie = findMovie(movieId);
        ratingRepository.findByUserIdAndMovieId(user.getId(), movieId).ifPresent(rating -> {
            ratingRepository.delete(rating);
            ratingRepository.flush();
        });
        return new RatingDTO(movieId, null, updateAverage(movie));
    }

    @Transactional(readOnly = true)
    public RatingDTO getMyRating(User user, Long movieId) {
        Movie movie = findMovie(movieId);
        Integer score = ratingRepository.findByUserIdAndMovieId(user.getId(), movieId)
                .map(Rating::getScore).orElse(null);
        return new RatingDTO(movieId, score, MovieService.round(movie.getAverageRating()));
    }

    // „Mano vertinimai": po vieną eilutę kiekvienam filmui, kurį naudotojas vertino ar komentavo
    @Transactional(readOnly = true)
    public List<MyReviewDTO> getMyReviews(User user) {
        Map<Long, MyReviewDTO> rows = new LinkedHashMap<>();

        for (Comment comment : commentRepository.findByUserIdOrderByIdDesc(user.getId())) {
            // Pirmas pasitaikęs yra naujausias to filmo komentaras
            rows.computeIfAbsent(comment.getMovie().getId(), id -> {
                MyReviewDTO row = row(comment.getMovie());
                row.setCommentId(comment.getId());
                row.setComment(comment.getText());
                return row;
            });
        }
        for (Rating rating : ratingRepository.findByUserId(user.getId())) {
            rows.computeIfAbsent(rating.getMovie().getId(), id -> row(rating.getMovie()))
                    .setRating(rating.getScore());
        }
        return List.copyOf(rows.values());
    }

    // --- PAGALBINIAI ---

    private Double updateAverage(Movie movie) {
        Double average = ratingRepository.findByMovieId(movie.getId()).stream()
                .mapToInt(Rating::getScore).average()
                .stream().boxed().findFirst().orElse(null);
        movie.setAverageRating(average);
        movieRepository.save(movie);
        return MovieService.round(average);
    }

    private Movie findMovie(Long movieId) {
        return movieRepository.findById(movieId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Filmas nerastas"));
    }

    private Comment findOwnComment(User user, Long commentId, String notOwnMessage) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Komentaras nerastas"));
        if (!comment.getUser().getId().equals(user.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, notOwnMessage);
        }
        return comment;
    }

    private static String validText(CommentRequestDTO dto) {
        String text = Optional.ofNullable(dto).map(CommentRequestDTO::getText).map(String::trim).orElse("");
        if (text.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Komentaras negali būti tuščias");
        }
        if (text.length() > MAX_COMMENT_LENGTH) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Komentaras negali būti ilgesnis nei " + MAX_COMMENT_LENGTH + " simbolių");
        }
        return text;
    }

    private static MyReviewDTO row(Movie movie) {
        MyReviewDTO row = new MyReviewDTO();
        row.setMovieId(movie.getId());
        row.setTitle(movie.getTitle());
        return row;
    }

    private CommentDTO toDTO(Comment comment) {
        CommentDTO dto = new CommentDTO();
        dto.setId(comment.getId());
        dto.setMovieId(comment.getMovie().getId());
        dto.setUsername(comment.getUser().getUsername());
        dto.setText(comment.getText());
        dto.setStatus(comment.getStatus().name());
        dto.setCreatedAt(comment.getCreatedAt());
        dto.setEditedAt(comment.getEditedAt());
        dto.setRating(ratingRepository.findByUserIdAndMovieId(comment.getUser().getId(), comment.getMovie().getId())
                .map(Rating::getScore).orElse(null));
        return dto;
    }
}
