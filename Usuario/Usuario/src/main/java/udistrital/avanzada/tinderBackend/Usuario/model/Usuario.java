package udistrital.avanzada.tinderBackend.Usuario.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

/**
 * Entidad que representa a un usuario registrado en la red social Tinder UD.
 * <p>
 * Hereda atributos genéricos de {@link Persona} y añade información
 * específica como nickname, contraseña, correo y datos de perfil.
 * </p>
 */
@Getter
@Setter
@Entity
@DiscriminatorValue("USUARIO")
public class Usuario extends Persona {

    /**
     * Alias o identificador público del usuario dentro de la red social.
     */
    @NotBlank
    @Column(name = "nickname", nullable = false, unique = true, length = 40)
    private String nickname;

    /**
     * Contraseña del usuario.
     * La validación garantiza que contenga al menos una mayúscula,
     * una minúscula, un número, un carácter especial y longitud mínima de 8.
     */
    @NotBlank
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&.#_-])[A-Za-z\\d@$!%*?&.#_-]{8,}$",
            message = "La contraseña debe tener al menos 8 caracteres, con mayúscula, minúscula, número y caracter especial"
    )
    @Column(name = "password", nullable = false, length = 120)
    private String password;

    /**
     * Correo electrónico asociado a la cuenta, utilizado para envío de notificaciones.
     */
    @Email
    @NotBlank
    @Column(name = "email", nullable = false, unique = true, length = 150)
    private String email;

    /**
     * Edad declarada por el usuario.
     */
    @Column(name = "edad")
    private Integer edad;

    /**
     * Género del usuario (por ejemplo: M, F, OTRO).
     */
    @Column(name = "genero", length = 10)
    private String genero;

    /**
     * Breve descripción o biografía del usuario.
     */
    @Column(name = "descripcion", length = 500)
    private String descripcion;

    /**
     * Preferencias de edad mínima para búsqueda.
     */
    @Column(name = "pref_edad_min")
    private Integer prefEdadMin;

    /**
     * Preferencias de edad máxima para búsqueda.
     */
    @Column(name = "pref_edad_max")
    private Integer prefEdadMax;

    /**
     * Género preferido para las sugerencias.
     */
    @Column(name = "pref_genero", length = 10)
    private String prefGenero;

    /**
     * Distancia máxima de búsqueda (en kilómetros).
     */
    @Column(name = "pref_distancia_km")
    private Integer prefDistanciaKm;

    /**
     * Indica si la cuenta está activa o dada de baja.
     */
    @Column(name = "activo", nullable = false)
    private Boolean activo = Boolean.TRUE;
}
