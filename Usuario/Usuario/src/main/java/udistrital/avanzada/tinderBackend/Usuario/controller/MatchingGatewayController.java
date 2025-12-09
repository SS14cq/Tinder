package udistrital.avanzada.tinderBackend.Usuario.controller;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

/**
 * Controlador Gateway que actúa como puente entre el frontend y el microservicio
 * de Matching. Redirige todas las peticiones al servicio ubicado en el puerto 8093.
 *
 * Este controlador utiliza el estilo antiguo de mapeos basado en {@link RequestMapping}.
 *
 * URL base local del microservicio: http://localhost:8093/api
 */
@RestController
@RequestMapping("")
public class MatchingGatewayController {

    private final RestTemplate restTemplate;

    // Ruta base del microservicio Matching
    private static final String MATCHING_SERVICE_BASE = "http://localhost:8093/api";

    public MatchingGatewayController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // =========================================================================
    // ========================= ENDPOINTS DE SWIPES ============================
    // =========================================================================

    /**
     * Registrar un swipe (LIKE / DISLIKE).
     *
     * Método: POST
     * URL: /swipes
     */
    @RequestMapping(value = "/swipes", method = RequestMethod.POST)
    public ResponseEntity<?> registrarSwipe(@RequestBody Object swipeData) {
        String url = MATCHING_SERVICE_BASE + "/swipes";
        ResponseEntity<Object> resp = restTemplate.postForEntity(url, swipeData, Object.class);
        return ResponseEntity.status(resp.getStatusCode()).body(resp.getBody());
    }

    /**
     * Deshacer el último swipe de un usuario.
     *
     * Método: POST
     * URL: /swipes/undo/{usuarioId}
     */
    @RequestMapping(value = "/swipes/undo/{usuarioId}", method = RequestMethod.POST)
    public ResponseEntity<?> undoSwipe(@PathVariable Long usuarioId) {
        String url = MATCHING_SERVICE_BASE + "/swipes/undo/" + usuarioId;
        ResponseEntity<Object> resp = restTemplate.postForEntity(url, null, Object.class);
        return ResponseEntity.status(resp.getStatusCode()).body(resp.getBody());
    }

    /**
     * Obtener estadísticas de swipes de un usuario.
     *
     * Método: GET
     * URL: /swipes/stats/{userId}
     */
    @RequestMapping(value = "/swipes/stats/{userId}", method = RequestMethod.GET)
    public ResponseEntity<?> getSwipeStats(@PathVariable Long userId) {
        String url = MATCHING_SERVICE_BASE + "/swipes/stats/" + userId;
        ResponseEntity<Object> resp = restTemplate.getForEntity(url, Object.class);
        return ResponseEntity.status(resp.getStatusCode()).body(resp.getBody());
    }

    /**
     * Obtener historial de swipes de un usuario.
     *
     * Método: GET
     * URL: /swipes/usuario/{userId}
     */
    @RequestMapping(value = "/swipes/usuario/{userId}", method = RequestMethod.GET)
    public ResponseEntity<?> getSwipeHistory(@PathVariable Long userId) {
        String url = MATCHING_SERVICE_BASE + "/swipes/usuario/" + userId;
        ResponseEntity<Object> resp = restTemplate.getForEntity(url, Object.class);
        return ResponseEntity.status(resp.getStatusCode()).body(resp.getBody());
    }


    // =========================================================================
    // ============================ ENDPOINTS MATCHES ===========================
    // =========================================================================

    /**
     * Obtener los matches de un usuario.
     *
     * Método: GET
     * URL: /matches/{userId}
     */
    @RequestMapping(value = "/matches/{userId}", method = RequestMethod.GET)
    public ResponseEntity<?> getMatches(@PathVariable Long userId) {
        String url = MATCHING_SERVICE_BASE + "/matches/" + userId;
        ResponseEntity<Object> resp = restTemplate.getForEntity(url, Object.class);
        return ResponseEntity.status(resp.getStatusCode()).body(resp.getBody());
    }

    /**
     * Eliminar un match.
     *
     * Método: DELETE
     * URL: /matches/{matchId}
     */
    @RequestMapping(value = "/matches/{matchId}", method = RequestMethod.DELETE)
    public ResponseEntity<Void> deleteMatch(@PathVariable Long matchId) {
        String url = MATCHING_SERVICE_BASE + "/matches/" + matchId;
        restTemplate.delete(url);
        return ResponseEntity.noContent().build();
    }

    /**
     * Verificar si ya existe un match entre dos usuarios.
     *
     * Método: GET
     * URL: /matches/check/{userId}/{perfilId}
     */
    @RequestMapping(value = "/matches/check/{userId}/{perfilId}", 
            method = RequestMethod.GET)
    public ResponseEntity<?> checkMatch(
            @PathVariable Long userId,
            @PathVariable Long perfilId) {

        String url = MATCHING_SERVICE_BASE + "/matches/check/" + userId + "/" + perfilId;
        ResponseEntity<Object> resp = restTemplate.getForEntity(url, Object.class);
        return ResponseEntity.status(resp.getStatusCode()).body(resp.getBody());
    }
}
