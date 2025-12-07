package udistrital.avanzada.TinderBackend.model;

import udistrital.avanzada.TinderBackend.model.Usuario;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * 
 * @author Sofia
 * @version 1.2
 * @since 6/12/2025
 * 
 * Entidad que representa un match entre dos usuarios.
 *
 * <p>
 * Se genera cuando dos usuarios se han dado LIKE o SUPERLIKE mutuamente.
 * </p>
 */
@Getter
@Setter
@Entity
@Table(name = "matches")
public class Match {

    /**
     * Identificador único del match.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Primer usuario que forma parte del match.
     */
    @ManyToOne
    @JoinColumn(name = "usuario1_id", nullable = false)
    private Usuario usuario1;

    /**
     * Segundo usuario que forma parte del match.
     */
    @ManyToOne
    @JoinColumn(name = "usuario2_id", nullable = false)
    private Usuario usuario2;

    /**
     * Fecha y hora en que se produjo el match.
     */
    @Column(nullable = false)
    private LocalDateTime fechaMatch;
}