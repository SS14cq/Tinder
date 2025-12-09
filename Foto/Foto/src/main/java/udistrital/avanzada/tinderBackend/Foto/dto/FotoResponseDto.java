package udistrital.avanzada.tinderBackend.Foto.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

/** DTO de salida para exponer datos de foto hacia el FrontEnd. */
@Getter
@Builder
public class FotoResponseDto {

    private Long id;
    private Long usuarioId;
    private String url;
    private String descripcion;
    private LocalDateTime fechaPublicacion;
}
