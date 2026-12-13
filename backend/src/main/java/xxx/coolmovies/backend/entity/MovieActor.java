package xxx.coolmovies.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Getter
@Setter
@Entity
@Table(name = "FilmoAktorius")
public class MovieActor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_FilmoAktorius")
    private Long id;

    @Column(name = "personazoVardas", nullable = false)
    private String characterName;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "fk_Filmasid_Filmas", nullable = false)
    private Movie movie;

    @ManyToOne
    @JoinColumn(name = "fk_Aktoriusid_Aktorius", nullable = false)
    private Actor actor;

}
