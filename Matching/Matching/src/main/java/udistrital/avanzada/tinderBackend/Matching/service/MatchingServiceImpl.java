package udistrital.avanzada.tinderBackend.Matching.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import udistrital.avanzada.tinderBackend.Matching.dto.RelacionMapper;
import udistrital.avanzada.tinderBackend.Matching.dto.RelacionRequestDto;
import udistrital.avanzada.tinderBackend.Matching.dto.RelacionResponseDto;
import udistrital.avanzada.tinderBackend.Matching.model.Relacion;
import udistrital.avanzada.tinderBackend.Matching.repository.RelacionRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementación de la lógica de negocio para swipes y matches.
 */
@Service
public class MatchingServiceImpl implements MatchingService {

    private final RelacionRepository relacionRepository;

    public MatchingServiceImpl(RelacionRepository relacionRepository) {
        this.relacionRepository = relacionRepository;
    }

    @Override
    @Transactional
    public RelacionResponseDto registrarSwipe(RelacionRequestDto request) {
        Relacion nueva = RelacionMapper.toEntity(request);

        // Si es LIKE o SUPERLIKE, revisamos si ya existe un like en sentido contrario
        if ("LIKE".equalsIgnoreCase(nueva.getTipo()) || "SUPERLIKE".equalsIgnoreCase(nueva.getTipo())) {
            List<String> tiposMutuos = List.of("LIKE", "SUPERLIKE", "MATCH");
            Optional<Relacion> mutuaOpt = relacionRepository
                    .findByUsuarioOrigenIdAndUsuarioDestinoIdAndTipoIn(
                            nueva.getUsuarioDestinoId(),
                            nueva.getUsuarioOrigenId(),
                            tiposMutuos
                    );
            if (mutuaOpt.isPresent()) {
                // Hay like mutuo: ambos pasan a ser MATCH
                Relacion mutua = mutuaOpt.get();
                mutua.setTipo("MATCH");
                nueva.setTipo("MATCH");
                relacionRepository.save(mutua);
            }
        }

        Relacion guardada = relacionRepository.save(nueva);
        return RelacionMapper.toResponse(guardada);
    }

    @Override
    public List<RelacionResponseDto> listarMatches(Long usuarioId) {
        List<Relacion> comoOrigen = relacionRepository.findByUsuarioOrigenIdAndTipo(usuarioId, "MATCH");
        List<Relacion> comoDestino = relacionRepository.findByUsuarioDestinoIdAndTipo(usuarioId, "MATCH");

        List<Relacion> todas = new ArrayList<>();
        todas.addAll(comoOrigen);
        todas.addAll(comoDestino);

        return todas.stream()
                .map(RelacionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void eliminarRelacion(Long idRelacion) {
        relacionRepository.deleteById(idRelacion);
    }
}
