package udistrital.avanzada.TinderBackend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

/**
 * 
 * 
 * @author Sofia
 * @version 1.0
 * @since 6/12/2025
 * Envoltura estándar para respuestas REST de la API.
 *
 * <p>
 * Permite devolver de forma homogénea si la operación fue exitosa,
 * un mensaje asociado y un dato de tipo genérico.
 * </p>
 *
 * @param <T> tipo del objeto de datos que se retorna en la respuesta.
 */
@Getter
@AllArgsConstructor
@Builder
public class RespuestaApi<T> {

    /**
     * Indica si la operación fue exitosa ({@code true}) o produjo un error ({@code false}).
     */
    private final boolean success;

    /**
     * Mensaje asociado a la operación (informativo o descriptivo del error).
     */
    private final String message;

    /**
     * Datos retornados por la operación. Puede ser {@code null} en caso de error
     * o cuando la respuesta no requiere cuerpo.
     */
    private final T data;

    /**
     * Crea una respuesta exitosa con un mensaje y datos.
     *
     * @param message mensaje descriptivo.
     * @param data    datos devueltos.
     * @param <T>     tipo de los datos.
     * @return instancia de {@link RespuestaApi} marcada como exitosa.
     */
    public static <T> RespuestaApi<T> ok(String message, T data) {
        return RespuestaApi.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .build();
    }

    /**
     * Crea una respuesta de error únicamente con un mensaje.
     *
     * @param message mensaje descriptivo del error.
     * @param <T>     tipo genérico de los datos (vacío en este caso).
     * @return instancia de {@link RespuestaApi} marcada como no exitosa.
     */
    public static <T> RespuestaApi<T> error(String message) {
        return RespuestaApi.<T>builder()
                .success(false)
                .message(message)
                .data(null)
                .build();
    }
}