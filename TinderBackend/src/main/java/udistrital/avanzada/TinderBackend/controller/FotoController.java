package udistrital.avanzada.TinderBackend.controller;

import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import udistrital.avanzada.TinderBackend.dto.RespuestaApi;
import udistrital.avanzada.TinderBackend.dto.foto.FotoRequestDto;
import udistrital.avanzada.TinderBackend.dto.foto.FotoResponseDto;
import udistrital.avanzada.TinderBackend.service.FotoService;

/**
 * 
 * @author Sofia
 * @version 1.2
 * @since 6/12/2025
 * 
 * Controlador REST para la gestión de fotos de usuario.
 */
@RestController
@RequestMapping("/api/fotos")
public class FotoController {

    private final FotoService fotoService;

    /**
     * Crea una nueva instancia del controlador de fotos.
     *
     * @param fotoService servicio de negocio para fotos.
     */
    public FotoController(FotoService fotoService) {
        this.fotoService = fotoService;
    }

    /**
     * Endpoint para crear una nueva foto asociada a un usuario.
     *
     * @param request datos de la foto.
     * @return foto creada.
     */
    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<RespuestaApi<FotoResponseDto>> crear(
            @Valid @RequestBody FotoRequestDto request) {

        FotoResponseDto dto = fotoService.crear(request);
        return ResponseEntity.ok(RespuestaApi.ok("Foto creada correctamente", dto));
    }

    /**
     * Endpoint para listar fotos de un usuario.
     *
     * @param usuarioId identificador del usuario.
     * @return lista de fotos del usuario.
     */
    @RequestMapping(
            value = "/usuario/{usuarioId}",
            method = RequestMethod.GET    )
    public ResponseEntity<RespuestaApi<List<FotoResponseDto>>> listarPorUsuario(
            @PathVariable("usuarioId") Long usuarioId) {

        List<FotoResponseDto> fotos = fotoService.listarPorUsuario(usuarioId);
        return ResponseEntity.ok(RespuestaApi.ok("Listado de fotos del usuario", fotos));
    }

    /**
     * Endpoint para eliminar una foto por su identificador.
     *
     * @param fotoId identificador de la foto.
     * @return respuesta de éxito sin cuerpo.
     */
    @RequestMapping(
            value = "/{fotoId}",
            method = RequestMethod.DELETE)
    public ResponseEntity<RespuestaApi<Void>> eliminar(
            @PathVariable("fotoId") Long fotoId) {

        fotoService.eliminar(fotoId);
        return ResponseEntity.ok(RespuestaApi.ok("Foto eliminada correctamente", null));
    }
}