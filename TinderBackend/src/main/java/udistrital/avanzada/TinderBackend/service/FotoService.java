package udistrital.avanzada.TinderBackend.service;


import java.util.List;
import udistrital.avanzada.TinderBackend.dto.foto.FotoRequestDto;
import udistrital.avanzada.TinderBackend.dto.foto.FotoResponseDto;

/**
 * 
 * @author Sofia
 * @version 1.1
 * @since 6/12/2025
 * 
 * Contrato para operaciones de negocio relacionadas con fotos de usuario.
 */
public interface FotoService {

    /**
     * Crea una nueva foto asociada a un usuario.
     *
     * @param request datos de la foto a crear.
     * @return DTO con la información de la foto creada.
     */
    FotoResponseDto crear(FotoRequestDto request);

    /**
     * Lista todas las fotos de un usuario dado.
     *
     * @param usuarioId identificador del usuario.
     * @return lista de fotos del usuario.
     */
    List<FotoResponseDto> listarPorUsuario(Long usuarioId);

    /**
     * Elimina una foto por su identificador.
     *
     * @param fotoId identificador de la foto.
     */
    void eliminar(Long fotoId);
}