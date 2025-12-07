package udistrital.avanzada.TinderBackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Punto de entrada de la aplicación Spring Boot para la red social Tinder UD.
 * 
 * @author Sofia
 * @version 1.1
 * @since 6/12/2025
 *
 * <p>
 * Esta clase inicializa el contexto de Spring y levanta los microservicios
 * REST que permiten gestionar usuarios, fotos y matches.
 * Además, define una configuración global de CORS que permite que
 * un proyecto FrontEnd externo consuma los endpoints expuestos bajo /api/**.
 * </p>
 */
@SpringBootApplication
public class TinderBackendApplication {

    /**
     * Método principal de la aplicación.
     *
     * @param args argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        SpringApplication.run(TinderBackendApplication.class, args);
    }

    /**
     * Configuración global de CORS para permitir el acceso al backend
     * desde otros dominios o puertos.
     *
     * <p>
     * Este bean resuelve los problemas de las políticas CORS en los navegadores
     * cuando el FrontEnd y el BackEnd se encuentran en dominios o puertos distintos.
     * En este caso se permite que el proyecto HTML que corre en
     * {@code http://localhost:8383} consuma todos los servicios expuestos bajo
     * la ruta {@code /api/**}.
     * </p>
     *
     * @return implementación de {@link WebMvcConfigurer} con la configuración CORS.
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            /**
             * Registra los mapeos de CORS que serán aplicados a las rutas del backend.
             *
             * @param registry registro donde se configuran los orígenes, métodos y headers permitidos.
             */
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                /*
                 * La ruta /api/** indica que se permitirá el acceso a todos los endpoints
                 * cuyo path comience por /api/.
                 *
                 * allowedOrigins("http://localhost:8383") define el origen permitido,
                 * que corresponde al proyecto FrontEnd (por ejemplo, un proyecto HTML
                 * servido por un servidor web o un IDE en ese puerto).
                 *
                 * allowedMethods("*") y allowedHeaders("*") permiten todos los métodos
                 * HTTP (GET, POST, PUT, DELETE, etc.) y todos los headers necesarios.
                 *
                 * Si el BackEnd estuviera en el mismo dominio y puerto del FrontEnd,
                 * este método no sería necesario o se podría usar el mismo origen.
                 */
                registry.addMapping("/api/**")
                        .allowedOrigins("http://localhost:8383")
                        .allowedMethods("*")
                        .allowedHeaders("*");
            }
        };
    }
}