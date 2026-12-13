package xxx.coolmovies.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "MegstamasFilmas",
        uniqueConstraints = @UniqueConstraint(columnNames = {"fk_Filmasid_Filmas", "fk_Naudotojasid_Naudotojas"}))
public class FavoriteMovie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_MegstamasFilmas")
    private Long id;

    @Column(name = "pridejimoData", nullable = false)
    private LocalDate addedAt = LocalDate.now();

    @ManyToOne
    @JoinColumn(name = "fk_Naudotojasid_Naudotojas", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "fk_Filmasid_Filmas", nullable = false)
    private Movie movie;

}
