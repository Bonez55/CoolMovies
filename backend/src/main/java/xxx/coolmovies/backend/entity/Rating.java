package xxx.coolmovies.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "Vertinimas",
        uniqueConstraints = @UniqueConstraint(columnNames = {"fk_Naudotojasid_Naudotojas", "fk_Filmasid_Filmas"}))
public class Rating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_Vertinimas")
    private Long id;

    @Column(name = "ivertis", nullable = false)
    private Integer score;

    @Column(name = "sukurimoData", nullable = false)
    private LocalDate createdAt = LocalDate.now();

    @Column(name = "redagavimoData")
    private LocalDate editedAt;

    @ManyToOne
    @JoinColumn(name = "fk_Naudotojasid_Naudotojas", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "fk_Filmasid_Filmas", nullable = false)
    private Movie movie;

}
