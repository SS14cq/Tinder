package udistrital.avanzada.TinderBackend.dto.usuario;


import java.time.LocalDate;
import udistrital.avanzada.TinderBackend.model.Usuario;
import udistrital.avanzada.TinderBackend.dto.usuario.UsuarioRequestDto;
import udistrital.avanzada.TinderBackend.dto.usuario.UsuarioResponseDto;

/**
 * 
 * @author Sofia
 * @version 1.1
 * @since 6/12/2025
 * 
 * Clase utilitaria para convertir entre entidades {@link Usuario}
 * y sus correspondientes DTOs.
 */
public final class UsuarioMapper {

    /**
     * Constructor privado para evitar instanciación.
     */
    private UsuarioMapper() {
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
        u.setFechaRegistro(LocalDate.now());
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
                .fechaRegistro(u.getFechaRegistro())
                .build();
    }
}