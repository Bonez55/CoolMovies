package xxx.coolmovies.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import xxx.coolmovies.backend.entity.FavoriteMovie;
import java.util.List;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface FavoriteMovieRepository extends JpaRepository<FavoriteMovie, Long> {
    List<FavoriteMovie> findByUserId(Long userId);
    boolean existsByUserIdAndMovieId(Long userId, Long movieId);

    @Modifying
    @Transactional
    void deleteByUserIdAndMovieId(Long userId, Long movieId);

    @Modifying
    @Transactional
    void deleteByMovieId(Long movieId);
}
