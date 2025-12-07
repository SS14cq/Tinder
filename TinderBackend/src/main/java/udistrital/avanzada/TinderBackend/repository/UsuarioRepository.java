package udistrital.avanzada.TinderBackend.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import udistrital.avanzada.TinderBackend.model.Usuario;

/**
 * @author Sofia
 * @version 1.1
 * @since 6/12/2025
 * 
 * Repositorio JPA para la entidad {@link Usuario}.
 *
 * <p>
 * Proporciona operaciones CRUD y búsquedas adicionales sobre la tabla de usuarios.
 * </p>
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Busca un usuario por su nickname.
     *
     * @param nickname alias a buscar.
     * @return un {@link Optional} que puede contener al usuario encontrado.
     */
    Optional<Usuario> findByNickname(String nickname);
}