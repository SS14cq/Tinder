package udistrital.avanzada.TinderBackend.exception;
/**
 * 
 * @author Sofia
 * @version 1.1
 * @since 6/12/2025
 * 
 * 
 * Excepción para indicar que un recurso solicitado no fue encontrado.
 *
 * <p>
 * Se utiliza para retornar un código de estado HTTP 404 a través del
 * manejador global de excepciones.
 * </p>
 */
public class RecursoNoEncontradoException extends RuntimeException {
    
    /**
     * Crea una nueva excepción indicando el mensaje descriptivo.
     *
     * @param mensaje detalle del recurso no encontrado.
     */
    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}