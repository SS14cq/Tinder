package udistrital.avanzada.tinderBackend.Usuario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import udistrital.avanzada.tinderBackend.Usuario.model.Usuario;

import java.util.Optional;

/**
 * Repositorio JPA para la entidad {@link Usuario}.
 * Proporciona operaciones CRUD y búsquedas adicionales sobre la tabla persona.
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Busca un usuario por su nickname.
     *
     * @param nickname alias a buscar.
     * @return un {@link Optional} que puede contener al usuario encontrado.
     */
    Optional<Usuario> findByNickname(String nickname);

    /**
     * Busca un usuario por su email.
     *
     * @param email correo a buscar.
     * @return un {@link Optional} que puede contener al usuario encontrado.
     */
    Optional<Usuario> findByEmail(String email);
}
