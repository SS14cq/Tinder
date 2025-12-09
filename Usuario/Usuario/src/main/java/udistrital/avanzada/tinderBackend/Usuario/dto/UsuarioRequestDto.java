package udistrital.avanzada.tinderBackend.Usuario.dto;



import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

/**
 * 
 * 
 * @author Sofia
 * @version 1.0
 * @since 6/12/2025
 * 
 * DTO de entrada para crear o actualizar un usuario.
 *
 * <p>
 * Se utiliza en los endpoints de registro y actualización de datos.
 * </p>
 */
@Getter
@Setter
public class UsuarioRequestDto {

    /**
     * Nombre completo del usuario.
     */
    @NotBlank
    private String nombre;

    /**
     * Ciudad de residencia del usuario.
     */
    @NotBlank
    private String ciudad;

    /**
     * Alias o identificador público del usuario.
     */
    @NotBlank
    private String nickname;

    /**
     * Correo electrónico asociado a la cuenta.
     */
    @Email
    @NotBlank
    private String email;

    /**
     * Edad del usuario.
     */
    private Integer edad;

    /**
     * Género del usuario.
     */
    private String genero;

    /**
     * Breve descripción o biografía visible en el perfil.
     */
    private String descripcion;

    /**
     * Contraseña en texto plano que será validada y cifrada en el servicio.
     */
    @NotBlank
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^\\w\\s]).{8,}$",
            message = "La contraseña debe tener al menos 8 caracteres, con mayúscula, minúscula, número y caracter especial"
    )
    private String password;
}