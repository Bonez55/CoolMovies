package xxx.coolmovies.backend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import xxx.coolmovies.backend.dto.AuthResponse;
import xxx.coolmovies.backend.dto.LoginRequest;
import xxx.coolmovies.backend.entity.User;
import xxx.coolmovies.backend.repository.UserRepository;
import xxx.coolmovies.backend.security.JwtUtil;

import java.util.Locale;
import java.util.Optional;

/** «control» „PrisijungimoValdiklis" (use case „Prisijungti"). */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class LoginController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public LoginController(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        String email = request.getEmail() == null ? "" : request.getEmail().trim().toLowerCase(Locale.ROOT);
        String password = request.getPassword() == null ? "" : request.getPassword();

        Optional<User> user = userRepository.findByEmail(email);

        // alt: duomenys neteisingi
        if (user.isEmpty() || !passwordEncoder.matches(password, user.get().getPasswordHash())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Neteisingas el. paštas arba slaptažodis");
        }

        // alt: duomenys teisingi - naudotojas prijungiamas
        String token = jwtUtil.generateToken(email, user.get().getRole().getName());
        return ResponseEntity.ok(new AuthResponse("Prisijungimas sėkmingas", email, token));
    }
}
