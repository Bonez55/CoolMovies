package xxx.coolmovies.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RatingDTO {
    private Long movieId;
    /** null, jei naudotojas filmo dar nevertino. */
    private Integer score;
    /** Atnaujintas filmo vidurkis. */
    private Double averageRating;
}
