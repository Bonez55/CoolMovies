package xxx.coolmovies.backend.dto;

import lombok.Data;

@Data
public class MovieDTO {
    private Long id;
    private String title;
    private String description;
    private Integer releaseYear;
}