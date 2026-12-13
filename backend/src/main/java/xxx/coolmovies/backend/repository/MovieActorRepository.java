package xxx.coolmovies.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import xxx.coolmovies.backend.entity.MovieActor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface MovieActorRepository extends JpaRepository<MovieActor, Long> {
    boolean existsByMovieIdAndActorId(Long movieId, Long actorId);

    @Modifying
    @Transactional
    void deleteByMovieId(Long movieId);
}
