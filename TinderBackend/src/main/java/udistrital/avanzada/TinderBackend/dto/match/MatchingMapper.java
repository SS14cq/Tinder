package udistrital.avanzada.TinderBackend.dto.match;

import udistrital.avanzada.TinderBackend.dto.swipe.SwipeResponseDto;
import udistrital.avanzada.TinderBackend.dto.match.MatchResponseDto;
import udistrital.avanzada.TinderBackend.model.Match;
import udistrital.avanzada.TinderBackend.model.Swipe;
import udistrital.avanzada.TinderBackend.model.Usuario;


/**
 * 
 * @author Sofia
 * @version 1.1
 * @since 6/12/2025
 * 
 * Clase utilitaria para conversión entre entidades de matching y DTOs.
 */
public final class MatchingMapper {

    /**
     * Constructor privado para evitar instanciación.
     */
    private MatchingMapper() {
    }

    /**
     * Convierte una entidad {@link Swipe} en un DTO de respuesta.
     *
     * @param s swipe a convertir.
     * @return DTO con los datos del swipe.
     */
    public static SwipeResponseDto toSwipeResponse(Swipe s) {
        return SwipeResponseDto.builder()
                .id(s.getId())
                .origenId(s.getOrigen().getId())
                .origenNickname(s.getOrigen().getNickname())
                .destinoId(s.getDestino().getId())
                .destinoNickname(s.getDestino().getNickname())
                .tipo(s.getTipo())
                .fecha(s.getFecha())
                .build();
    }

    /**
     * Convierte un {@link Match} en un DTO desde la perspectiva del usuario base.
     *
     * @param match entidad de match.
     * @param base  usuario desde cuya perspectiva se construye la respuesta.
     * @return DTO con la información del otro usuario en el match.
     */
    public static MatchResponseDto toMatchResponseForUsuario(Match match, Usuario base) {
        Usuario otro = match.getUsuario1().getId().equals(base.getId())
                ? match.getUsuario2()
                : match.getUsuario1();

        return MatchResponseDto.builder()
                .id(match.getId())
                .usuarioId(otro.getId())
                .usuarioNickname(otro.getNickname())
                .usuarioCiudad(otro.getCiudad())
                .fechaMatch(match.getFechaMatch())
                .build();
    }
}