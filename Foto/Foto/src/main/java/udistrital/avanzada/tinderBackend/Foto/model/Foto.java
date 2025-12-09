package udistrital.avanzada.tinderBackend.Foto.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

/**
 * Entidad que representa una foto de perfil de un usuario en Tinder UD.
 */
@Entity
@Table(name = "foto")
public class Foto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Identificador del usuario dueño de la foto (referencia a persona.id en usuario-service). */
    @NotNull
    @Column(name = "usuario_id", nullable = false)
    private Long usuarioId;

    /** URL o nombre del archivo de la foto. */
    @NotBlank
    @Column(name = "url", nullable = false, length = 255)
    private String url;

    /** Descripción opcional de la foto. */
    @Column(name = "descripcion", length = 250)
    private String descripcion;

    /** Fecha y hora de publicación de la foto. */
    @Column(name = "fecha_publicacion", nullable = false)
    private LocalDateTime fechaPublicacion = LocalDateTime.now();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDateTime getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(LocalDateTime fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }
}
