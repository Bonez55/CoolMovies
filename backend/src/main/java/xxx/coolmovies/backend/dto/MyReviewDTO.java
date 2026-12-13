package xxx.coolmovies.backend.dto;

import lombok.Data;

/** Viena „Mano vertinimai" eilutė: naudotojo įvertinimas ir naujausias komentaras vienam filmui. */
@Data
public class MyReviewDTO {
    private Long movieId;
    private String title;
    private Integer rating;
    private Long commentId;
    private String comment;
}
