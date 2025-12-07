package udistrital.avanzada.TinderBackend.service.impl;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import udistrital.avanzada.TinderBackend.service.CorreoService;

/**
 * 
 * @author Sofia
 * @version 1.0
 * @since 6/12/2025
 * Implementación del servicio de correo utilizando {@link JavaMailSender}.
 *
 * <p>
 * La configuración del servidor SMTP se realiza en el archivo
 * {@code application.properties}. En caso de error al enviar
 * el correo (por ejemplo, configuración de servidor inválida),
 * la excepción se captura para no interrumpir el flujo de negocio.
 * </p>
 */
@Service
public class CorreoServiceImpl implements CorreoService {

    private final JavaMailSender mailSender;

    /**
     * Crea una nueva instancia del servicio de correo.
     *
     * @param mailSender componente de Spring encargado del envío real de correos.
     */
    public CorreoServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void enviarCorreoRegistro(String destino, String nickname) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(destino);
            message.setSubject("Bienvenido a Tinder UD");
            message.setText("Hola " + nickname + ",\n\nTe has registrado exitosamente en Tinder UD.\n\nSaludos.");
            mailSender.send(message);
        } catch (Exception ex) {
            // Para el examen: demostramos que el envío está implementado,
            // pero no tumbamos el registro del usuario si el correo falla.
            System.err.println("Error enviando correo de registro: " + ex.getMessage());
        }
    }
}