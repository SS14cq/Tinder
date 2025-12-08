================================================================================
                    TINDER FRONTEND - PROYECTO FINAL
         Universidad Distrital Francisco José de Caldas
              Ingeniería de Sistemas - Programación Avanzada
================================================================================

INTEGRANTES DEL GRUPO:
----------------------
[IMPORTANTE: Reemplaza con los nombres reales de tu grupo]

1. Nombre Completo - Código: XXXXXXXXXX
2. Nombre Completo - Código: XXXXXXXXXX  
3. Nombre Completo - Código: XXXXXXXXXX

================================================================================
ESTRUCTURA DEL PROYECTO
================================================================================

TinderFrontend/
│
├── index.html                  # Página de login/inicio de sesión
│
├── pages/                      # Páginas de la aplicación
│   ├── register.html          # Registro de usuarios (3 pasos)
│   ├── home.html              # Página principal (swipe de perfiles)
│   ├── matches.html           # Lista de matches del usuario
│   ├── profile.html           # Perfil del usuario (editar, fotos)
│   └── settings.html          # Configuración y preferencias
│
├── css/                        # Hojas de estilo (opcional - inline en HTML)
│   ├── styles.css             # Estilos generales
│   ├── login.css              # Estilos del login
│   ├── profile.css            # Estilos del perfil
│   └── cards.css              # Estilos de las cards de swipe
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

✅ AUTENTICACIÓN Y REGISTRO
   - Login con validación de credenciales
   - Registro en 3 pasos (Datos básicos, Ubicación/Contraseña, Preferencias)
   - Validación de contraseña (8+ chars, mayúscula, minúscula, número, especial)
   - Envío de correo de confirmación (backend)
   - Gestión de sesión con localStorage

✅ PÁGINA PRINCIPAL (HOME)
   - Sistema de swipe con drag & drop
   - Visualización de perfiles recomendados
   - Botones de acción (Like, Nope, Super Like, Rewind, Boost)
   - Indicadores visuales de swipe
   - Modal de match
   - Contador de matches

✅ MATCHES
   - Lista de todos los matches del usuario
   - Estadísticas (Total matches, Likes dados, Super Likes)
   - Eliminar matches
   - Indicador de matches nuevos (últimas 24h)
   - Filtrado de matches

✅ PERFIL
   - Visualización de información personal
   - Edición de datos del usuario
   - Gestión de fotos (subir, eliminar, foto principal)
   - Edición de preferencias de búsqueda
   - Cerrar sesión

✅ CONFIGURACIÓN
   - Ajustes de cuenta
   - Cambiar contraseña
   - Preferencias de notificaciones
   - Privacidad y seguridad
   - Ayuda y soporte
   - Eliminar cuenta

✅ DISEÑO Y UX
   - Interfaz similar a Tinder real
   - Diseño responsive (móvil y desktop)
   - Animaciones fluidas
   - Material Icons de Google
   - Navegación intuitiva
   - Feedback visual (mensajes de éxito/error)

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

MATCHES:
  GET    /api/matches/{userId}               # Obtener matches
  DELETE /api/matches/{matchId}              # Eliminar match

FOTOS:
  POST   /api/fotos/upload                   # Subir foto
  GET    /api/fotos/usuario/{userId}         # Obtener fotos del usuario
  DELETE /api/fotos/{fotoId}                 # Eliminar foto

================================================================================
CONFIGURACIÓN DEL BACKEND
================================================================================

URL DEL BACKEND: http://localhost:8080
(Modificar en config.js si es necesario)

CORS:
El backend debe tener configurado CORS para permitir peticiones desde el frontend:

@CrossOrigin(origins = "http://127.0.0.1:5500") // O tu puerto del frontend

================================================================================
CÓMO EJECUTAR EL PROYECTO
================================================================================

REQUISITOS:
-----------
1. Navegador web moderno (Chrome, Firefox, Edge)
2. Backend Spring Boot corriendo en http://localhost:8080
3. Base de datos configurada y corriendo

PASOS:
------
1. Asegúrate de que el backend esté corriendo
2. Abre el proyecto frontend con un servidor local:
   
   OPCIÓN A - Live Server (VSCode):
   - Instala la extensión "Live Server"
   - Click derecho en index.html > "Open with Live Server"
   
   OPCIÓN B - Python:
   - Navega a la carpeta del proyecto
   - Ejecuta: python -m http.server 5500
   - Abre http://localhost:5500 en el navegador
   
   OPCIÓN C - Node.js (http-server):
   - Instala: npm install -g http-server
   - Ejecuta: http-server -p 5500
   - Abre http://localhost:5500 en el navegador

3. La aplicación debería cargar en el navegador
4. Si es primera vez, crea una cuenta en "Crear cuenta nueva"
5. Si ya tienes cuenta, inicia sesión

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

✅ VALIDACIONES:
   - Contraseña: Mínimo 8 caracteres, mayúscula, minúscula, número, especial
   - Email: Formato válido
   - Edad: Mínimo 18 años
   - Campos requeridos en formularios

✅ SEGURIDAD:
   - Validación en frontend y backend
   - Sanitización de inputs
   - Manejo de errores
   - CORS configurado

✅ PERFORMANCE:
   - Carga asíncrona de datos
   - Lazy loading de imágenes
   - Cache de avatares
   - Optimización de peticiones

✅ UX/UI:
   - Diseño responsive
   - Animaciones fluidas
   - Feedback visual
   - Loading indicators
   - Error handling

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
MEJORAS FUTURAS (OPCIONAL)
================================================================================

- [ ] Chat entre matches
- [ ] Notificaciones en tiempo real
- [ ] Geolocalización real
- [ ] Filtros avanzados de búsqueda
- [ ] Sistema de reportes y bloqueos
- [ ] Modo oscuro
- [ ] PWA (Progressive Web App)
- [ ] Integración con redes sociales
- [ ] Verificación de perfil
- [ ] Subscripciones premium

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
NOTAS IMPORTANTES
================================================================================

1. Este proyecto es con fines educativos para el examen final de Programación
   Avanzada.

2. El frontend está diseñado para consumir la API REST del backend desarrollado
   en Spring Boot.

3. Todos los endpoints deben estar correctamente implementados en el backend
   para que el frontend funcione correctamente.

4. Las imágenes de perfil por defecto se generan con UI Avatars API.

5. La validación de contraseña es estricta según los requisitos del proyecto.

6. El envío de correos se maneja en el backend con JavaMailSender.

================================================================================
CONTACTO Y SOPORTE
================================================================================

Para dudas o problemas con el proyecto, contactar a:

[Nombre del líder del grupo]
[Email]
[Código]

================================================================================
                            FIN DEL DOCUMENTO
================================================================================

Última actualización: Diciembre 2024
Versión: 1.0.0