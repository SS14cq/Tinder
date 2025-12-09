package udistrital.avanzada.tinderBackend.Usuario.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

/**
 * Clase base abstracta que representa a una persona dentro del sistema.
 * <p>
 * Se mapea a la tabla <b>persona</b> y permite definir una jerarquía de herencia
 * con entidades concretas como {@link Usuario} o un futuro Administrador.
 * </p>
 */
@Getter
@Setter
@Entity
@Table(name = "persona")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_persona")
public abstract class Persona {

    /**
     * Identificador único de la persona en la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * Nombre completo de la persona.
     */
    @NotBlank
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    /**
     * Fecha en la que la persona se registró en la red social (formato: yyyy-MM-dd).
     */
    @NotBlank
    @Column(name = "fecha_union", nullable = false, length = 10)
    private String fechaUnion;

    /**
     * Ciudad o ubicación principal asociada a la persona.
     */
    @NotBlank
    @Column(name = "ciudad", nullable = false, length = 80)
    private String ciudad;
}
