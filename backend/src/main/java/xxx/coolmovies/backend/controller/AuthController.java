package xxx.coolmovies.backend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import xxx.coolmovies.backend.dto.AuthResponse;
import xxx.coolmovies.backend.dto.LoginRequest;
import xxx.coolmovies.backend.dto.RegisterRequest;
import xxx.coolmovies.backend.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*") // Leidžiame frontendui iš bet kurios vietos kreiptis į šį API
public class AuthController {

    private final AuthService authService;

    // Priklausomybių injekcija
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // PA „Registruotis" (POST /api/auth/register)
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        try {
            AuthResponse response = authService.register(request);
            return ResponseEntity.ok(response); // 200 OK
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage()); // 400 Bad Request
        }
    }

    // PA „Prisijungti" (POST /api/auth/login)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            AuthResponse response = authService.login(request);
            return ResponseEntity.ok(response); // 200 OK
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage()); // 401 Unauthorized
        }
    }
}