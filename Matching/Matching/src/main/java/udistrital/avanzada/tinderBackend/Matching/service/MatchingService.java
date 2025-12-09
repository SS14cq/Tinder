package udistrital.avanzada.tinderBackend.Matching.service;

import udistrital.avanzada.tinderBackend.Matching.dto.RelacionRequestDto;
import udistrital.avanzada.tinderBackend.Matching.dto.RelacionResponseDto;

import java.util.List;

/**
 * Contrato de operaciones de negocio para swipes y matches.
 */
public interface MatchingService {

    /** Registra un swipe y, si hay like mutuo, genera MATCH. */
    RelacionResponseDto registrarSwipe(RelacionRequestDto request);

    /** Lista todos los MATCH de un usuario (donde participa como origen o destino). */
    List<RelacionResponseDto> listarMatches(Long usuarioId);

    /** Elimina una relación concreta (por ejemplo, para dejar de ser match). */
    void eliminarRelacion(Long idRelacion);
}
