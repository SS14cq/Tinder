package udistrital.avanzada.tinderBackend.Foto.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

/** DTO de entrada para crear/actualizar una foto. */
@Getter
@Setter
public class FotoRequestDto {

    @NotNull
    private Long usuarioId;

    @NotBlank
    private String url;

    private String descripcion;
}
