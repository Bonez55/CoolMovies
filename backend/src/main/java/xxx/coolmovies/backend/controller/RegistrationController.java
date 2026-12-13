package xxx.coolmovies.backend.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.MailException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import xxx.coolmovies.backend.boundary.EmailGateway;
import xxx.coolmovies.backend.dto.AuthResponse;
import xxx.coolmovies.backend.dto.RegisterRequest;
import xxx.coolmovies.backend.entity.AccountStatus;
import xxx.coolmovies.backend.entity.Role;
import xxx.coolmovies.backend.entity.User;
import xxx.coolmovies.backend.repository.RoleRepository;
import xxx.coolmovies.backend.repository.UserRepository;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Locale;
import java.util.regex.Pattern;

/** «control» „RegistracijosValdiklis" (use case „Registruotis"). */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class RegistrationController {

    private static final Logger log = LoggerFactory.getLogger(RegistrationController.class);
    private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailGateway emailGateway;

    public RegistrationController(UserRepository userRepository, RoleRepository roleRepository,
                                  PasswordEncoder passwordEncoder, EmailGateway emailGateway) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailGateway = emailGateway;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        String username = request.getUsername() == null ? "" : request.getUsername().trim();
        String email = request.getEmail() == null ? "" : request.getEmail().trim().toLowerCase(Locale.ROOT);
        String password = request.getPassword() == null ? "" : request.getPassword();

        // alt: duomenys neteisingi
        String error = validate(username, email, password);
        if (error != null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        // alt: el. paštas užimtas
        if (userRepository.existsByEmail(email)) {
            return emailTaken();
        }

        // alt: duomenys teisingi - sukuriama paskyra
        User user = User.builder()
                .username(username)
                .email(email)
                .passwordHash(passwordEncoder.encode(password))
                .registeredAt(LocalDate.now())
                .status(AccountStatus.AKTYVI)
                .role(roleRepository.findByName(Role.USER)
                        .orElseThrow(() -> new IllegalStateException("Vaidmuo nerastas: " + Role.USER)))
                .build();
        try {
            userRepository.save(user);
        } catch (DataIntegrityViolationException e) {
            // Another request registered the same address between the check and the save
            return emailTaken();
        }

        // opt: paskyra sukurta - siunčiamas patvirtinimo laiškas
        String message = "Registracija sėkminga. Patvirtinimo laiškas išsiųstas.";
        try {
            emailGateway.sendRegistrationConfirmation(email, username);
        } catch (MailException e) {
            log.warn("Nepavyko išsiųsti patvirtinimo laiško", e);
            message = "Registracija sėkminga, tačiau patvirtinimo laiško išsiųsti nepavyko.";
        }
        return ResponseEntity.ok(new AuthResponse(message, email));
    }

    private String validate(String username, String email, String password) {
        if (username.length() < 3 || username.length() > 50) {
            return "Slapyvardį turi sudaryti nuo 3 iki 50 simbolių";
        }
        if (email.length() > 255 || !EMAIL.matcher(email).matches()) {
            return "Neteisingas el. pašto adresas";
        }
        // BCrypt uses only the first 72 bytes
        if (password.length() < 8 || password.getBytes(StandardCharsets.UTF_8).length > 72) {
            return "Slaptažodį turi sudaryti nuo 8 iki 72 simbolių";
        }
        return null;
    }

    private ResponseEntity<?> emailTaken() {
        return ResponseEntity.status(HttpStatus.CONFLICT).body("Toks el. paštas jau naudojamas");
    }
}
