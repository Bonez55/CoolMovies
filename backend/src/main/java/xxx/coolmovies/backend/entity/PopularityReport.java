package xxx.coolmovies.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "PopuliarumoAtaskaita")
public class PopularityReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_PopuliarumoAtaskaita")
    private Long id;

    @Column(name = "sugeneravimoData", nullable = false)
    private LocalDate generatedAt = LocalDate.now();

    @Column(name = "laikotarpioPradzia", nullable = false)
    private LocalDate periodStart;

    @Column(name = "laikotarpioPabaiga", nullable = false)
    private LocalDate periodEnd;

    @Column(name = "perziuruIsviso", nullable = false)
    private Integer totalViews;

    @Column(name = "komentaruIsviso", nullable = false)
    private Integer totalComments;

    @Column(name = "vidutinisReitingas", nullable = false)
    private Double averageRating;

    @ManyToOne
    @JoinColumn(name = "fk_generaves", nullable = false)
    private User generatedBy;

}
