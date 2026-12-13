package xxx.coolmovies.backend.dto;

import lombok.Data;
import java.util.Set;

@Data
public class MovieRequestDTO {
    private String title;
    private String description;
    private Integer releaseYear;
    private String posterUrl;
    private Set<Long> genreIds; // Siunčiame tik žanrų ID, o ne visus objektus
}