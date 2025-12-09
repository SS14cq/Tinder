package udistrital.avanzada.tinderBackend.Foto.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import udistrital.avanzada.tinderBackend.Foto.dto.FotoMapper;
import udistrital.avanzada.tinderBackend.Foto.dto.FotoRequestDto;
import udistrital.avanzada.tinderBackend.Foto.dto.FotoResponseDto;
import udistrital.avanzada.tinderBackend.Foto.model.Foto;
import udistrital.avanzada.tinderBackend.Foto.repository.FotoRepository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementación de la lógica de negocio de fotos.
 */
@Service
public class FotoServiceImpl implements FotoService {

    private final FotoRepository fotoRepository;

    public FotoServiceImpl(FotoRepository fotoRepository) {
        this.fotoRepository = fotoRepository;
    }

    @Override
    @Transactional
    public FotoResponseDto crear(FotoRequestDto request) {
        Foto entidad = FotoMapper.toEntity(request);
        Foto guardada = fotoRepository.save(entidad);
        return FotoMapper.toResponse(guardada);
    }

    @Override
    @Transactional
    public FotoResponseDto subirArchivo(org.springframework.web.multipart.MultipartFile archivo,
                                        Long usuarioId,
                                        boolean esPrincipal) {
        // Versión sencilla: generar una URL a partir del nombre del archivo.
        FotoRequestDto dto = new FotoRequestDto();
        dto.setUsuarioId(usuarioId);
        dto.setUrl("/uploads/" + archivo.getOriginalFilename());
        dto.setDescripcion(archivo.getOriginalFilename());
        // TODO: guardar físicamente el archivo en disco/sistema de archivos si se requiere.
        return crear(dto);
    }

    @Override
    public List<FotoResponseDto> listarPorUsuario(Long usuarioId) {
        return fotoRepository.findByUsuarioId(usuarioId)
                .stream()
                .map(FotoMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public FotoResponseDto actualizar(Long id, FotoRequestDto request) {
        Foto foto = fotoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Foto no encontrada"));

        foto.setUrl(request.getUrl());
        foto.setDescripcion(request.getDescripcion());
        Foto actualizada = fotoRepository.save(foto);
        return FotoMapper.toResponse(actualizada);
    }

    @Override
    @Transactional
    public FotoResponseDto marcarComoPrincipal(Long id) {
        Foto foto = fotoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Foto no encontrada"));
        // Aquí podrías implementar lógica para poner esta foto como principal
        // y desmarcar otras del mismo usuario. Por ahora solo retornamos la foto.
        return FotoMapper.toResponse(foto);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        fotoRepository.deleteById(id);
    }
}
