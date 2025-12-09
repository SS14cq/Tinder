package udistrital.avanzada.tinderBackend.Matching.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

/** DTO de entrada para registrar un swipe (like/dislike/superlike). */
@Getter
@Setter
public class RelacionRequestDto {

    @NotNull
    private Long usuarioOrigenId;

    @NotNull
    private Long usuarioDestinoId;

    /** LIKE, DISLIKE o SUPERLIKE. MATCH lo genera el sistema. */
    @NotBlank
    @Pattern(regexp = "LIKE|DISLIKE|SUPERLIKE", message = "tipo debe ser LIKE, DISLIKE o SUPERLIKE")
    private String tipo;
}
