package udistrital.avanzada.TinderBackend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

/**
 * 
 * @author Sofia
 * @version 1.3
 * @since 6/12/2025
 * 
 * Entidad que representa a un usuario registrado en la red social Tinder UD.
 *
 * <p>
 * Hereda atributos genéricos de {@link Persona} y añade información
 * específica como nickname, contraseña y datos de perfil.
 * </p>
 */
@Getter
@Setter
@Entity
@Table(name = "usuarios")
@Inheritance(strategy = InheritanceType.JOINED)
public class Usuario extends Persona {

    /**
     * Alias o identificador público del usuario dentro de la red social.
     */
    @NotBlank
    @Column(nullable = false, unique = true)
    private String nickname;

    /**
     * Contraseña del usuario, almacenada en la base de datos en formato cifrado.
     *
     * <p>
     * La validación garantiza que contenga al menos una mayúscula,
     * una minúscula, un número, un carácter especial y longitud mínima de 8.
     * </p>
     */
    @NotBlank
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^\\w\\s]).{8,}$",
            message = "La contraseña debe tener al menos 8 caracteres, con mayúscula, minúscula, número y caracter especial"
    )
    @Column(nullable = false)
    private String password;

    /**
     * Correo electrónico asociado a la cuenta, utilizado para envío de notificaciones.
     */
    @Email
    @NotBlank
    @Column(nullable = false, unique = true)
    private String email;

    /**
     * Edad declarada por el usuario.
     */
    @Column
    private Integer edad;

    /**
     * Género del usuario (por ejemplo: M, F, OTRO).
     */
    @Column
    private String genero;

    /**
     * Breve descripción o biografía del usuario.
     */
    @Column(length = 500)
    private String descripcion;
}