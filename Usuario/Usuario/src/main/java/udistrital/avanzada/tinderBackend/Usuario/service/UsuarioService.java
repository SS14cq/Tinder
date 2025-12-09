package udistrital.avanzada.tinderBackend.Usuario.service;

import udistrital.avanzada.tinderBackend.Usuario.dto.UsuarioRequestDto;
import udistrital.avanzada.tinderBackend.Usuario.dto.UsuarioResponseDto;

import java.util.List;

/**
 * Contrato para operaciones de negocio relacionadas con usuarios.
 */
public interface UsuarioService {

    /**
     * Registra un nuevo usuario en el sistema.
     *
     * @param request datos del usuario a registrar.
     * @return DTO con la información del usuario creado.
     */
    UsuarioResponseDto registrar(UsuarioRequestDto request);

    /**
     * Retorna el listado completo de usuarios.
     *
     * @return lista de usuarios.
     */
    List<UsuarioResponseDto> listarTodos();

    /**
     * Obtiene un usuario a partir de su identificador.
     *
     * @param id identificador del usuario.
     * @return DTO con la información del usuario.
     */
    UsuarioResponseDto obtenerPorId(Long id);

    /**
     * Actualiza los datos de un usuario existente.
     *
     * @param id      identificador del usuario.
     * @param request nuevos datos del usuario.
     * @return DTO con la información actualizada.
     */
    UsuarioResponseDto actualizar(Long id, UsuarioRequestDto request);

    /**
     * Elimina un usuario por su identificador.
     *
     * @param id identificador del usuario.
     */
    void eliminar(Long id);

    /**
     * Autentica a un usuario a partir de su nickname (o email) y contraseña.
     */
    UsuarioResponseDto login(String nicknameOrEmail, String password);

    /**
     * Cambia la contraseña de un usuario.
     */
    void cambiarPassword(Long id, String currentPassword, String newPassword);
}
