package xxx.coolmovies.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Naudotojas")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_Naudotojas")
    private Long id;

    @Column(name = "slapyvardis", nullable = false)
    private String username;

    @Column(name = "elPastas", nullable = false)
    private String email;

    @JsonIgnore
    @Column(name = "slaptazodzioHash", nullable = false)
    private String passwordHash;

    @Column(name = "nuotraukosUrl")
    private String profilePictureUrl;

    @Column(name = "telefonas")
    private String phone;

    @Column(name = "registracijosData", nullable = false)
    private LocalDate registeredAt;

    @Column(name = "slaptazodzioKeitimoData")
    private LocalDate passwordChangedAt;

    @Convert(converter = AccountStatus.Converter.class)
    @Column(name = "fk_busena", nullable = false)
    private AccountStatus status;

    @ManyToOne
    @JoinColumn(name = "fk_Vaidmuoid_Vaidmuo", nullable = false)
    private Role role;

}
