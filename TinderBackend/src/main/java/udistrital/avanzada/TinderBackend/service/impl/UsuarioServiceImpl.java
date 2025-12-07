package udistrital.avanzada.TinderBackend.service.impl;

import jakarta.transaction.Transactional;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import udistrital.avanzada.TinderBackend.dto.usuario.UsuarioMapper;
import udistrital.avanzada.TinderBackend.dto.usuario.UsuarioRequestDto;
import udistrital.avanzada.TinderBackend.dto.usuario.UsuarioResponseDto;
import udistrital.avanzada.TinderBackend.exception.RecursoNoEncontradoException;
import udistrital.avanzada.TinderBackend.model.Usuario;
import udistrital.avanzada.TinderBackend.repository.UsuarioRepository;
import udistrital.avanzada.TinderBackend.service.CorreoService;
import udistrital.avanzada.TinderBackend.service.UsuarioService;

/**
 * @author Sofia
 * @version 1.0
 * @since 6/12/2025
 * 
 * Implementación del servicio {@link UsuarioService}.
 *
 * <p>
 * Esta clase contiene la lógica de negocio relacionada con la gestión
 * de usuarios, incluyendo registro, consulta, actualización y eliminación.
 * </p>
 *
 * <p>
 * Cumple el principio DIP al depender de la abstracción {@link PasswordEncoder}
 * para el cifrado de contraseñas y de la abstracción {@link CorreoService}
 * para el envío de correos electrónicos.
 * </p>
 */
@Service
public class UsuarioServiceImpl implements UsuarioService {

    /** Repositorio JPA encargado del acceso a datos de usuarios. */
    private final UsuarioRepository usuarioRepository;

    /** Servicio encargado de enviar correos electrónicos. */
    private final CorreoService correoService;

    /** Componente encargado del cifrado de contraseñas. */
    private final PasswordEncoder passwordEncoder;

    /**
     * Crea una instancia del servicio de usuarios.
     *
     * @param usuarioRepository repositorio para operaciones CRUD.
     * @param correoService servicio para envío de correos.
     * @param passwordEncoder codificador de contraseñas inyectado por Spring.
     */
    public UsuarioServiceImpl(UsuarioRepository usuarioRepository,
                              CorreoService correoService,
                              PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.correoService = correoService;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Registra un nuevo usuario en el sistema.
     *
     * <p>
     * Convierte el DTO de solicitud en una entidad, cifra la contraseña
     * y guarda el usuario en la base de datos. Finalmente envía un correo
     * de bienvenida (si el envío falla, el error es manejado dentro de
     * {@link CorreoService} para no interrumpir el flujo).
     * </p>
     *
     * @param request datos del usuario a registrar.
     * @return DTO con los datos públicos del usuario registrado.
     */
    @Override
    @Transactional
    public UsuarioResponseDto registrar(UsuarioRequestDto request) {
        Usuario usuario = UsuarioMapper.toEntity(request);
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));

        Usuario guardado = usuarioRepository.save(usuario);

        // Enviar correo de registro (errores manejados dentro de CorreoServiceImpl)
        correoService.enviarCorreoRegistro(guardado.getEmail(), guardado.getNickname());

        return UsuarioMapper.toResponse(guardado);
    }

    /**
     * Obtiene la lista de todos los usuarios registrados.
     *
     * @return lista de {@link UsuarioResponseDto}.
     */
    @Override
    @Transactional(Transactional.TxType.SUPPORTS)
    public List<UsuarioResponseDto> listarTodos() {
        return usuarioRepository.findAll()
                .stream()
                .map(UsuarioMapper::toResponse)
                .toList();
    }

    /**
     * Obtiene un usuario por su identificador único.
     *
     * @param id identificador del usuario.
     * @return DTO con la información pública del usuario.
     * @throws RecursoNoEncontradoException si el usuario no existe.
     */
    @Override
    @Transactional(Transactional.TxType.SUPPORTS)
    public UsuarioResponseDto obtenerPorId(Long id) {
        Usuario u = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"));
        return UsuarioMapper.toResponse(u);
    }

    /**
     * Actualiza la información de un usuario existente.
     *
     * @param id id del usuario a actualizar.
     * @param request datos nuevos del usuario.
     * @return DTO con los datos actualizados.
     * @throws RecursoNoEncontradoException si el usuario no existe.
     */
    @Override
    @Transactional
    public UsuarioResponseDto actualizar(Long id, UsuarioRequestDto request) {
        Usuario u = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"));

        u.setNombre(request.getNombre());
        u.setCiudad(request.getCiudad());
        u.setEdad(request.getEdad());
        u.setGenero(request.getGenero());
        u.setDescripcion(request.getDescripcion());

        Usuario actualizado = usuarioRepository.save(u);

        return UsuarioMapper.toResponse(actualizado);
    }

    /**
     * Elimina un usuario por su ID.
     *
     * @param id identificador del usuario.
     * @throws RecursoNoEncontradoException si el usuario no existe.
     */
    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Usuario no encontrado");
        }
        usuarioRepository.deleteById(id);
    }
}