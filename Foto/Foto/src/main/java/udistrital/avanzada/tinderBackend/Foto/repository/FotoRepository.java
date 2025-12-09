package udistrital.avanzada.tinderBackend.Foto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import udistrital.avanzada.tinderBackend.Foto.model.Foto;

import java.util.List;

/**
 * Repositorio JPA para la entidad Foto.
 */
@Repository
public interface FotoRepository extends JpaRepository<Foto, Long> {

    /** Obtiene todas las fotos de un usuario dado. */
    List<Foto> findByUsuarioId(Long usuarioId);
}
