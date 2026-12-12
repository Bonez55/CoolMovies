package xxx.coolmovies.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PopularityReportDTO {
    private String movieTitle;
    private Double averageRating;
    private Long totalComments;
}