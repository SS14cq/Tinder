package udistrital.avanzada.TinderBackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import udistrital.avanzada.TinderBackend.model.Swipe;
import udistrital.avanzada.TinderBackend.model.Usuario;

/**
 * 
 * @author Sofia
 * @version 1.1
 * @since 6/12/2025
 * 
 * Repositorio JPA para la entidad {@link Swipe}.
 */
public interface SwipeRepository extends JpaRepository<Swipe, Long> {

    /**
     * Busca un swipe concreto entre un origen y un destino.
     *
     * @param origen  usuario que realizó el swipe.
     * @param destino usuario que lo recibe.
     * @return {@link Optional} con el swipe si existe.
     */
    Optional<Swipe> findByOrigenAndDestino(Usuario origen, Usuario destino);
}