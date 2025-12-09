package udistrital.avanzada.tinderBackend.Matching.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import udistrital.avanzada.tinderBackend.Matching.dto.RelacionRequestDto;
import udistrital.avanzada.tinderBackend.Matching.dto.RelacionResponseDto;
import udistrital.avanzada.tinderBackend.Matching.service.MatchingService;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador REST para el microservicio de Matching.
 *
 * Importante: este microservicio es llamado por el gateway del servicio Usuario,
 * que expone /api/swipes y /api/matches al frontend.
 */
@RestController
@RequestMapping("/api")
public class MatchingController {

    private final MatchingService matchingService;

    public MatchingController(MatchingService matchingService) {
        this.matchingService = matchingService;
    }

    /**
     * Registra un swipe (LIKE, DISLIKE, SUPERLIKE).
     * El frontend envía un JSON con campos: usuarioId, perfilId, tipo, fecha.
     * Aquí lo adaptamos al DTO interno RelacionRequestDto (origen/destino).
     */
    @PostMapping("/swipes")
    public ResponseEntity<RelacionResponseDto> registrarSwipe(@RequestBody Map<String, Object> swipeData) {
        Long usuarioId = swipeData.get("usuarioId") != null
                ? ((Number) swipeData.get("usuarioId")).longValue() : null;
        Long perfilId = swipeData.get("perfilId") != null
                ? ((Number) swipeData.get("perfilId")).longValue() : null;
        String tipo = (String) swipeData.get("tipo");

        RelacionRequestDto request = new RelacionRequestDto();
        request.setUsuarioOrigenId(usuarioId);
        request.setUsuarioDestinoId(perfilId);
        request.setTipo(tipo);

        return ResponseEntity.ok(matchingService.registrarSwipe(request));
    }

    /**
     * Lista todos los MATCH de un usuario.
     */
    @GetMapping("/matches/{usuarioId}")
    public ResponseEntity<List<RelacionResponseDto>> listarMatches(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(matchingService.listarMatches(usuarioId));
    }

    /**
     * Elimina una relación (por ejemplo, dejar de ser match).
     */
    @DeleteMapping("/matches/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable("id") Long idRelacion) {
        matchingService.eliminarRelacion(idRelacion);
        return ResponseEntity.noContent().build();
    }

    /**
     * Deshacer último swipe de un usuario.
     * De momento se devuelve 200 OK sin lógica (pendiente de implementar en servicio/repositorio).
     */
    @PostMapping("/swipes/undo/{usuarioId}")
    public ResponseEntity<Map<String, Object>> undoSwipe(@PathVariable Long usuarioId) {
        Map<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        resp.put("usuarioId", usuarioId);
        return ResponseEntity.ok(resp);
    }

    /**
     * Verifica si existe match entre dos usuarios.
     * Por ahora siempre responde isMatch=false (lógica detallada pendiente).
     */
    @GetMapping("/matches/check/{userId}/{perfilId}")
    public ResponseEntity<Map<String, Boolean>> checkMatch(@PathVariable Long userId,
                                                           @PathVariable Long perfilId) {
        Map<String, Boolean> resp = new HashMap<>();
        resp.put("isMatch", false);
        return ResponseEntity.ok(resp);
    }

    /**
     * Devuelve estadísticas simples de swipes.
     * Por ahora datos en cero; se puede implementar consultando la tabla relacion.
     */
    @GetMapping("/swipes/stats/{userId}")
    public ResponseEntity<Map<String, Object>> getSwipeStats(@PathVariable Long userId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalLikes", 0);
        stats.put("totalNopes", 0);
        stats.put("totalSuperLikes", 0);
        stats.put("totalMatches", 0);
        return ResponseEntity.ok(stats);
    }

    /**
     * Devuelve historial de swipes de un usuario.
     * De momento devuelve lista vacía; se podría implementar usando el repositorio.
     */
    @GetMapping("/swipes/usuario/{userId}")
    public ResponseEntity<List<RelacionResponseDto>> getSwipeHistory(@PathVariable Long userId) {
        return ResponseEntity.ok(Collections.emptyList());
    }
}
