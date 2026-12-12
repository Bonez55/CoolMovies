package xxx.coolmovies.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import xxx.coolmovies.backend.entity.Comment;
import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByMovieId(Long movieId);

    // Reikalinga filmo trynimui (8 pav.)
    @Modifying
    @Transactional
    void deleteByMovieId(Long movieId);
}