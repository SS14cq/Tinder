package udistrital.avanzada.tinderBackend.Foto.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import udistrital.avanzada.tinderBackend.Foto.dto.FotoRequestDto;
import udistrital.avanzada.tinderBackend.Foto.dto.FotoResponseDto;
import udistrital.avanzada.tinderBackend.Foto.service.FotoService;

import java.util.List;

/**
 * Controlador REST para la gestión de fotos.
 */
@RestController
@RequestMapping("/api/fotos")
public class FotoController {

    private final FotoService fotoService;

    public FotoController(FotoService fotoService) {
        this.fotoService = fotoService;
    }

    /**
     * Crear foto a partir de un DTO JSON directo (no usado por el frontend actual, pero útil para pruebas).
     */
    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<FotoResponseDto> crear(@Valid @RequestBody FotoRequestDto request) {
        return ResponseEntity.ok(fotoService.crear(request));
    }

    /**
     * Endpoint usado por el gateway (Usuario) para subir fotos con multipart/form-data.
     * Equivale a POST /api/fotos/upload.
     */
    @RequestMapping(value = "/upload", method = RequestMethod.POST)
    public ResponseEntity<FotoResponseDto> upload(
            @RequestParam("foto") MultipartFile archivo,
            @RequestParam("usuarioId") Long usuarioId,
            @RequestParam(value = "esPrincipal", defaultValue = "false") boolean esPrincipal
    ) {
        return ResponseEntity.ok(fotoService.subirArchivo(archivo, usuarioId, esPrincipal));
    }

    @RequestMapping(value = "/usuario/{usuarioId}", method = RequestMethod.GET)
    public ResponseEntity<List<FotoResponseDto>> listarPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(fotoService.listarPorUsuario(usuarioId));
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.PUT)
    public ResponseEntity<FotoResponseDto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody FotoRequestDto request) {
        return ResponseEntity.ok(fotoService.actualizar(id, request));
    }

    @RequestMapping(value = "/{id}/principal", method = RequestMethod.PUT)
    public ResponseEntity<FotoResponseDto> marcarComoPrincipal(@PathVariable Long id) {
        return ResponseEntity.ok(fotoService.marcarComoPrincipal(id));
    }

     @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        fotoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
