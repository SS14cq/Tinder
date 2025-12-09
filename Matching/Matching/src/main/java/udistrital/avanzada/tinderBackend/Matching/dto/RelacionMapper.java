package udistrital.avanzada.tinderBackend.Matching.dto;

import udistrital.avanzada.tinderBackend.Matching.model.Relacion;

/** Mapper entre Relacion y sus DTOs. */
public final class RelacionMapper {

    private RelacionMapper() {
    }

    public static Relacion toEntity(RelacionRequestDto dto) {
        Relacion r = new Relacion();
        r.setUsuarioOrigenId(dto.getUsuarioOrigenId());
        r.setUsuarioDestinoId(dto.getUsuarioDestinoId());
        r.setTipo(dto.getTipo());
        return r;
    }

    public static RelacionResponseDto toResponse(Relacion r) {
        return RelacionResponseDto.builder()
                .id(r.getId())
                .usuarioOrigenId(r.getUsuarioOrigenId())
                .usuarioDestinoId(r.getUsuarioDestinoId())
                .tipo(r.getTipo())
                .fecha(r.getFecha())
                .build();
    }
}
