package udistrital.avanzada.tinderBackend.Foto.service;

import udistrital.avanzada.tinderBackend.Foto.dto.FotoRequestDto;
import udistrital.avanzada.tinderBackend.Foto.dto.FotoResponseDto;

import java.util.List;

/**
 * Contrato de operaciones de negocio para la gestión de fotos.
 */
public interface FotoService {

    FotoResponseDto crear(FotoRequestDto request);

    /**
     * Subir un archivo de foto (multipart) y registrar la entidad en base de datos.
     */
    FotoResponseDto subirArchivo(org.springframework.web.multipart.MultipartFile archivo,
                                 Long usuarioId,
                                 boolean esPrincipal);

    List<FotoResponseDto> listarPorUsuario(Long usuarioId);

    FotoResponseDto actualizar(Long id, FotoRequestDto request);

    /**
     * Marcar una foto como principal.
     */
    FotoResponseDto marcarComoPrincipal(Long id);

    void eliminar(Long id);
}
