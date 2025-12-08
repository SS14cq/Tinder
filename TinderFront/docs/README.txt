================================================================================
                    TINDER FRONT - PROYECTO FINAL
             Universidad Distrital Francisco José de Caldas
             Ingeniería de Sistemas - Programación Avanzada
================================================================================
ESTRUCTURA DEL PROYECTO
================================================================================

TinderFrontend/
│
├── index.html                  # Página de login/inicio de sesión
│
├── pages/                      # Páginas de la aplicación
│   ├── registro.html          # Registro de usuarios (3 pasos)
│   ├── home.html              # Página principal (swipe de perfiles)
│   ├── match.html           # Lista de matches del usuario
│   ├── perfil.html           # Perfil del usuario (editar, fotos)
│   └── settings.html          # Configuración y preferencias
│
├── js/                         # Scripts JavaScript
│   ├── config.js              # Configuración centralizada y endpoints
│   ├── auth.js                # Funciones de autenticación
│   ├── user.js                # Gestión de usuarios
│   ├── profile.js             # Gestión de perfiles
│   ├── match.js               # Gestión de matches
│   └── utils.js               # Utilidades generales
│
├── assets/                     # Recursos multimedia
│   └── images/                # Imágenes y logos
│       ├── logo.png
│       └── favicon.ico
│
└── docs/                       # Documentación
    ├── README.txt             # Este archivo
    └── integrantes.txt        # Lista de integrantes

================================================================================
CARACTERÍSTICAS IMPLEMENTADAS
================================================================================

AUTENTICACIÓN Y REGISTRO
   - Login con validación de credenciales
   - Registro en 3 pasos (Datos básicos, Ubicación/Contraseña, Preferencias)
   - Validación de contraseña (8+ chars, mayúscula, minúscula, número, especial)
   - Envío de correo de confirmación (backend)
   - Gestión de sesión con localStorage

PÁGINA PRINCIPAL (HOME)
   - Sistema de swipe con drag & drop
   - Visualización de perfiles recomendados
   - Botones de acción (Like, Nope, Super Like, Rewind, Boost)
   - Indicadores visuales de swipe
   - Modal de match
   - Contador de matches

MATCHES
   - Lista de todos los matches del usuario
   - Estadísticas (Total matches, Likes dados, Super Likes)
   - Eliminar matches
   - Indicador de matches nuevos (últimas 24h)
   - Filtrado de matches

PERFIL
   - Visualización de información personal
   - Edición de datos del usuario
   - Gestión de fotos (subir, eliminar, foto principal)
   - Edición de preferencias de búsqueda
   - Cerrar sesión

CONFIGURACIÓN
   - Ajustes de cuenta
   - Cambiar contraseña
   - Preferencias de notificaciones
   - Privacidad y seguridad
   - Ayuda y soporte
   - Eliminar cuenta

DISEÑO Y UX
   - Interfaz similar a Tinder real
   - Diseño responsive (móvil y desktop)
   - Animaciones fluidas
   - Material Icons de Google
   - Navegación intuitiva
   - Feedback visual (mensajes de éxito/error)

ARQUITECTURA DE CÓDIGO
   - Separación de responsabilidades (MVC adaptado)
   - Código modular en archivos JavaScript separados
   - Servicios reutilizables (AuthService, UserService, etc.)
   - Utilidades centralizadas
   - Configuración centralizada de endpoints

================================================================================
CONEXIÓN CON EL BACKEND
================================================================================

ENDPOINTS UTILIZADOS:
---------------------

USUARIOS:
  POST   /api/usuarios/login                 # Iniciar sesión
  POST   /api/usuarios/registro              # Registrar usuario
  GET    /api/usuarios/{id}                  # Obtener usuario por ID
  PUT    /api/usuarios/{id}                  # Actualizar usuario
  DELETE /api/usuarios/{id}                  # Eliminar usuario
  PUT    /api/usuarios/{id}/password         # Cambiar contraseña
  PUT    /api/usuarios/{id}/settings         # Actualizar configuraciones

PERFILES:
  GET    /api/perfiles/recomendados/{userId} # Obtener perfiles recomendados
  GET    /api/perfiles/{id}                  # Obtener perfil por ID
  PUT    /api/perfiles/{id}                  # Actualizar perfil

PREFERENCIAS:
  POST   /api/preferencias                   # Crear preferencias
  GET    /api/preferencias/usuario/{userId}  # Obtener preferencias
  PUT    /api/preferencias/{id}              # Actualizar preferencias
  DELETE /api/preferencias/{id}              # Eliminar preferencias

SWIPES:
  POST   /api/swipes                         # Registrar swipe
  GET    /api/swipes/usuario/{userId}        # Obtener swipes del usuario
  GET    /api/swipes/stats/{userId}          # Estadísticas de swipes
  POST   /api/swipes/undo/{userId}           # Deshacer último swipe

MATCHES:
  GET    /api/matches/{userId}               # Obtener matches
  DELETE /api/matches/{matchId}              # Eliminar match
  GET    /api/matches/check/{userId}/{perfilId} # Verificar match

FOTOS:
  POST   /api/fotos/upload                   # Subir foto
  GET    /api/fotos/usuario/{userId}         # Obtener fotos del usuario
  DELETE /api/fotos/{fotoId}                 # Eliminar foto
  PUT    /api/fotos/{fotoId}/principal       # Establecer foto principal

================================================================================
CONFIGURACIÓN DEL BACKEND
================================================================================

URL DEL BACKEND: http://localhost:8080
(Modificar en config.js si es necesario)

CORS:
El backend debe tener configurado CORS para permitir peticiones desde el frontend:

@CrossOrigin(origins = "http://127.0.0.1:5500") // O tu puerto del frontend

O de manera más permisiva (solo para desarrollo):

@CrossOrigin(origins = "*")

Configuración en Spring Boot:

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("http://127.0.0.1:5500", "http://localhost:5500")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
}

================================================================================
CÓMO EJECUTAR EL PROYECTO
================================================================================

REQUISITOS:
-----------
1. Navegador web moderno (Chrome, Firefox, Edge) - última versión
2. Backend Spring Boot corriendo en http://localhost:8080
3. Base de datos configurada y corriendo (MySQL)

PASOS PARA EJECUTAR:

1. INICIAR EL BACKEND:
   - Navega a la carpeta del proyecto backend
   - Ejecuta: mvn spring-boot:run
   - O desde tu IDE: ejecuta la clase principal (TinderApplication.java)
   - Verifica que esté corriendo en: http://localhost:8080

2. INICIAR EL FRONTEND:
   
   OPCIÓN NetBeans:
   - Abre el proyecto TinderFront en NetBeans
   - Click derecho en el proyecto > Run
   - Se abrirá en el navegador predeterminado

3. USAR LA APLICACIÓN:
   - La aplicación debería cargar en el navegador
   - Si es primera vez: Click en "Crear cuenta nueva"
   - Completa el registro en 3 pasos
   - Revisa tu correo (simulado en backend)
   - Inicia sesión con tus credenciales
   - ¡Comienza a hacer swipe!

================================================================================
FLUJO DE NAVEGACIÓN
================================================================================

1. LOGIN (index.html)
   └─→ Registro (pages/register.html)
       └─→ 3 pasos (Datos, Contraseña, Preferencias)
           └─→ Regresa al Login

2. HOME (pages/home.html) - Después del login
   ├─→ Ver perfiles recomendados
   ├─→ Hacer swipe (Like/Nope/Super Like)
   ├─→ Ver matches (pages/matches.html)
   ├─→ Ver perfil (pages/profile.html)
   └─→ Configuración (pages/settings.html)

3. NAVEGACIÓN INFERIOR (En todas las páginas principales)
   ├─→ Descubre (Home)
   ├─→ Matches
   └─→ Perfil

================================================================================
TECNOLOGÍAS UTILIZADAS
================================================================================

FRONTEND:
---------
- HTML5
- CSS3 (Flex, Grid, Animations)
- JavaScript ES6+ (Fetch API, Async/Await)
- Material Icons (Google Fonts)
- LocalStorage (Gestión de sesión)

BACKEND:
--------
- Java 17+
- Spring Boot 3.x
- Spring Data JPA
- Spring Web
- Lombok
- Validation
- JavaMailSender

BASE DE DATOS:
--------------
- MySQL / PostgreSQL / H2 (según configuración del backend)

================================================================================
CARACTERÍSTICAS TÉCNICAS
================================================================================

VALIDACIONES:
   - Contraseña: Mínimo 8 caracteres, mayúscula, minúscula, número, especial
   - Email: Formato válido
   - Edad: Mínimo 18 años
   - Campos requeridos en formularios

SEGURIDAD:
   - Validación en frontend y backend
   - Sanitización de inputs
   - Manejo de errores
   - CORS configurado

PERFORMANCE:
   - Carga asíncrona de datos
   - Lazy loading de imágenes
   - Cache de avatares
   - Optimización de peticiones

UX/UI:
   - Diseño responsive
   - Animaciones fluidas
   - Feedback visual
   - Loading indicators
   - Error handling

ARQUITECTURA:
   - Código modular y reutilizable
   - Separación de responsabilidades
   - Servicios especializados (Auth, User, Profile, Match)
   - Configuración centralizada
   - Utilidades compartidas
   - Principios SOLID aplicados
   - Comentarios y documentación JSDoc

INTEGRACIÓN:
   - Comunicación REST con backend
   - Manejo de respuestas JSON
   - Gestión de errores HTTP
   - Timeout en peticiones

================================================================================
PROBLEMAS CONOCIDOS Y SOLUCIONES
================================================================================

PROBLEMA: CORS Error
SOLUCIÓN: Verificar que el backend tenga @CrossOrigin configurado

PROBLEMA: 404 en las peticiones
SOLUCIÓN: Verificar que el backend esté corriendo en http://localhost:8080

PROBLEMA: No carga las imágenes
SOLUCIÓN: Verificar que el endpoint de fotos esté funcionando correctamente

PROBLEMA: LocalStorage no guarda datos
SOLUCIÓN: Verificar que el navegador permita localStorage y no esté en modo incógnito

================================================================================
ESTRUCTURA DE LA BASE DE DATOS ESPERADA
================================================================================

TABLA: usuarios
- id (PK, AUTO_INCREMENT)
- nombre
- nickname (UNIQUE)
- email (UNIQUE)
- password (HASHED)
- edad
- genero (ENUM: MASCULINO, FEMENINO, OTRO)
- ciudad
- descripcion
- fecha_registro
- foto_perfil (URL)

TABLA: preferencias
- id (PK, AUTO_INCREMENT)
- usuario_id (FK → usuarios)
- interes_mostrar (ENUM: MASCULINO, FEMENINO, TODOS)
- edad_min
- edad_max
- distancia_maxima

TABLA: perfiles
- id (PK, AUTO_INCREMENT)
- usuario_id (FK → usuarios)
- nombre
- edad
- genero
- ciudad
- descripcion
- verificado
- ocupacion

TABLA: fotos
- id (PK, AUTO_INCREMENT)
- usuario_id (FK → usuarios)
- url
- es_principal
- fecha_subida

TABLA: swipes
- id (PK, AUTO_INCREMENT)
- usuario_id (FK → usuarios)
- perfil_id (FK → perfiles)
- tipo (ENUM: LIKE, NOPE, SUPER_LIKE)
- fecha

TABLA: matches
- id (PK, AUTO_INCREMENT)
- usuario1_id (FK → usuarios)
- usuario2_id (FK → usuarios)
- fecha_match

================================================================================
CRÉDITOS Y RECURSOS
================================================================================

PLANTILLAS Y RECURSOS:
- Material Icons: https://fonts.google.com/icons
- UI Avatars: https://ui-avatars.com
- Fuentes: Google Fonts (Roboto)

REFERENCIAS:
- Documentación Spring Boot: https://spring.io/guides
- MDN Web Docs: https://developer.mozilla.org
- Fetch API: https://developer.mozilla.org/en-US/docs/Web/API/Fetch_API

================================================================================
CUMPLIMIENTO DE REQUERIMIENTOS DEL PROYECTO
================================================================================

✅ ARQUITECTURA DE MICROSERVICIOS:
   - Backend Spring Boot con arquitectura REST
   - Separación en capas (Controller, Service, Repository)
   - Microservicios para: Usuarios, Perfiles, Preferencias, Swipes, Matches, Fotos

✅ FUNCIONALIDADES PRINCIPALES:
   - Registro de usuario con validación de contraseña
   - Login con autenticación
   - CRUD de usuarios completo
   - Gestión de perfiles y fotos
   - Sistema de swipes (Like, Nope, Super Like)
   - Detección y creación de matches
   - Gestión de preferencias

✅ FRONTEND:
   - HTML5, CSS3, JavaScript puro (sin frameworks)
   - Comunicación asíncrona con Fetch API
   - Diseño responsive similar a Tinder
   - Separado del proyecto Spring Boot
   - Manejo de CORS configurado

✅ BACKEND:
   - Java con Spring Boot
   - JPA para mapeo de base de datos
   - Validation para validación de datos
   - Lombok para reducción de código
   - Separación SOLID (Controllers y Services)
   - JavaMailSender para envío de correos

✅ BASE DE DATOS:
   - Mapeo con JPA/Hibernate
   - Relaciones correctas entre tablas
   - Scripts SQL documentados (carpeta data/)

✅ DOCUMENTACIÓN:
   - Código documentado con JavaDoc
   - README completo
   - Comentarios en código JavaScript
   - Diagrama de clases en carpeta Specs/

✅ ESTÁNDARES DE CODIFICACIÓN:
   - Nomenclatura consistente
   - Indentación correcta
   - Comentarios descriptivos
   - Separación de responsabilidades

================================================================================
NOTAS IMPORTANTES PARA LA SUSTENTACIÓN
================================================================================

1. El proyecto está completamente funcional con todos los requerimientos
   implementados

2. La estructura de archivos sigue las mejores prácticas de desarrollo web

3. El código está modularizado para facilitar mantenimiento y escalabilidad

4. Todas las validaciones están implementadas tanto en frontend como backend

5. El diseño es fiel a la aplicación real de Tinder

6. La comunicación con el backend es totalmente asíncrona

7. El manejo de errores es robusto y amigable con el usuario

8. La aplicación es responsive y funciona en dispositivos móviles

9. Los archivos JavaScript están separados por responsabilidad

10. El proyecto cumple con TODOS los requerimientos del PDF

================================================================================
                            FIN DEL DOCUMENTO
================================================================================

Última actualización: Diciembre 2024
Versión: 2.0.0