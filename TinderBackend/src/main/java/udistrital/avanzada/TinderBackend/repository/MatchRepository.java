package udistrital.avanzada.TinderBackend.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import udistrital.avanzada.TinderBackend.model.Match;
import udistrital.avanzada.TinderBackend.model.Usuario;

/**
 * 
 * @author Sofia
 * @version 1.1
 * @since 6/12/2025
 * 
 * Repositorio JPA para la entidad {@link Match}.
 */
public interface MatchRepository extends JpaRepository<Match, Long> {

    /**
     * Obtiene todos los matches en los que participa un usuario dado.
     *
     * @param u1 primer usuario.
     * @param u2 segundo usuario (generalmente igual a u1).
     * @return lista de matches en los que el usuario participa.
     */
    List<Match> findByUsuario1OrUsuario2(Usuario u1, Usuario u2);
}