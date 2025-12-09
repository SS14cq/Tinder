package udistrital.avanzada.tinderBackend.Usuario.dto;

import udistrital.avanzada.tinderBackend.Usuario.model.Usuario;

/**
 * Clase utilitaria para convertir entre entidades {@link Usuario}
 * y sus correspondientes DTOs de entrada y salida.
 */
public final class UsuarioMapper {

    private UsuarioMapper() {
        // Evita la instanciación
    }

    /**
     * Crea una entidad {@link Usuario} a partir de un DTO de petición.
     *
     * @param dto datos de entrada del usuario.
     * @return instancia de {@link Usuario} sin persistir.
     */
    public static Usuario toEntity(UsuarioRequestDto dto) {
        Usuario u = new Usuario();
        u.setNombre(dto.getNombre());
        u.setCiudad(dto.getCiudad());
        u.setNickname(dto.getNickname());
        u.setEmail(dto.getEmail());
        u.setEdad(dto.getEdad());
        u.setGenero(dto.getGenero());
        u.setDescripcion(dto.getDescripcion());
        // La fecha de unión se establece aquí (formato yyyy-MM-dd)
        u.setFechaUnion(java.time.LocalDate.now().toString());
        // Password viene validado desde el DTO
        u.setPassword(dto.getPassword());
        return u;
    }

    /**
     * Crea un DTO de salida a partir de una entidad {@link Usuario}.
     *
     * @param u entidad persistida.
     * @return DTO listo para ser serializado hacia el cliente.
     */
    public static UsuarioResponseDto toResponse(Usuario u) {
        return UsuarioResponseDto.builder()
                .id(u.getId())
                .nombre(u.getNombre())
                .ciudad(u.getCiudad())
                .nickname(u.getNickname())
                .email(u.getEmail())
                .edad(u.getEdad())
                .genero(u.getGenero())
                .descripcion(u.getDescripcion())
                .fechaUnion(u.getFechaUnion())
                .build();
    }
}
