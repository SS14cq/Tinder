package udistrital.avanzada.TinderBackend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * 
 * @author Sofia
 * @version 1.2
 * @since 6/12/2025
 * 
 * Entidad que almacena las preferencias de búsqueda de un usuario.
 *
 * <p>
 * Incluye rango de edad preferido, distancia máxima y género buscado.
 * </p>
 */
@Getter
@Setter
@Entity
@Table(name = "preferencias")
public class Preferencias {

    /**
     * Identificador único de las preferencias.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Edad mínima de los usuarios sugeridos.
     */
    private Integer edadMin;

    /**
     * Edad máxima de los usuarios sugeridos.
     */
    private Integer edadMax;

    /**
     * Distancia máxima (en kilómetros) para las sugerencias de perfiles.
     */
    private Integer distanciaKm;

    /**
     * Género buscado: M, F, TODOS, etc.
     */
    private String generoBuscado;

    /**
     * Usuario al que pertenecen estas preferencias.
     */
    @OneToOne
    @JoinColumn(name = "usuario_id", nullable = false, unique = true)
    private Usuario usuario;
}