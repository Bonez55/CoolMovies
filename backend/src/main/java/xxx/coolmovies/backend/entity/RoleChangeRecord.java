package xxx.coolmovies.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "VaidmensKeitimoIrasas")
public class RoleChangeRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_VaidmensKeitimoIrasas")
    private Long id;

    @Column(name = "keitimoData", nullable = false)
    private LocalDate changedAt = LocalDate.now();

    @Column(name = "sekmingas", nullable = false)
    private boolean successful;

    @Column(name = "nesekmesPriezastis")
    private String failureReason;

    @Column(name = "laiskasIssiustas", nullable = false)
    private boolean emailSent;

    @ManyToOne
    @JoinColumn(name = "fk_senasVaidmuo", nullable = false)
    private Role oldRole;

    @ManyToOne
    @JoinColumn(name = "fk_naujasVaidmuo", nullable = false)
    private Role newRole;

    @ManyToOne
    @JoinColumn(name = "fk_keiciamasNaudotojas", nullable = false)
    private User targetUser;

    @ManyToOne
    @JoinColumn(name = "fk_administratorius", nullable = false)
    private User administrator;

}
