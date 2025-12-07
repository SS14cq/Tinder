package udistrital.avanzada.TinderBackend.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import udistrital.avanzada.TinderBackend.model.Usuario;

/**
 * 
 * @author Sofia
 * @version 1.2
 * @since 6/12/2025
 * 
 * Entidad que representa una foto asociada al perfil de un usuario.
 */
@Getter
@Setter
@Entity
@Table(name = "fotos")
public class Foto {

    /**
     * Identificador único de la foto.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * URL o ruta de acceso a la imagen almacenada.
     */
    @Column(nullable = false)
    private String url;

    /**
     * Fecha y hora en que la foto fue registrada en el sistema.
     */
    @Column(nullable = false)
    private LocalDateTime fechaPublicacion;

    /**
     * Usuario propietario de la foto.
     */
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario propietario;
}