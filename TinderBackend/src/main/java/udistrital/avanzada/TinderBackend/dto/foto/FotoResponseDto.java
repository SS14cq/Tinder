package udistrital.avanzada.TinderBackend.dto.foto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * 
 * 
 * @author Sofia
 * @version 1.0
 * @since 6/12/2025
 * 
 * DTO de salida para exponer información de fotos al FrontEnd.
 */
@Getter
@Builder
public class FotoResponseDto {

    /**
     * Identificador único de la foto.
     */
    private Long id;

    /**
     * URL o ruta de la foto.
     */
    private String url;

    /**
     * Fecha de publicación de la foto.
     */
    private LocalDateTime fechaPublicacion;

    /**
     * Identificador del usuario propietario de la foto.
     */
    private Long usuarioId;

    /**
     * Nickname del usuario propietario de la foto.
     */
    private String usuarioNickname;
}