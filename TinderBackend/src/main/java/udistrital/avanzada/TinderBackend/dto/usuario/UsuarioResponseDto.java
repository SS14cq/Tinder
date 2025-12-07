package udistrital.avanzada.TinderBackend.dto.usuario;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;

/**
 * 
 * @author Sofia
 * @version 1.0
 * @since 6/12/2025
 * 
 * DTO de salida para exponer datos de usuario hacia el FrontEnd.
 *
 * <p>
 * No incluye la contraseña, ya que no debe exponerse fuera de la capa de dominio.
 * </p>
 */
@Getter
@Builder
public class UsuarioResponseDto {

    /**
     * Identificador único del usuario.
     */
    private Long id;

    /**
     * Nombre del usuario.
     */
    private String nombre;

    /**
     * Ciudad de residencia.
     */
    private String ciudad;

    /**
     * Nickname o alias público.
     */
    private String nickname;

    /**
     * Correo electrónico del usuario.
     */
    private String email;

    /**
     * Edad declarada.
     */
    private Integer edad;

    /**
     * Género declarado.
     */
    private String genero;

    /**
     * Descripción del perfil.
     */
    private String descripcion;

    /**
     * Fecha de registro en la plataforma.
     */
    private LocalDate fechaRegistro;
}