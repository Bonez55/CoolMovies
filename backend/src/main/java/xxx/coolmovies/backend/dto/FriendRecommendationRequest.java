package xxx.coolmovies.backend.dto;

import lombok.Data;

@Data
public class FriendRecommendationRequest {
    private Long movieId;
    private String friendEmail;
    private String message;
}
