package udistrital.avanzada.TinderBackend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import udistrital.avanzada.TinderBackend.dto.RespuestaApi;

/**
 * 
 * 
 * @author Sofia
 * @version 1.2
 * @since 6/12/2025
 * 
 * Manejador global de excepciones para los controladores REST.
 *
 * <p>
 * Centraliza el tratamiento de errores para convertir excepciones en
 * respuestas JSON coherentes para el FrontEnd.
 * </p>
 */
@RestControllerAdvice
public class ManejadorGlobalExcepciones {
    
    /**
     * Maneja excepciones de tipo {@link NotFoundException}.
     *
     * @param ex excepción lanzada.
     * @return respuesta HTTP 404 con un {@link ApiResponse} de error.
     */
    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<RespuestaApi<Void>> manejarNoEncontrado(RecursoNoEncontradoException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(RespuestaApi.error(ex.getMessage()));
    }
    
    /**
     * Maneja excepciones de tipo {@link BusinessException}.
     *
     * @param ex excepción lanzada.
     * @return respuesta HTTP 400 con un {@link ApiResponse} de error.
     */
    @ExceptionHandler(ExcepcionNegocio.class)
    public ResponseEntity<RespuestaApi<Void>> manejarNegocio(ExcepcionNegocio ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(RespuestaApi.error(ex.getMessage()));
    }
    
    /**
     * Maneja errores de validación de parámetros anotados con Bean Validation.
     *
     * @param ex excepción lanzada por el mecanismo de validación.
     * @return respuesta HTTP 400 con el primer mensaje de error encontrado.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<RespuestaApi<Void>> manejarValidacion(MethodArgumentNotValidException ex) {
        String mensaje = ex.getBindingResult().getAllErrors().stream()
                .findFirst()
                .map(error -> error.getDefaultMessage())
                .orElse("Datos inválidos");
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(RespuestaApi.error(mensaje));
    }

    /**
     * Maneja cualquier otra excepción no prevista de forma específica.
     *
     * @param ex excepción lanzada.
     * @return respuesta HTTP 500 con mensaje genérico de error interno.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<RespuestaApi<Void>> manejarGenerica(Exception ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(RespuestaApi.error("Error interno del servidor"));
    }
}