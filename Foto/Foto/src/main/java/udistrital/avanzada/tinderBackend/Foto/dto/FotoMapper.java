package udistrital.avanzada.tinderBackend.Foto.dto;

import udistrital.avanzada.tinderBackend.Foto.model.Foto;

/** Utilidad para convertir entre entidad Foto y sus DTOs. */
public final class FotoMapper {

    private FotoMapper() {
    }

    public static Foto toEntity(FotoRequestDto dto) {
        Foto f = new Foto();
        f.setUsuarioId(dto.getUsuarioId());
        f.setUrl(dto.getUrl());
        f.setDescripcion(dto.getDescripcion());
        // fechaPublicacion se setea por defecto en la entidad
        return f;
    }

    public static FotoResponseDto toResponse(Foto f) {
        return FotoResponseDto.builder()
                .id(f.getId())
                .usuarioId(f.getUsuarioId())
                .url(f.getUrl())
                .descripcion(f.getDescripcion())
                .fechaPublicacion(f.getFechaPublicacion())
                .build();
    }
}
