package xxx.coolmovies.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "RekomendacijaDraugui")
public class FriendRecommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_RekomendacijaDraugui")
    private Long id;

    @Column(name = "draugoElPastas", nullable = false)
    private String friendEmail;

    @Column(name = "zinute")
    private String message;

    @Column(name = "issiuntimoData", nullable = false)
    private LocalDate sentAt = LocalDate.now();

    @ManyToOne
    @JoinColumn(name = "fk_Naudotojasid_Naudotojas", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "fk_Filmasid_Filmas", nullable = false)
    private Movie movie;

}
