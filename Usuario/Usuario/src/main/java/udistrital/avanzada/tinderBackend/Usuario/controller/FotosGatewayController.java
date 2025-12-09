package udistrital.avanzada.tinderBackend.Usuario.controller;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

/**
 * Gateway que expone los endpoints del microservicio Foto hacia el frontend.
 * Se usa RestTemplate para comunicarse con el microservicio real.
 *
 * Implementado usando el estilo de anotaciones antiguas de Spring:
 *  - @RequestMapping(method = RequestMethod.GET)
 *  - @RequestMapping(method = RequestMethod.POST)
 *  - @RequestMapping(method = RequestMethod.PUT)
 *  - @RequestMapping(method = RequestMethod.DELETE)
 */
@RestController
@RequestMapping("/fotos")
public class FotosGatewayController {

    private final RestTemplate restTemplate;

    /** URL base del microservicio de fotos */
    private static final String FOTO_SERVICE_BASE = "http://localhost:8091/api/fotos";

    public FotosGatewayController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * Obtiene todas las fotos de un usuario.
     * Proxifica: GET http://localhost:8091/api/fotos/usuario/{usuarioId}
     */
    @RequestMapping(
            value = "/usuario/{usuarioId}",
            method = RequestMethod.GET
    )
    public ResponseEntity<?> listarPorUsuario(@PathVariable Long usuarioId) {

        String url = FOTO_SERVICE_BASE + "/usuario/" + usuarioId;
        ResponseEntity<Object> resp = restTemplate.getForEntity(url, Object.class);

        return ResponseEntity.status(resp.getStatusCode()).body(resp.getBody());
    }

    /**
     * Elimina una foto por id.
     * Proxifica: DELETE http://localhost:8091/api/fotos/{id}
     */
    @RequestMapping(
            value = "/{id}",
            method = RequestMethod.DELETE
    )
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        String url = FOTO_SERVICE_BASE + "/" + id;
        restTemplate.delete(url);

        return ResponseEntity.noContent().build();
    }

    /**
     * Marca una foto como principal.
     * Proxifica: PUT http://localhost:8091/api/fotos/{id}/principal
     */
    @RequestMapping(
            value = "/{id}/principal",
            method = RequestMethod.PUT
    )
    public ResponseEntity<?> marcarComoPrincipal(@PathVariable Long id) {

        String url = FOTO_SERVICE_BASE + "/" + id + "/principal";

        ResponseEntity<Object> resp = restTemplate.exchange(
                url,
                HttpMethod.PUT,
                HttpEntity.EMPTY,
                Object.class
        );

        return ResponseEntity.status(resp.getStatusCode()).body(resp.getBody());
    }

    /**
     * Sube una foto usando multipart/form-data.
     * Proxifica: POST http://localhost:8091/api/fotos/upload
     *
     * Este endpoint recibe un archivo y parámetros adicionales,
     * los transforma a multipart y los envía al microservicio Foto.
     */
    @RequestMapping(
            value = "/upload",
            method = RequestMethod.POST,
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<?> uploadFoto(
            @RequestParam("foto") MultipartFile archivo,
            @RequestParam("usuarioId") Long usuarioId,
            @RequestParam(value = "esPrincipal", defaultValue = "false") boolean esPrincipal
    ) throws Exception {

        String url = FOTO_SERVICE_BASE + "/upload";

        // Construcción del cuerpo multipart
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();

        Resource fileResource = new ByteArrayResource(archivo.getBytes()) {
            @Override
            public String getFilename() {
                return archivo.getOriginalFilename();
            }
        };

        body.add("foto", fileResource);
        body.add("usuarioId", usuarioId.toString());
        body.add("esPrincipal", String.valueOf(esPrincipal));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        HttpEntity<MultiValueMap<String, Object>> requestEntity =
                new HttpEntity<>(body, headers);

        // Proxifica al microservicio
        ResponseEntity<Object> resp = restTemplate.postForEntity(
                url,
                requestEntity,
                Object.class
        );

        return ResponseEntity.status(resp.getStatusCode()).body(resp.getBody());
    }
}
