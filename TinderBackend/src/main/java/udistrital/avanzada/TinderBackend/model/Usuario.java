/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package udistrital.avanzada.TinderBackend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author sarit
 */
@Data
@NoArgsConstructor
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "usuarios")
public class Usuario extends Persona {

    @Column(unique = true, nullable = false)
    @NotBlank(message = "El apodo es obligatorio")
    private String apodo;          // nickname del usuario

    @Column(unique = true, nullable = false)
    @Email(message = "Debe ser un correo válido")
    @NotBlank(message = "El correo electrónico es obligatorio")
    private String correo;         // correo del usuario

    @NotBlank(message = "La contraseña es obligatoria")
    private String contraseña;     // password

    private LocalDate fechaRegistro;

    // FOTOS DEL USUARIO
    @OneToMany(mappedBy = "propietario", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Foto> fotos = new HashSet<>();

    // MATCHES DONDE EL USUARIO ES USUARIO1
    @OneToMany(mappedBy = "usuario1")
    private Set<Match> matchesIniciados = new HashSet<>();

    // MATCHES DONDE EL USUARIO ES USUARIO2
    @OneToMany(mappedBy = "usuario2")
    private Set<Match> matchesRecibidos = new HashSet<>();
}