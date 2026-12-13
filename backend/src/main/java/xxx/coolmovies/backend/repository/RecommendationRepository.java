package xxx.coolmovies.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import xxx.coolmovies.backend.entity.Recommendation;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface RecommendationRepository extends JpaRepository<Recommendation, Long> {
    @Modifying
    @Transactional
    void deleteByMovieId(Long movieId);

    @Modifying
    @Transactional
    void deleteByUserId(Long userId);
}
