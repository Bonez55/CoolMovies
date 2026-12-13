package xxx.coolmovies.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import xxx.coolmovies.backend.entity.FriendRecommendation;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface FriendRecommendationRepository extends JpaRepository<FriendRecommendation, Long> {
    @Modifying
    @Transactional
    void deleteByMovieId(Long movieId);
}
