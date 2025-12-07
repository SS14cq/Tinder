package udistrital.avanzada.TinderBackend.model;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

/**
 * 
 * @author Sofia
 * @version 1.2
 * @since 6/12/2025
 * 
 * Clase base abstracta que representa a una persona dentro del sistema.
 *
 * <p>
 * Provee atributos comunes como id, nombre, fecha de registro y ciudad,
 * que pueden ser reutilizados por entidades concretas como Usuario o un futuro Administrador.
 * </p>
 */
@Getter
@Setter
@MappedSuperclass
public abstract class Persona {

    /**
     * Identificador único de la persona en la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;

    /**
     * Nombre completo de la persona.
     */
    @NotBlank
    @Column(nullable = false)
    protected String nombre;

    /**
     * Fecha en la que la persona se registró en la red social.
     */
    @Column(nullable = false)
    protected LocalDate fechaRegistro;

    /**
     * Ciudad o ubicación principal asociada a la persona.
     */
    @NotBlank
    @Column(nullable = false)
    protected String ciudad;
}