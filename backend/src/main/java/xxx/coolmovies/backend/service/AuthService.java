package xxx.coolmovies.backend.service;

import org.springframework.stereotype.Service;
import xxx.coolmovies.backend.dto.AuthResponse;
import xxx.coolmovies.backend.dto.LoginRequest;
import xxx.coolmovies.backend.dto.RegisterRequest;
import xxx.coolmovies.backend.entity.Role;
import xxx.coolmovies.backend.entity.User;
import xxx.coolmovies.backend.repository.UserRepository;
import xxx.coolmovies.backend.security.JwtUtil; // Nepamirškite importo

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil; // <-- Perkelta į klasės viršų

    // Atnaujintas konstruktorius, priimantis abi priklausomybes
    public AuthService(UserRepository userRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Toks el. paštas jau naudojamas");
        }

        User newUser = User.builder()
                .email(request.getEmail())
                .password(request.getPassword()) // Vėliau pakeisime į BCrypt!
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .role(Role.USER)
                .build();

        userRepository.save(newUser);

        // Registracijos metu tokeno negeneruojame, todėl naudojame 2 argumentų konstruktorių
        return new AuthResponse("Registracija sėkminga", newUser.getEmail());
    }

    public AuthResponse login(LoginRequest request) {
        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());

        if (userOptional.isEmpty() || !userOptional.get().getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Neteisingi prisijungimo duomenys");
        }

        User user = userOptional.get();

        // Sugeneruojame JWT tokeną
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());

        // Grąžiname atsakymą su tokenu (naudojame 3 argumentų konstruktorių iš Lombok @AllArgsConstructor)
        return new AuthResponse("Prisijungimas sėkmingas", user.getEmail(), token);
    }
}