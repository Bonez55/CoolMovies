package xxx.coolmovies.backend.dto;

import lombok.Data;

import java.util.List;

@Data
public class MovieDTO {
    private Long id;
    private String title;
    private String description;
    private Integer releaseYear;
    private String posterUrl;
    private Double averageRating;
    private List<String> genres;
    private List<Long> genreIds;
    private List<String> actors;
}
