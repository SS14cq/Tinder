package udistrital.avanzada.tinderBackend.Matching.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Entidad que representa una relación (swipe/match) entre dos usuarios.
 */
@Entity
@Table(name = "relacion")
public class Relacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Usuario que realiza la acción (like/dislike/superlike). */
    @Column(name = "usuario_origen_id", nullable = false)
    private Long usuarioOrigenId;

    /** Usuario sobre el que se realiza la acción. */
    @Column(name = "usuario_destino_id", nullable = false)
    private Long usuarioDestinoId;

    /** Tipo de relación: LIKE, DISLIKE, SUPERLIKE, MATCH. */
    @Column(name = "tipo", nullable = false, length = 15)
    private String tipo;

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha = LocalDateTime.now();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUsuarioOrigenId() {
        return usuarioOrigenId;
    }

    public void setUsuarioOrigenId(Long usuarioOrigenId) {
        this.usuarioOrigenId = usuarioOrigenId;
    }

    public Long getUsuarioDestinoId() {
        return usuarioDestinoId;
    }

    public void setUsuarioDestinoId(Long usuarioDestinoId) {
        this.usuarioDestinoId = usuarioDestinoId;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
}
