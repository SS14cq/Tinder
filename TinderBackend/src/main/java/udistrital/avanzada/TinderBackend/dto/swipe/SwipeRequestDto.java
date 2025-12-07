package udistrital.avanzada.TinderBackend.dto.swipe;

import udistrital.avanzada.TinderBackend.model.Swipe;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

/**
 * 
 * @author Sofia
 * @version 1.0
 * @since 6/12/2025
 * 
 * DTO de entrada para registrar un swipe.
 */
@Getter
@Setter
public class SwipeRequestDto {

    /**
     * Identificador del usuario que realiza el swipe.
     */
    @NotNull
    private Long origenId;

    /**
     * Identificador del usuario que recibe el swipe.
     */
    @NotNull
    private Long destinoId;

    /**
     * Tipo de swipe (LIKE, DISLIKE, SUPERLIKE).
     */
    @NotNull
    private Swipe.TipoSwipe tipo;
}