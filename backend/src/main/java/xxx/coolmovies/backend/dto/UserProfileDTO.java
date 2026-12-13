package xxx.coolmovies.backend.dto;

import lombok.Data;

@Data
public class UserProfileDTO {
    private Long id;
    private String email;
    private String username;
    private String phone;
    private String profilePictureUrl;
}