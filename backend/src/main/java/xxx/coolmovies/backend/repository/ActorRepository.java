package xxx.coolmovies.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import xxx.coolmovies.backend.entity.Actor;

@Repository
public interface ActorRepository extends JpaRepository<Actor, Long> {
}