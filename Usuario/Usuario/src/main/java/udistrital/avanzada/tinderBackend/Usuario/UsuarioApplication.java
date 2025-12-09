package udistrital.avanzada.tinderBackend.Usuario;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class UsuarioApplication {

    public static void main(String[] args) {
        SpringApplication.run(UsuarioApplication.class, args);
    }

    /**
     * Configuración global de CORS para permitir que el FrontEnd en
     * http://localhost:8383/TinderFront/index.html consuma los endpoints
     * expuestos bajo /api/**.
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                        .allowedOrigins("http://localhost:8383")
                        .allowedMethods("*")
                        .allowedHeaders("*");
            }
        };
    }
}
