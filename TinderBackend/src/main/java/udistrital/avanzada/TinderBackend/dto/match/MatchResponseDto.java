package udistrital.avanzada.TinderBackend.dto.match;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * 
 * @author Sofia
 * @version 1.0
 * @since 6/12/2025
 * 
 * DTO de salida para representar un match desde la perspectiva de un usuario.
 */
@Getter
@Builder
public class MatchResponseDto {

    /**
     * Identificador del match.
     */
    private Long id;

    /**
     * Identificador del otro usuario con el que se tiene match.
     */
    private Long usuarioId;

    /**
     * Nickname del otro usuario.
     */
    private String usuarioNickname;

    /**
     * Ciudad del otro usuario.
     */
    private String usuarioCiudad;

    /**
     * Fecha y hora en que se generó el match.
     */
    private LocalDateTime fechaMatch;
}