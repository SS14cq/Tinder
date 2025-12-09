package udistrital.avanzada.tinderBackend.Usuario.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import udistrital.avanzada.tinderBackend.Usuario.dto.UsuarioRequestDto;
import udistrital.avanzada.tinderBackend.Usuario.dto.UsuarioResponseDto;
import udistrital.avanzada.tinderBackend.Usuario.service.UsuarioService;

import java.util.List;
import java.util.Map;

/**
 * Controlador REST para la gestión de usuarios, implementado con la versión
 * antigua de mapeos usando {@link RequestMapping}.
 *
 * Exponde endpoints CRUD y otros usados por el frontend del proyecto Tinder.
 *
 * URL base: /api/usuarios
 */
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // ========================================================
    // ============== ENDPOINTS CRUD PRINCIPALES ==============
    // ========================================================

    /**
     * Registrar un nuevo usuario.
     *
     * Método: POST
     * URL: /api/usuarios
     */
    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<UsuarioResponseDto> registrar(
            @Valid @RequestBody UsuarioRequestDto request) {
        UsuarioResponseDto dto = usuarioService.registrar(request);
        return ResponseEntity.ok(dto);
    }

    /**
     * Listar todos los usuarios.
     *
     * Método: GET
     * URL: /api/usuarios
     */
    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<List<UsuarioResponseDto>> listar() {
        List<UsuarioResponseDto> usuarios = usuarioService.listarTodos();
        return ResponseEntity.ok(usuarios);
    }

    /**
     * Obtener un usuario por ID.
     *
     * Método: GET
     * URL: /api/usuarios/{id}
     */
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public ResponseEntity<UsuarioResponseDto> obtener(
            @PathVariable("id") Long id) {
        UsuarioResponseDto dto = usuarioService.obtenerPorId(id);
        return ResponseEntity.ok(dto);
    }

    /**
     * Actualizar un usuario por ID.
     *
     * Método: PUT
     * URL: /api/usuarios/{id}
     */
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT)
    public ResponseEntity<UsuarioResponseDto> actualizar(
            @PathVariable("id") Long id,
            @Valid @RequestBody UsuarioRequestDto request) {
        UsuarioResponseDto dto = usuarioService.actualizar(id, request);
        return ResponseEntity.ok(dto);
    }

    /**
     * Eliminar un usuario.
     *
     * Método: DELETE
     * URL: /api/usuarios/{id}
     */
    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<Void> eliminar(@PathVariable("id") Long id) {
        usuarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }


    // =========================================================================
    // ============== ENDPOINTS ADICIONALES PARA EL FRONTEND ===================
    // =========================================================================

    /**
     * Registro desde el frontend.
     *
     * Método: POST
     * URL: /api/usuarios/registro
     */
    @RequestMapping(value = "/registro", method = RequestMethod.POST)
    public ResponseEntity<UsuarioResponseDto> registrarDesdeFrontend(
            @Valid @RequestBody UsuarioRequestDto request) {
        UsuarioResponseDto dto = usuarioService.registrar(request);
        return ResponseEntity.ok(dto);
    }

    /**
     * Login del usuario.
     * El frontend envía nickname o email en el campo "nickname".
     *
     * Método: POST
     * URL: /api/usuarios/login
     */
    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public ResponseEntity<UsuarioResponseDto> login(
            @RequestBody Map<String, String> body) {

        String nickname = body.getOrDefault("nickname", "");
        String password = body.getOrDefault("password", "");

        UsuarioResponseDto dto = usuarioService.login(nickname, password);
        return ResponseEntity.ok(dto);
    }

    /**
     * Verificación de disponibilidad de nickname.
     *
     * Método: GET
     * URL: /api/usuarios/check-nickname/{nickname}
     */
    @RequestMapping(value = "/check-nickname/{nickname}", method = RequestMethod.GET)
    public Map<String, Boolean> checkNickname(@PathVariable String nickname) {
        boolean available = usuarioService.listarTodos().stream()
                .noneMatch(u -> u.getNickname().equalsIgnoreCase(nickname));

        return Map.of("available", available);
    }

    /**
     * Verificación de email disponible.
     *
     * Método: GET
     * URL: /api/usuarios/check-email/{email}
     */
    @RequestMapping(value = "/check-email/{email}", method = RequestMethod.GET)
    public Map<String, Boolean> checkEmail(@PathVariable String email) {
        boolean available = usuarioService.listarTodos().stream()
                .noneMatch(u -> u.getEmail().equalsIgnoreCase(email));

        return Map.of("available", available);
    }

    /**
     * Cambio de contraseña del usuario.
     *
     * Método: PUT
     * URL: /api/usuarios/{id}/password
     */
    @RequestMapping(value = "/{id}/password", method = RequestMethod.PUT)
    public ResponseEntity<Void> cambiarPassword(
            @PathVariable("id") Long id,
            @RequestBody Map<String, String> body) {

        String currentPassword = body.getOrDefault("currentPassword", "");
        String newPassword = body.getOrDefault("newPassword", "");

        usuarioService.cambiarPassword(id, currentPassword, newPassword);
        return ResponseEntity.noContent().build();
    }

    /**
     * Actualización de configuraciones del perfil.
     *
     * Método: PUT
     * URL: /api/usuarios/{id}/settings
     */
    @RequestMapping(value = "/{id}/settings", method = RequestMethod.PUT)
    public ResponseEntity<Void> actualizarSettings(
            @PathVariable("id") Long id,
            @RequestBody Map<String, Object> settings) {
        return ResponseEntity.noContent().build();
    }

    /**
     * Estadísticas del usuario.
     *
     * Método: GET
     * URL: /api/usuarios/{id}/stats
     */
    @RequestMapping(value = "/{id}/stats", method = RequestMethod.GET)
    public Map<String, Object> stats(@PathVariable("id") Long id) {
        return Map.of(
                "totalMatches", 0,
                "totalLikes", 0,
                "totalSuperLikes", 0,
                "profileViews", 0
        );
    }

    /**
     * Reporte de problemas desde el frontend.
     *
     * Método: POST
     * URL: /api/usuarios/report
     */
    @RequestMapping(value = "/report", method = RequestMethod.POST)
    public Map<String, Object> report(@RequestBody Map<String, Object> reportBody) {
        return Map.of(
                "status", "OK",
                "message", "Reporte recibido",
                "data", reportBody
        );
    }
}
