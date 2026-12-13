package xxx.coolmovies.backend.dto;

import lombok.Data;

import java.time.LocalDate;

/** Komentaras, rodomas filmo puslapyje (be naudotojo el. pašto ir kitų vidinių duomenų). */
@Data
public class CommentDTO {
    private Long id;
    private Long movieId;
    private String username;
    private String text;
    /** Komentaro autoriaus įvertinimas šiam filmui (jei yra). */
    private Integer rating;
    private String status;
    private LocalDate createdAt;
    private LocalDate editedAt;
}
