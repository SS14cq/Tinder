package udistrital.avanzada.TinderBackend.exception;

/**
 * 
 * 
 * @author Sofia
 * @version 1.2
 * @since 6/12/2025
 * 
 * Excepción para representar errores de negocio o violaciones a reglas
 * de dominio dentro de la aplicación.
 */
public class ExcepcionNegocio extends RuntimeException {
    /**
     * Crea una nueva excepción de negocio con el mensaje especificado.
     *
     * @param message descripción del error de negocio.
     */
    public ExcepcionNegocio(String mensaje) {
        super(mensaje);
    }
}