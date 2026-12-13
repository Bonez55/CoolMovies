package xxx.coolmovies.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "Komentaras")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_Komentaras")
    private Long id;

    @Column(name = "tekstas", nullable = false)
    private String text;

    @Column(name = "sukurimoData", nullable = false)
    private LocalDate createdAt = LocalDate.now();

    @Column(name = "redagavimoData")
    private LocalDate editedAt;

    @Column(name = "moderavimoData")
    private LocalDate moderatedAt;

    @Column(name = "paslepimoPriezastis")
    private String hideReason;

    @Convert(converter = CommentStatus.Converter.class)
    @Column(name = "fk_busena", nullable = false)
    private CommentStatus status = CommentStatus.LAUKIA;

    @ManyToOne
    @JoinColumn(name = "fk_Filmasid_Filmas", nullable = false)
    private Movie movie;

    @ManyToOne
    @JoinColumn(name = "fk_autorius", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "fk_moderatorius")
    private User moderator;

}
