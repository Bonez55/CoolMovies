package xxx.coolmovies.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor // Reikalingas, jei naudosite JSON deserializaciją
@AllArgsConstructor
public class AuthResponse {
    private String message;
    private String email;
    private String token; // Naujas laukas

    // Papildomas konstruktorius registracijai (be tokeno)
    public AuthResponse(String message, String email) {
        this.message = message;
        this.email = email;
        this.token = null;
    }
}