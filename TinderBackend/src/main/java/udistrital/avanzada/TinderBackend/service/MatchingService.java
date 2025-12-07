package udistrital.avanzada.TinderBackend.service;


import java.util.List;
import udistrital.avanzada.TinderBackend.dto.match.MatchResponseDto;
import udistrital.avanzada.TinderBackend.dto.swipe.SwipeRequestDto;
import udistrital.avanzada.TinderBackend.dto.swipe.SwipeResponseDto;

/**
 * @author Sofia
 * @version 1.1
 * @since 6/12/2025
 * 
 * Contrato para operaciones relacionadas con swipes y matches.
 */
public interface MatchingService {

    /**
     * Registra un nuevo swipe realizado por un usuario sobre otro.
     *
     * @param request datos del swipe a registrar.
     * @return DTO con la información del swipe registrado.
     */
    SwipeResponseDto registrarSwipe(SwipeRequestDto request);

    /**
     * Lista todos los matches de un usuario.
     *
     * @param usuarioId identificador del usuario.
     * @return lista de matches en forma de DTO.
     */
    List<MatchResponseDto> listarMatchesDeUsuario(Long usuarioId);
    
    void eliminarMatch(Long matchId);
}