package udistrital.avanzada.TinderBackend.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import udistrital.avanzada.TinderBackend.model.Foto;
import udistrital.avanzada.TinderBackend.model.Usuario;

/**
 * 
 * @author Sofia
 * @version 1.1
 * @since 6/12/2025
 * Repositorio JPA para la entidad {@link Foto}.
 */
public interface FotoRepository extends JpaRepository<Foto, Long> {

    /**
     * Lista todas las fotos asociadas a un usuario.
     *
     * @param propietario usuario propietario.
     * @return lista de fotos del usuario.
     */
    List<Foto> findByPropietario(Usuario propietario);
}