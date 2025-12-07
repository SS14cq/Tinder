package udistrital.avanzada.TinderBackend.dto.swipe;

import udistrital.avanzada.TinderBackend.model.Swipe;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * 
 * @author Sofia
 * @version 1.0
 * @since 6/12/2025
 * 
 * DTO de salida para mostrar información de un swipe.
 */
@Getter
@Builder
public class SwipeResponseDto {

    /**
     * Identificador del swipe.
     */
    private Long id;

    /**
     * Identificador del usuario que realiza el swipe.
     */
    private Long origenId;

    /**
     * Nickname del usuario que realiza el swipe.
     */
    private String origenNickname;

    /**
     * Identificador del usuario que recibe el swipe.
     */
    private Long destinoId;

    /**
     * Nickname del usuario que recibe el swipe.
     */
    private String destinoNickname;

    /**
     * Tipo de swipe realizado.
     */
    private Swipe.TipoSwipe tipo;

    /**
     * Fecha y hora en que se realizó el swipe.
     */
    private LocalDateTime fecha;
}