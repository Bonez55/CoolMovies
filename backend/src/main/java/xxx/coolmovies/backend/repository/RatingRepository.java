package xxx.coolmovies.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import xxx.coolmovies.backend.entity.Rating;
import java.util.List;
import java.util.Optional;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {
    Optional<Rating> findByUserIdAndMovieId(Long userId, Long movieId);
    List<Rating> findByMovieId(Long movieId);
    List<Rating> findByUserId(Long userId);

    // Reikalinga filmo trynimui (8 pav.)
    @Modifying
    @Transactional
    void deleteByMovieId(Long movieId);
}
