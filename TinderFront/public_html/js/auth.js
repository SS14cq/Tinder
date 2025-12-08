/**
 * auth.js - Gestión de Autenticación
 * Proyecto: Tinder Frontend
 * Universidad Distrital Francisco José de Caldas
 * Programación Avanzada - Examen Final
 */

/**
 * Clase para manejar la autenticación de usuarios
 */
class AuthService {
    constructor() {
        this.API_URL = 'http://localhost:8080/api';
    }

    /**
     * Iniciar sesión
     * @param {string} nickname - Usuario o email
     * @param {string} password - Contraseña
     * @returns {Promise<Object>} Datos del usuario
     */
    async login(nickname, password) {
        try {
            const response = await fetch(`${this.API_URL}/usuarios/login`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({
                    nickname: nickname.trim(),
                    password: password
                })
            });

            if (!response.ok) {
                const errorData = await response.json();
                throw new Error(errorData.message || 'Error al iniciar sesión');
            }

            const userData = await response.json();
            
            // Guardar datos de sesión
            this.saveSession(userData);
            
            return userData;
        } catch (error) {
            console.error('Error en login:', error);
            throw error;
        }
    }

    /**
     * Registrar nuevo usuario
     * @param {Object} userData - Datos del usuario
     * @param {Object} preferencesData - Preferencias del usuario
     * @returns {Promise<Object>} Datos del usuario creado
     */
    async register(userData, preferencesData) {
        try {
            // Validar datos
            this.validateUserData(userData);
            
            // Registrar usuario
            const userResponse = await fetch(`${this.API_URL}/usuarios/registro`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({
                    ...userData,
                    fechaRegistro: new Date().toISOString()
                })
            });

            if (!userResponse.ok) {
                const errorData = await userResponse.json();
                throw new Error(errorData.message || 'Error al registrar usuario');
            }

            const userResult = await userResponse.json();

            // Guardar preferencias
            if (preferencesData) {
                try {
                    await this.savePreferences(userResult.id, preferencesData);
                } catch (prefError) {
                    console.error('Error al guardar preferencias:', prefError);
                    // Continuar aunque falle guardar preferencias
                }
            }

            return userResult;
        } catch (error) {
            console.error('Error en registro:', error);
            throw error;
        }
    }

    /**
     * Guardar preferencias del usuario
     * @param {number} userId - ID del usuario
     * @param {Object} preferencesData - Datos de preferencias
     */
    async savePreferences(userId, preferencesData) {
        const response = await fetch(`${this.API_URL}/preferencias`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({
                ...preferencesData,
                usuarioId: userId
            })
        });

        if (!response.ok) {
            throw new Error('Error al guardar preferencias');
        }

        return await response.json();
    }

    /**
     * Validar datos del usuario antes de registrar
     * @param {Object} userData - Datos a validar
     */
    validateUserData(userData) {
        // Validar nombre
        if (!userData.nombre || userData.nombre.trim().length < 2) {
            throw new Error('El nombre debe tener al menos 2 caracteres');
        }

        // Validar nickname
        if (!userData.nickname || userData.nickname.trim().length < 3) {
            throw new Error('El usuario debe tener al menos 3 caracteres');
        }

        // Validar email
        const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        if (!emailRegex.test(userData.email)) {
            throw new Error('Email inválido');
        }

        // Validar edad
        if (userData.edad < 18 || userData.edad > 100) {
            throw new Error('Debes ser mayor de 18 años');
        }

        // Validar contraseña
        const passwordRegex = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[!@#$%^&*(),.?":{}|<>])[A-Za-z\d!@#$%^&*(),.?":{}|<>]{8,}$/;
        if (!passwordRegex.test(userData.password)) {
            throw new Error('La contraseña no cumple con los requisitos de seguridad');
        }

        // Validar género
        const validGenders = ['MASCULINO', 'FEMENINO', 'OTRO'];
        if (!validGenders.includes(userData.genero)) {
            throw new Error('Género inválido');
        }

        // Validar ciudad
        if (!userData.ciudad || userData.ciudad.trim().length < 2) {
            throw new Error('La ciudad es requerida');
        }
    }

    /**
     * Guardar datos de sesión en localStorage
     * @param {Object} userData - Datos del usuario
     */
    saveSession(userData) {
        localStorage.setItem('userId', userData.id);
        localStorage.setItem('userNickname', userData.nickname);
        localStorage.setItem('userName', userData.nombre);
        localStorage.setItem('userEmail', userData.email);
        localStorage.setItem('token', userData.token || 'temp-token');
        localStorage.setItem('loginTime', new Date().toISOString());
    }

    /**
     * Obtener usuario actual
     * @returns {Object|null} Datos del usuario actual
     */
    getCurrentUser() {
        const userId = localStorage.getItem('userId');
        if (!userId) return null;

        return {
            id: userId,
            nickname: localStorage.getItem('userNickname'),
            nombre: localStorage.getItem('userName'),
            email: localStorage.getItem('userEmail'),
            token: localStorage.getItem('token')
        };
    }

    /**
     * Verificar si hay sesión activa
     * @returns {boolean}
     */
    isAuthenticated() {
        return localStorage.getItem('userId') !== null;
    }

    /**
     * Cerrar sesión
     */
    logout() {
        // Limpiar localStorage
        localStorage.removeItem('userId');
        localStorage.removeItem('userNickname');
        localStorage.removeItem('userName');
        localStorage.removeItem('userEmail');
        localStorage.removeItem('token');
        localStorage.removeItem('loginTime');
        localStorage.removeItem('userSettings');
        
        // Redirigir al login
        window.location.href = '../index.html';
    }

    /**
     * Verificar autenticación y redirigir si no está autenticado
     */
    requireAuth() {
        if (!this.isAuthenticated()) {
            window.location.href = '../index.html';
        }
    }

    /**
     * Verificar si el token ha expirado (opcional)
     * @returns {boolean}
     */
    isTokenExpired() {
        const loginTime = localStorage.getItem('loginTime');
        if (!loginTime) return true;

        const loginDate = new Date(loginTime);
        const now = new Date();
        const hoursSinceLogin = (now - loginDate) / (1000 * 60 * 60);

        // Token expira después de 24 horas
        return hoursSinceLogin > 24;
    }

    /**
     * Renovar sesión si está por expirar
     */
    async renewSession() {
        if (this.isTokenExpired()) {
            this.logout();
            return false;
        }
        return true;
    }
}

// Crear instancia global
const authService = new AuthService();

// Exportar para uso en otros archivos
if (typeof module !== 'undefined' && module.exports) {
    module.exports = AuthService;
}