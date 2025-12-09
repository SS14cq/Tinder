package udistrital.avanzada.tinderBackend.Matching.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import udistrital.avanzada.tinderBackend.Matching.model.Relacion;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio JPA para la entidad Relacion.
 */
@Repository
public interface RelacionRepository extends JpaRepository<Relacion, Long> {

    /** Busca una relación concreta entre dos usuarios con un tipo dentro de una lista. */
    Optional<Relacion> findByUsuarioOrigenIdAndUsuarioDestinoIdAndTipoIn(
            Long usuarioOrigenId,
            Long usuarioDestinoId,
            List<String> tipo);

    /** Devuelve todas las relaciones de un usuario como origen con un tipo dado. */
    List<Relacion> findByUsuarioOrigenIdAndTipo(Long usuarioOrigenId, String tipo);

    /** Devuelve todas las relaciones de un usuario como destino con un tipo dado. */
    List<Relacion> findByUsuarioDestinoIdAndTipo(Long usuarioDestinoId, String tipo);
}
