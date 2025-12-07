package udistrital.avanzada.TinderBackend.controller;

import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import udistrital.avanzada.TinderBackend.dto.RespuestaApi;
import udistrital.avanzada.TinderBackend.dto.match.MatchResponseDto;
import udistrital.avanzada.TinderBackend.dto.swipe.SwipeRequestDto;
import udistrital.avanzada.TinderBackend.dto.swipe.SwipeResponseDto;
import udistrital.avanzada.TinderBackend.service.MatchingService;

/**
 * 
 * @author Sofia
 * @version 1.2
 * @since 6/12/2025
 * 
 * 
 * Controlador REST para operaciones de swiping y matching entre usuarios.
 *
 * <p>
 * La URL base de este recurso es {@code /api/matching}.
 * </p>
 */
@RestController
@RequestMapping("/api/matching")
@CrossOrigin
public class MatchingController {

    private final MatchingService matchingService;

    /**
     * Crea una nueva instancia del controlador de matching.
     *
     * @param matchingService servicio de negocio para matching.
     */
    public MatchingController(MatchingService matchingService) {
        this.matchingService = matchingService;
    }

    /**
     * Endpoint para registrar un nuevo swipe.
     *
     * @param request datos del swipe a registrar.
     * @return información del swipe registrado.
     */
    @RequestMapping(
            value = "/swipe",
            method = RequestMethod.POST)
    public ResponseEntity<RespuestaApi<SwipeResponseDto>> swipe(
            @Valid @RequestBody SwipeRequestDto request) {

        SwipeResponseDto dto = matchingService.registrarSwipe(request);
        return ResponseEntity.ok(RespuestaApi.ok("Swipe registrado correctamente", dto));
    }

    /**
     * Endpoint para listar todos los matches de un usuario.
     *
     * @param usuarioId identificador del usuario.
     * @return lista de matches.
     */
    @RequestMapping(
            value = "/matches/{usuarioId}",
            method = RequestMethod.GET)
    public ResponseEntity<RespuestaApi<List<MatchResponseDto>>> listarMatches(
            @PathVariable("usuarioId") Long usuarioId) {

        List<MatchResponseDto> matches = matchingService.listarMatchesDeUsuario(usuarioId);
        return ResponseEntity.ok(RespuestaApi.ok("Listado de matches del usuario", matches));
    }

    /**
     * Endpoint para eliminar un match por su identificador.
     *
     * @param matchId identificador del match.
     * @return respuesta de éxito sin cuerpo.
     */
    @RequestMapping(
            value = "/matches/{matchId}",
            method = RequestMethod.DELETE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<RespuestaApi<Void>> eliminarMatch(
            @PathVariable("matchId") Long matchId) {

        matchingService.eliminarMatch(matchId);
        return ResponseEntity.ok(RespuestaApi.ok("Match eliminado correctamente", null));
    }
}