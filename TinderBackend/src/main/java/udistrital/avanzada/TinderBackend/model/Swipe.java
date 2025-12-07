package udistrital.avanzada.TinderBackend.model;

import udistrital.avanzada.TinderBackend.model.Usuario;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * 
 * @author Sofia
 * @version 1.1
 * @since 6/12/2025
 * 
 * Entidad que representa una acción de swipe entre dos usuarios.
 *
 * <p>
 * Puede ser LIKE, DISLIKE o SUPERLIKE, e incluye la fecha y los usuarios
 * involucrados (origen y destino).
 * </p>
 */
@Getter
@Setter
@Entity
@Table(name = "swipes")
public class Swipe {

    /**
     * Tipos de swipe soportados.
     */
    public enum TipoSwipe {
        /**
         * Indica que el perfil gusta al usuario.
         */
        LIKE,
        /**
         * Indica que el perfil no interesa al usuario.
         */
        DISLIKE,
        /**
         * Indica un interés especial en el perfil.
         */
        SUPERLIKE
    }

    /**
     * Identificador único del swipe.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Usuario que realiza el swipe.
     */
    @ManyToOne
    @JoinColumn(name = "origen_id", nullable = false)
    private Usuario origen;

    /**
     * Usuario sobre el cual se realiza el swipe.
     */
    @ManyToOne
    @JoinColumn(name = "destino_id", nullable = false)
    private Usuario destino;

    /**
     * Tipo de acción realizada (LIKE, DISLIKE, SUPERLIKE).
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoSwipe tipo;

    /**
     * Fecha y hora en la que se realizó el swipe.
     */
    @Column(nullable = false)
    private LocalDateTime fecha;
}