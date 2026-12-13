package xxx.coolmovies.backend.service;

import java.time.LocalDate;
import org.springframework.stereotype.Service;
import xxx.coolmovies.backend.dto.CommentRequestDTO;
import xxx.coolmovies.backend.dto.RatingRequestDTO;
import xxx.coolmovies.backend.entity.Comment;
import xxx.coolmovies.backend.entity.Movie;
import xxx.coolmovies.backend.entity.Rating;
import xxx.coolmovies.backend.entity.User;
import xxx.coolmovies.backend.repository.*;

import java.util.List;

@Service
public class ReviewService {

    private final CommentRepository commentRepository;
    private final RatingRepository ratingRepository;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;

    public ReviewService(CommentRepository commentRepository, RatingRepository ratingRepository,
                         UserRepository userRepository, MovieRepository movieRepository) {
        this.commentRepository = commentRepository;
        this.ratingRepository = ratingRepository;
        this.userRepository = userRepository;
        this.movieRepository = movieRepository;
    }

    // --- KOMENTARAI ---

    // PA: Rašyti komentarą
    public Comment addComment(Long userId, Long movieId, CommentRequestDTO dto) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("Vartotojas nerastas"));
        Movie movie = movieRepository.findById(movieId).orElseThrow(() -> new RuntimeException("Filmas nerastas"));

        Comment comment = new Comment();
        comment.setText(dto.getText());
        comment.setUser(user);
        comment.setMovie(movie);
        return commentRepository.save(comment);
    }

    // PA: Redaguoti savo komentarą
    public Comment editComment(Long userId, Long commentId, CommentRequestDTO dto) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Komentaras nerastas"));

        // Patikriname, ar bandoma redaguoti SAVO komentarą
        if (!comment.getUser().getId().equals(userId)) {
            throw new RuntimeException("Negalite redaguoti svetimo komentaro");
        }

        comment.setText(dto.getText());
        comment.setEditedAt(LocalDate.now());
        return commentRepository.save(comment);
    }

    // PA: Ištrinti savo komentarą
    public void deleteComment(Long userId, Long commentId) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Komentaras nerastas"));

        if (!comment.getUser().getId().equals(userId)) {
            throw new RuntimeException("Negalite ištrinti svetimo komentaro");
        }

        commentRepository.delete(comment);
    }

    // Gauti visus filmo komentarus
    public List<Comment> getMovieComments(Long movieId) {
        return commentRepository.findByMovieId(movieId);
    }

    // --- VERTINIMAI ---

    // PA: Vertinti filmą
    public Rating rateMovie(Long userId, Long movieId, RatingRequestDTO dto) {
        if (dto.getScore() < 1 || dto.getScore() > 10) {
            throw new RuntimeException("Vertinimas turi būti nuo 1 iki 10");
        }

        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("Vartotojas nerastas"));
        Movie movie = movieRepository.findById(movieId).orElseThrow(() -> new RuntimeException("Filmas nerastas"));

        // Jei vartotojas jau vertino šį filmą, atnaujiname jo vertinimą, o ne kuriame naują
        Rating rating = ratingRepository.findByUserIdAndMovieId(userId, movieId).orElse(new Rating());

        if (rating.getId() != null) {
            rating.setEditedAt(LocalDate.now());
        }
        rating.setScore(dto.getScore());
        rating.setUser(user);
        rating.setMovie(movie);

        return ratingRepository.save(rating);
    }
}