package xxx.coolmovies.backend.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class MovieDTO {
    private Long id;
    private String title;
    private String description;
    private LocalDate releaseDate;
}