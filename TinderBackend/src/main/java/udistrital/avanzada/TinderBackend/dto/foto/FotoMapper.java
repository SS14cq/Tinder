package udistrital.avanzada.TinderBackend.dto.foto;

import udistrital.avanzada.TinderBackend.model.Foto;
import udistrital.avanzada.TinderBackend.dto.foto.FotoResponseDto;



/**
 * 
 * @author Sofia
 * @version 1.0
 * @since 6/12/2025
 * 
 * Clase utilitaria para convertir entidades {@link Foto} a DTOs de respuesta.
 */
public final class FotoMapper {

    /**
     * Constructor privado para evitar instanciación.
     */
    private FotoMapper() {
    }

    /**
     * Convierte una entidad {@link Foto} en un {@link FotoResponseDto}.
     *
     * @param f foto a convertir.
     * @return DTO con la información de la foto.
     */
    public static FotoResponseDto toResponse(Foto f) {
        return FotoResponseDto.builder()
                .id(f.getId())
                .url(f.getUrl())
                .fechaPublicacion(f.getFechaPublicacion())
                .usuarioId(f.getPropietario().getId())
                .usuarioNickname(f.getPropietario().getNickname())
                .build();
    }
}