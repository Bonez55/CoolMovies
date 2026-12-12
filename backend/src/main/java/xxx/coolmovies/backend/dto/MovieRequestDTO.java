package xxx.coolmovies.backend.dto;

import lombok.Data;
import java.time.LocalDate;
import java.util.Set;

@Data
public class MovieRequestDTO {
    private String title;
    private String description;
    private LocalDate releaseDate;
    private String posterUrl;
    private Set<Long> genreIds; // Siunčiame tik žanrų ID, o ne visus objektus
}