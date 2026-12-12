package xxx.coolmovies.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import xxx.coolmovies.backend.entity.Role;
import xxx.coolmovies.backend.entity.User;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);

    // Reikalinga tikrinimui, ar tai ne paskutinis administratorius (6 pav.)
    long countByRole(Role role);
}