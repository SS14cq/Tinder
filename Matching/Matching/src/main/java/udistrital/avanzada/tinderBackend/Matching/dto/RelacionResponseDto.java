package udistrital.avanzada.tinderBackend.Matching.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

/** DTO de salida para exponer relaciones/matches. */
@Getter
@Builder
public class RelacionResponseDto {

    private Long id;
    private Long usuarioOrigenId;
    private Long usuarioDestinoId;
    private String tipo;
    private LocalDateTime fecha;
}
