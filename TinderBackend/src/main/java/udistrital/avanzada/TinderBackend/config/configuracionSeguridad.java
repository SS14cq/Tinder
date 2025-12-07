package udistrital.avanzada.TinderBackend.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Clase de configuración relacionada con aspectos de seguridad.
 *
 * @author Sofia
 * @version 1.1
 * @since 6/12/2025
 * 
 * <p>
 * En este proyecto se utiliza únicamente para exponer un {@link PasswordEncoder}
 * que permita almacenar las contraseñas de los usuarios de forma segura
 * mediante el algoritmo BCrypt.
 * </p>
 */
@Configuration
public class configuracionSeguridad {

    /**
     * Define un {@link PasswordEncoder} basado en BCrypt.
     *
     * @return instancia de {@link BCryptPasswordEncoder}.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}