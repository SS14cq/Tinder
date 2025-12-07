package udistrital.avanzada.TinderBackend.service.impl;


import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import udistrital.avanzada.TinderBackend.dto.match.MatchResponseDto;
import udistrital.avanzada.TinderBackend.dto.match.MatchingMapper;
import udistrital.avanzada.TinderBackend.dto.swipe.SwipeRequestDto;
import udistrital.avanzada.TinderBackend.dto.swipe.SwipeResponseDto;
import udistrital.avanzada.TinderBackend.exception.RecursoNoEncontradoException;
import udistrital.avanzada.TinderBackend.model.Match;
import udistrital.avanzada.TinderBackend.model.Swipe;
import udistrital.avanzada.TinderBackend.model.Usuario;
import udistrital.avanzada.TinderBackend.repository.MatchRepository;
import udistrital.avanzada.TinderBackend.repository.SwipeRepository;
import udistrital.avanzada.TinderBackend.repository.UsuarioRepository;
import udistrital.avanzada.TinderBackend.service.MatchingService;

/**
 * 
 * @author Sofia
 * @version 1.0
 * @since 6/12/2025
 * 
 * Implementación de la lógica de negocio para swipes y matches.
 */
@Service
public class MatchingServiceImpl implements MatchingService {

    private final SwipeRepository swipeRepository;
    private final MatchRepository matchRepository;
    private final UsuarioRepository usuarioRepository;

    /**
     * Crea una nueva instancia del servicio de matching.
     *
     * @param swipeRepository repositorio de swipes.
     * @param matchRepository repositorio de matches.
     * @param usuarioRepository repositorio de usuarios.
     */
    public MatchingServiceImpl(SwipeRepository swipeRepository,
                               MatchRepository matchRepository,
                               UsuarioRepository usuarioRepository) {
        this.swipeRepository = swipeRepository;
        this.matchRepository = matchRepository;
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public SwipeResponseDto registrarSwipe(SwipeRequestDto request) {
        Usuario origen = usuarioRepository.findById(request.getOrigenId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario origen no encontrado"));
        Usuario destino = usuarioRepository.findById(request.getDestinoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario destino no encontrado"));

        Swipe swipe = swipeRepository.findByOrigenAndDestino(origen, destino)
                .orElse(new Swipe());
        swipe.setOrigen(origen);
        swipe.setDestino(destino);
        swipe.setTipo(request.getTipo());
        swipe.setFecha(LocalDateTime.now());
        Swipe guardado = swipeRepository.save(swipe);

        // Si es LIKE o SUPERLIKE, revisar si existe swipe recíproco para crear match
        if (request.getTipo() == Swipe.TipoSwipe.LIKE
                || request.getTipo() == Swipe.TipoSwipe.SUPERLIKE) {
            swipeRepository.findByOrigenAndDestino(destino, origen)
                    .filter(s -> s.getTipo() == Swipe.TipoSwipe.LIKE
                            || s.getTipo() == Swipe.TipoSwipe.SUPERLIKE)
                    .ifPresent(s -> crearMatch(origen, destino));
        }

        return MatchingMapper.toSwipeResponse(guardado);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<MatchResponseDto> listarMatchesDeUsuario(Long usuarioId) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"));

        return matchRepository.findByUsuario1OrUsuario2(usuario, usuario).stream()
                .map(m -> MatchingMapper.toMatchResponseForUsuario(m, usuario))
                .toList();
    }

    /**
     * Crea un nuevo match entre dos usuarios.
     *
     * @param u1 primer usuario.
     * @param u2 segundo usuario.
     * @return entidad {@link Match} persistida.
     */
    @Transactional
    protected Match crearMatch(Usuario u1, Usuario u2) {
        Match match = new Match();
        match.setUsuario1(u1);
        match.setUsuario2(u2);
        match.setFechaMatch(LocalDateTime.now());
        return matchRepository.save(match);
    }
    
    @Override
    public void eliminarMatch(Long matchId) {
        Match match = matchRepository.findById(matchId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Match no encontrado"));

        matchRepository.delete(match);
    }
}