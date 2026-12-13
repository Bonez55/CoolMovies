package xxx.coolmovies.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "Filmas")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_Filmas")
    private Long id;

    @Column(name = "pavadinimas", nullable = false)
    private String title;

    @Column(name = "isleidimoMetai", nullable = false)
    private Integer releaseYear;

    @Column(name = "aprasymas")
    private String description;

    @Column(name = "plakatoUrl")
    private String posterUrl;

    @Column(name = "vidutinisReitingas")
    private Double averageRating;

    @Column(name = "perziuruSkaicius")
    private Integer viewCount = 0;

    @Column(name = "archyvuotas", nullable = false)
    private boolean archived;

    @Column(name = "sukurimoData", nullable = false)
    private LocalDate createdAt = LocalDate.now();

    @ManyToMany
    @JoinTable(
            name = "FilmoZanras",
            joinColumns = @JoinColumn(name = "fk_Filmasid_Filmas"),
            inverseJoinColumns = @JoinColumn(name = "fk_Zanrasid_Zanras")
    )
    private Set<Genre> genres = new HashSet<>();

    @OneToMany(mappedBy = "movie")
    private Set<MovieActor> actors = new HashSet<>();

}
