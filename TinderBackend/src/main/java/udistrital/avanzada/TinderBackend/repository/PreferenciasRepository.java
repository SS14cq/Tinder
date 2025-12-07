package udistrital.avanzada.TinderBackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import udistrital.avanzada.TinderBackend.model.Preferencias;
import udistrital.avanzada.TinderBackend.model.Usuario;

/**
 * @author Sofia
 * @version 1.1
 * @since 6/12/2025
 * 
 * Repositorio JPA para la entidad {@link Preferencias}.
 */
public interface PreferenciasRepository extends JpaRepository<Preferencias, Long> {

    /**
     * Obtiene las preferencias asociadas a un usuario específico.
     *
     * @param usuario usuario dueño de las preferencias.
     * @return {@link Optional} con la entidad si existe.
     */
    Optional<Preferencias> findByUsuario(Usuario usuario);
}