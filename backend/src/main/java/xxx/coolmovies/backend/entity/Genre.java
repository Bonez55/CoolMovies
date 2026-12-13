package xxx.coolmovies.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "Zanras")
public class Genre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_Zanras")
    private Long id;

    @Column(name = "pavadinimas", nullable = false)
    private String name;

    @Column(name = "aprasymas")
    private String description;

}
