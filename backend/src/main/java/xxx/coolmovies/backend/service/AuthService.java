package xxx.coolmovies.backend.service;

import xxx.coolmovies.backend.entity.AccountStatus;
import xxx.coolmovies.backend.repository.RoleRepository;
import java.time.LocalDate;
import org.springframework.security.crypto.password.PasswordEncoder;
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
    private final JwtUtil jwtUtil;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, JwtUtil jwtUtil,
                       RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Toks el. paštas jau naudojamas");
        }

        User newUser = User.builder()
                .email(request.getEmail())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .username(request.getUsername())
                .registeredAt(LocalDate.now())
                .status(AccountStatus.AKTYVI)
                .role(roleRepository.findByName(Role.USER)
                        .orElseThrow(() -> new IllegalStateException("Vaidmuo nerastas: " + Role.USER)))
                .build();

        userRepository.save(newUser);

        // Registracijos metu tokeno negeneruojame, todėl naudojame 2 argumentų konstruktorių
        return new AuthResponse("Registracija sėkminga", newUser.getEmail());
    }

    public AuthResponse login(LoginRequest request) {
        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());

        if (userOptional.isEmpty() || !passwordEncoder.matches(request.getPassword(), userOptional.get().getPasswordHash())) {
            throw new RuntimeException("Neteisingi prisijungimo duomenys");
        }

        User user = userOptional.get();

        // Sugeneruojame JWT tokeną
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().getName());

        // Grąžiname atsakymą su tokenu (naudojame 3 argumentų konstruktorių iš Lombok @AllArgsConstructor)
        return new AuthResponse("Prisijungimas sėkmingas", user.getEmail(), token);
    }
}