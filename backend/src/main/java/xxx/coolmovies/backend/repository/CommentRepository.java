package xxx.coolmovies.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import xxx.coolmovies.backend.entity.Comment;
import xxx.coolmovies.backend.entity.CommentStatus;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByMovieId(Long movieId);

    // Filmo puslapiui: visi komentarai, išskyrus paslėptus, naujausi viršuje
    List<Comment> findByMovieIdAndStatusNotOrderByIdDesc(Long movieId, CommentStatus status);

    // „Mano vertinimai": naudotojo komentarai, naujausi viršuje
    List<Comment> findByUserIdOrderByIdDesc(Long userId);

    // Reikalinga filmo trynimui (8 pav.)
    @Modifying
    @Transactional
    void deleteByMovieId(Long movieId);
}
