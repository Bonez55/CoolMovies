package xxx.coolmovies.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "Rekomendacija")
public class Recommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_Rekomendacija")
    private Long id;

    @Column(name = "atitikimoRodiklis", nullable = false)
    private Double matchScore;

    @Column(name = "sugeneravimoData", nullable = false)
    private LocalDate generatedAt = LocalDate.now();

    @ManyToOne
    @JoinColumn(name = "fk_Naudotojasid_Naudotojas", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "fk_Filmasid_Filmas", nullable = false)
    private Movie movie;

}
