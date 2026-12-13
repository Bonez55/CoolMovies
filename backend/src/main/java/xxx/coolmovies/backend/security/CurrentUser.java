package xxx.coolmovies.backend.security;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import xxx.coolmovies.backend.entity.AccountStatus;
import xxx.coolmovies.backend.entity.User;
import xxx.coolmovies.backend.repository.UserRepository;

/** Randa prisijungusį naudotoją pagal JWT tokeno el. paštą (JwtFilter jį įrašo kaip principal). */
@Component
public class CurrentUser {

    private final UserRepository userRepository;

    public CurrentUser(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User get(Authentication authentication) {
        if (authentication == null || !(authentication.getPrincipal() instanceof String email)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Prisijunkite iš naujo");
        }
        // Tokenas gali likti galioti, nors naudotojas jau ištrintas (pvz. išvalius DB)
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Prisijunkite iš naujo"));
        if (user.getStatus() == AccountStatus.UZBLOKUOTA) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Jūsų paskyra užblokuota");
        }
        return user;
    }
}
