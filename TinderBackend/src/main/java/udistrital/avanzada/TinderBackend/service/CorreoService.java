package udistrital.avanzada.TinderBackend.service;

/**
 * 
 * @author Sofia
 * @version 1.2
 * @since 6/12/2025
 * 
 * Servicio de dominio encargado de la lógica relacionada
 * con el envío de correos electrónicos.
 *
 * <p>
 * En este proyecto se utiliza principalmente para enviar
 * el correo de bienvenida al momento de registrar un usuario.
 * </p>
 */
public interface CorreoService {

    /**
     * Envía un correo de confirmación de registro a un usuario.
     *
     * @param destino  dirección de correo del destinatario.
     * @param nickname alias del usuario registrado.
     */
    void enviarCorreoRegistro(String destino, String nickname);
}