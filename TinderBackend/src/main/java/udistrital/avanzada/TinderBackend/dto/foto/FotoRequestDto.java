package udistrital.avanzada.TinderBackend.dto.foto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

/**
 * 
 * 
 * @author Sofia
 * @version 1.0
 * @since 6/12/2025
 * 
 * DTO de entrada para crear una foto de usuario.
 */
@Getter
@Setter
public class FotoRequestDto {

    /**
     * Identificador del usuario al que se asociará la foto.
     */
    @NotNull
    private Long usuarioId;

    /**
     * URL o ruta de la foto que se desea registrar.
     */
    @NotBlank
    private String url;
}