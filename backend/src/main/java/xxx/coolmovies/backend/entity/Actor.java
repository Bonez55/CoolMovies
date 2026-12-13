package xxx.coolmovies.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "Aktorius")
public class Actor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_Aktorius")
    private Long id;

    @Column(name = "vardasPavarde", nullable = false)
    private String name;

    @Column(name = "gimimoData")
    private LocalDate birthDate;

    @Column(name = "biografija")
    private String biography;

    @Column(name = "nuotraukosUrl")
    private String photoUrl;

}
