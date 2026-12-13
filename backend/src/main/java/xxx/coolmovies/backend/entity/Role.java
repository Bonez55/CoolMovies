package xxx.coolmovies.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "Vaidmuo")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_Vaidmuo")
    private Long id;

    public static final String USER = "Naudotojas";
    public static final String MODERATOR = "Moderatorius";
    public static final String ADMIN = "Administratorius";

    @Column(name = "pavadinimas", nullable = false)
    private String name;

    @Column(name = "aprasymas")
    private String description;

}
