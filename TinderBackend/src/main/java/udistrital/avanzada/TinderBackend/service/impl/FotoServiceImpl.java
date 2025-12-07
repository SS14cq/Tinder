package udistrital.avanzada.TinderBackend.service.impl;


import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import udistrital.avanzada.TinderBackend.dto.foto.FotoMapper;
import udistrital.avanzada.TinderBackend.dto.foto.FotoRequestDto;
import udistrital.avanzada.TinderBackend.dto.foto.FotoResponseDto;
import udistrital.avanzada.TinderBackend.exception.RecursoNoEncontradoException;
import udistrital.avanzada.TinderBackend.model.Foto;
import udistrital.avanzada.TinderBackend.model.Usuario;
import udistrital.avanzada.TinderBackend.repository.FotoRepository;
import udistrital.avanzada.TinderBackend.repository.UsuarioRepository;
import udistrital.avanzada.TinderBackend.service.FotoService;

/**
 * 
 * @author Sofia
 * @version 1.0
 * @since 6/12/2025
 * 
 * Implementación de la lógica de negocio para fotos de usuario.
 */
@Service
public class FotoServiceImpl implements FotoService {

    private final FotoRepository fotoRepository;
    private final UsuarioRepository usuarioRepository;

    /**
     * Crea una instancia de {@link FotoServiceImpl}.
     *
     * @param fotoRepository    repositorio JPA para fotos.
     * @param usuarioRepository repositorio JPA para usuarios.
     */
    public FotoServiceImpl(FotoRepository fotoRepository, UsuarioRepository usuarioRepository) {
        this.fotoRepository = fotoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public FotoResponseDto crear(FotoRequestDto request) {
        Usuario usuario = usuarioRepository.findById(request.getUsuarioId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"));

        Foto foto = new Foto();
        foto.setPropietario(usuario);
        foto.setUrl(request.getUrl());
        foto.setFechaPublicacion(LocalDateTime.now());

        Foto guardada = fotoRepository.save(foto);
        return FotoMapper.toResponse(guardada);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<FotoResponseDto> listarPorUsuario(Long usuarioId) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"));

        return fotoRepository.findByPropietario(usuario).stream()
                .map(FotoMapper::toResponse)
                .toList();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void eliminar(Long fotoId) {
        if (!fotoRepository.existsById(fotoId)) {
            throw new RecursoNoEncontradoException("Foto no encontrada");
        }
        fotoRepository.deleteById(fotoId);
    }

}