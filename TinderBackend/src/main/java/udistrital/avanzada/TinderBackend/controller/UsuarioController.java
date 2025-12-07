package udistrital.avanzada.TinderBackend.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import udistrital.avanzada.TinderBackend.dto.RespuestaApi;
import udistrital.avanzada.TinderBackend.dto.usuario.UsuarioRequestDto;
import udistrital.avanzada.TinderBackend.dto.usuario.UsuarioResponseDto;
import udistrital.avanzada.TinderBackend.service.UsuarioService;

/**
 * 
 * 
 * @author Sofia
 * @version 1.2
 * @since 6/12/2025
 * 
 * 
 * Controlador REST que expone los endpoints para la gestión de usuarios.
 *
 * <p>
 * La URL base de este recurso es {@code /api/usuarios}.
 * Todas las respuestas se envuelven en un {@link RespuestaApi}.
 * </p>
 */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    /**
     * Crea una nueva instancia del controlador de usuarios.
     *
     * @param usuarioService servicio de negocio para operaciones sobre usuarios.
     */
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * Endpoint para registrar un nuevo usuario.
     *
     * @param request datos del usuario a registrar.
     * @return respuesta con el usuario creado.
     */
    @RequestMapping(
            method = RequestMethod.POST)
    public ResponseEntity<RespuestaApi<UsuarioResponseDto>> registrar(
            @Valid @RequestBody UsuarioRequestDto request) {

        UsuarioResponseDto dto = usuarioService.registrar(request);
        return ResponseEntity.ok(RespuestaApi.ok("Usuario registrado correctamente", dto));
    }

    /**
     * Endpoint para obtener el listado completo de usuarios registrados.
     *
     * @return lista de usuarios.
     */
    @RequestMapping(
            method = RequestMethod.GET)
    public ResponseEntity<RespuestaApi<List<UsuarioResponseDto>>> listar() {
        List<UsuarioResponseDto> usuarios = usuarioService.listarTodos();
        return ResponseEntity.ok(RespuestaApi.ok("Listado de usuarios", usuarios));
    }

    /**
     * Endpoint para consultar un usuario por su identificador.
     *
     * @param id identificador del usuario.
     * @return usuario correspondiente al id.
     */
    @RequestMapping(
            value = "/{id}",
            method = RequestMethod.GET)
    public ResponseEntity<RespuestaApi<UsuarioResponseDto>> obtener(
            @PathVariable("id") Long id) {

        UsuarioResponseDto dto = usuarioService.obtenerPorId(id);
        return ResponseEntity.ok(RespuestaApi.ok("Usuario encontrado", dto));
    }

    /**
     * Endpoint para actualizar los datos de un usuario.
     *
     * @param id      identificador del usuario a actualizar.
     * @param request nuevos datos del usuario.
     * @return usuario actualizado.
     */
    @RequestMapping(
            value = "/{id}",
            method = RequestMethod.PUT)
    public ResponseEntity<RespuestaApi<UsuarioResponseDto>> actualizar(
            @PathVariable("id") Long id,
            @Valid @RequestBody UsuarioRequestDto request) {

        UsuarioResponseDto dto = usuarioService.actualizar(id, request);
        return ResponseEntity.ok(RespuestaApi.ok("Usuario actualizado", dto));
    }

    /**
     * Endpoint para eliminar un usuario por su identificador.
     *
     * @param id identificador del usuario a eliminar.
     * @return respuesta sin cuerpo indicando éxito.
     */
    @RequestMapping(
            value = "/{id}",
            method = RequestMethod.DELETE)
    public ResponseEntity<RespuestaApi<Void>> eliminar(@PathVariable("id") Long id) {
        usuarioService.eliminar(id);
        return ResponseEntity.ok(RespuestaApi.ok("Usuario eliminado", null));
    }
}
