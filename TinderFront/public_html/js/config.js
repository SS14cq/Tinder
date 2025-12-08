/**
 * Archivo de Configuración Centralizada
 * Proyecto: Tinder Frontend
 * Universidad Distrital Francisco José de Caldas
 * Programación Avanzada - Examen Final
 */

// ============================================
// CONFIGURACIÓN DE LA API
// ============================================

/**
 * URL base de la API del backend
 * Cambiar según el entorno (desarrollo/producción)
 */
const API_CONFIG = {
    // URL base del backend Spring Boot
    BASE_URL: 'http://localhost:8080',
    
    // Timeout para las peticiones (en milisegundos)
    TIMEOUT: 30000,
    
    // Headers por defecto
    HEADERS: {
        'Content-Type': 'application/json',
        'Accept': 'application/json'
    }
};

// ============================================
// ENDPOINTS DE LA API
// ============================================

const API_ENDPOINTS = {
    // Usuarios
    USUARIOS: {
        LOGIN: '/api/usuarios/login',
        REGISTRO: '/api/usuarios/registro',
        GET_BY_ID: (id) => `/api/usuarios/${id}`,
        UPDATE: (id) => `/api/usuarios/${id}`,
        DELETE: (id) => `/api/usuarios/${id}`,
        SETTINGS: (id) => `/api/usuarios/${id}/settings`
    },
    
    // Perfiles
    PERFILES: {
        RECOMENDADOS: (userId) => `/api/perfiles/recomendados/${userId}`,
        GET_BY_ID: (id) => `/api/perfiles/${id}`,
        UPDATE: (id) => `/api/perfiles/${id}`
    },
    
    // Preferencias
    PREFERENCIAS: {
        CREATE: '/api/preferencias',
        GET_BY_USER: (userId) => `/api/preferencias/usuario/${userId}`,
        UPDATE: (id) => `/api/preferencias/${id}`,
        DELETE: (id) => `/api/preferencias/${id}`
    },
    
    // Swipes
    SWIPES: {
        CREATE: '/api/swipes',
        GET_BY_USER: (userId) => `/api/swipes/usuario/${userId}`,
        STATS: (userId) => `/api/swipes/stats/${userId}`,
        UNDO_LAST: (userId) => `/api/swipes/undo/${userId}`
    },
    
    // Matches
    MATCHES: {
        GET_ALL: (userId) => `/api/matches/${userId}`,
        DELETE: (matchId) => `/api/matches/${matchId}`,
        CHECK_MATCH: (userId, perfilId) => `/api/matches/check/${userId}/${perfilId}`
    },
    
    // Fotos
    FOTOS: {
        UPLOAD: '/api/fotos/upload',
        GET_BY_USER: (userId) => `/api/fotos/usuario/${userId}`,
        DELETE: (fotoId) => `/api/fotos/${fotoId}`,
        SET_PRINCIPAL: (fotoId) => `/api/fotos/${fotoId}/principal`
    }
};

// ============================================
// FUNCIONES AUXILIARES PARA FETCH
// ============================================

/**
 * Realizar petición GET a la API
 * @param {string} endpoint - Endpoint de la API
 * @returns {Promise} Promesa con la respuesta
 */
async function apiGet(endpoint) {
    try {
        const response = await fetch(`${API_CONFIG.BASE_URL}${endpoint}`, {
            method: 'GET',
            headers: API_CONFIG.HEADERS
        });
        
        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }
        
        return await response.json();
    } catch (error) {
        console.error('Error en GET:', error);
        throw error;
    }
}

/**
 * Realizar petición POST a la API
 * @param {string} endpoint - Endpoint de la API
 * @param {Object} data - Datos a enviar
 * @returns {Promise} Promesa con la respuesta
 */
async function apiPost(endpoint, data) {
    try {
        const response = await fetch(`${API_CONFIG.BASE_URL}${endpoint}`, {
            method: 'POST',
            headers: API_CONFIG.HEADERS,
            body: JSON.stringify(data)
        });
        
        if (!response.ok) {
            const errorData = await response.json();
            throw new Error(errorData.message || `HTTP error! status: ${response.status}`);
        }
        
        return await response.json();
    } catch (error) {
        console.error('Error en POST:', error);
        throw error;
    }
}

/**
 * Realizar petición PUT a la API
 * @param {string} endpoint - Endpoint de la API
 * @param {Object} data - Datos a actualizar
 * @returns {Promise} Promesa con la respuesta
 */
async function apiPut(endpoint, data) {
    try {
        const response = await fetch(`${API_CONFIG.BASE_URL}${endpoint}`, {
            method: 'PUT',
            headers: API_CONFIG.HEADERS,
            body: JSON.stringify(data)
        });
        
        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }
        
        return await response.json();
    } catch (error) {
        console.error('Error en PUT:', error);
        throw error;
    }
}

/**
 * Realizar petición DELETE a la API
 * @param {string} endpoint - Endpoint de la API
 * @returns {Promise} Promesa con la respuesta
 */
async function apiDelete(endpoint) {
    try {
        const response = await fetch(`${API_CONFIG.BASE_URL}${endpoint}`, {
            method: 'DELETE',
            headers: API_CONFIG.HEADERS
        });
        
        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }
        
        return response.status === 204 ? {} : await response.json();
    } catch (error) {
        console.error('Error en DELETE:', error);
        throw error;
    }
}

// ============================================
// GESTIÓN DE SESIÓN
// ============================================

const SESSION = {
    /**
     * Guardar datos de sesión
     */
    save(userId, nickname, token) {
        localStorage.setItem('userId', userId);
        localStorage.setItem('userNickname', nickname);
        localStorage.setItem('token', token);
    },
    
    /**
     * Obtener usuario actual
     */
    getUserId() {
        return localStorage.getItem('userId');
    },
    
    /**
     * Verificar si hay sesión activa
     */
    isActive() {
        return localStorage.getItem('userId') !== null;
    },
    
    /**
     * Cerrar sesión
     */
    logout() {
        localStorage.clear();
        window.location.href = '../index.html';
    },
    
    /**
     * Verificar autenticación
     */
    requireAuth() {
        if (!this.isActive()) {
            window.location.href = '../index.html';
        }
    }
};

// ============================================
// VALIDACIONES
// ============================================

const VALIDATORS = {
    /**
     * Validar formato de email
     */
    email(email) {
        const regex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        return regex.test(email);
    },
    
    /**
     * Validar contraseña
     * Debe contener: mínimo 8 caracteres, una mayúscula, una minúscula, un número y un carácter especial
     */
    password(password) {
        const regex = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[!@#$%^&*(),.?":{}|<>])[A-Za-z\d!@#$%^&*(),.?":{}|<>]{8,}$/;
        return regex.test(password);
    },
    
    /**
     * Validar nickname (solo letras, números y guión bajo)
     */
    nickname(nickname) {
        const regex = /^[a-zA-Z0-9_]{3,20}$/;
        return regex.test(nickname);
    },
    
    /**
     * Validar edad (mayor de 18)
     */
    age(age) {
        return age >= 18 && age <= 100;
    }
};

// ============================================
// UTILIDADES
// ============================================

const UTILS = {
    /**
     * Mostrar mensaje de error
     */
    showError(message, elementId = 'errorMessage') {
        const errorDiv = document.getElementById(elementId);
        const errorText = document.getElementById('errorText');
        if (errorDiv && errorText) {
            errorText.textContent = message;
            errorDiv.style.display = 'flex';
            setTimeout(() => {
                errorDiv.style.display = 'none';
            }, 5000);
        }
    },
    
    /**
     * Mostrar mensaje de éxito
     */
    showSuccess(message, elementId = 'successMessage') {
        const successDiv = document.getElementById(elementId);
        const successText = document.getElementById('successText');
        if (successDiv && successText) {
            successText.textContent = message;
            successDiv.style.display = 'flex';
            setTimeout(() => {
                successDiv.style.display = 'none';
            }, 3000);
        }
    },
    
    /**
     * Formatear fecha
     */
    formatDate(dateString) {
        const date = new Date(dateString);
        return date.toLocaleDateString('es-CO', {
            year: 'numeric',
            month: 'long',
            day: 'numeric'
        });
    },
    
    /**
     * Calcular diferencia de tiempo
     */
    timeAgo(dateString) {
        const date = new Date(dateString);
        const now = new Date();
        const diffMs = now - date;
        const diffMins = Math.floor(diffMs / 60000);
        const diffHours = Math.floor(diffMs / 3600000);
        const diffDays = Math.floor(diffMs / 86400000);
        
        if (diffMins < 1) return 'Ahora';
        if (diffMins < 60) return `Hace ${diffMins} min`;
        if (diffHours < 24) return `Hace ${diffHours}h`;
        if (diffDays < 7) return `Hace ${diffDays}d`;
        return this.formatDate(dateString);
    },
    
    /**
     * Obtener URL de avatar por defecto
     */
    getDefaultAvatar(name, size = 300) {
        return `https://ui-avatars.com/api/?name=${encodeURIComponent(name)}&size=${size}&background=FE3C72&color=fff`;
    }
};

// ============================================
// CONSTANTES DE LA APLICACIÓN
// ============================================

const APP_CONSTANTS = {
    // Tipos de swipe
    SWIPE_TYPES: {
        LIKE: 'LIKE',
        NOPE: 'NOPE',
        SUPER_LIKE: 'SUPER_LIKE'
    },
    
    // Géneros
    GENDERS: {
        MASCULINO: 'Masculino',
        FEMENINO: 'Femenino',
        OTRO: 'Otro'
    },
    
    // Límites
    LIMITS: {
        MAX_PHOTOS: 6,
        MIN_AGE: 18,
        MAX_AGE: 100,
        MIN_DISTANCE: 1,
        MAX_DISTANCE: 500
    },
    
    // Mensajes
    MESSAGES: {
        LOGIN_SUCCESS: '¡Inicio de sesión exitoso!',
        LOGIN_ERROR: 'Usuario o contraseña incorrectos',
        REGISTER_SUCCESS: '¡Registro exitoso! Revisa tu correo',
        NETWORK_ERROR: 'Error de conexión. Intenta de nuevo',
        PROFILE_UPDATED: 'Perfil actualizado exitosamente',
        PHOTO_UPLOADED: 'Foto subida exitosamente',
        MATCH_FOUND: '¡Es un Match!',
        NO_MORE_PROFILES: 'No hay más perfiles por ahora'
    }
};

// Exportar para uso en otros archivos (si se usa módulos)
// export { API_CONFIG, API_ENDPOINTS, apiGet, apiPost, apiPut, apiDelete, SESSION, VALIDATORS, UTILS, APP_CONSTANTS };