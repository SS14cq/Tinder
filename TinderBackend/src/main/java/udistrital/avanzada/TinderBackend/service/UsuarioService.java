package udistrital.avanzada.TinderBackend.service;


import java.util.List;
import udistrital.avanzada.TinderBackend.dto.usuario.UsuarioRequestDto;
import udistrital.avanzada.TinderBackend.dto.usuario.UsuarioResponseDto;

/**
 * 
 * @author Sofia
 * @version 1.1
 * @since 6/12/2025
 * 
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
}