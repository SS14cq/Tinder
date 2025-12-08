/**
 * user.js - Gestión de Usuarios
 * Proyecto: Tinder Frontend
 * Universidad Distrital Francisco José de Caldas
 * Programación Avanzada - Examen Final
 */

/**
 * Clase para manejar operaciones de usuarios
 */
class UserService {
    constructor() {
        this.API_URL = 'http://localhost:8080/api';
        this.currentUser = null;
    }

    /**
     * Obtener datos del usuario por ID
     * @param {number} userId - ID del usuario
     * @returns {Promise<Object>} Datos del usuario
     */
    async getUserById(userId) {
        try {
            const response = await fetch(`${this.API_URL}/usuarios/${userId}`);
            
            if (!response.ok) {
                throw new Error('Error al obtener usuario');
            }
            
            this.currentUser = await response.json();
            return this.currentUser;
        } catch (error) {
            console.error('Error en getUserById:', error);
            throw error;
        }
    }

    /**
     * Actualizar datos del usuario
     * @param {number} userId - ID del usuario
     * @param {Object} userData - Datos a actualizar
     * @returns {Promise<Object>} Usuario actualizado
     */
    async updateUser(userId, userData) {
        try {
            const response = await fetch(`${this.API_URL}/usuarios/${userId}`, {
                method: 'PUT',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(userData)
            });

            if (!response.ok) {
                const errorData = await response.json();
                throw new Error(errorData.message || 'Error al actualizar usuario');
            }

            const updatedUser = await response.json();
            
            // Actualizar datos en localStorage si es el usuario actual
            const currentUserId = localStorage.getItem('userId');
            if (currentUserId && currentUserId == userId) {
                localStorage.setItem('userName', updatedUser.nombre);
                localStorage.setItem('userNickname', updatedUser.nickname);
                localStorage.setItem('userEmail', updatedUser.email);
            }

            return updatedUser;
        } catch (error) {
            console.error('Error en updateUser:', error);
            throw error;
        }
    }

    /**
     * Eliminar cuenta de usuario
     * @param {number} userId - ID del usuario
     * @returns {Promise<boolean>}
     */
    async deleteUser(userId) {
        try {
            const response = await fetch(`${this.API_URL}/usuarios/${userId}`, {
                method: 'DELETE'
            });

            if (!response.ok) {
                throw new Error('Error al eliminar usuario');
            }

            // Limpiar localStorage
            localStorage.clear();
            return true;
        } catch (error) {
            console.error('Error en deleteUser:', error);
            throw error;
        }
    }

    /**
     * Cambiar contraseña del usuario
     * @param {number} userId - ID del usuario
     * @param {string} currentPassword - Contraseña actual
     * @param {string} newPassword - Nueva contraseña
     * @returns {Promise<Object>}
     */
    async changePassword(userId, currentPassword, newPassword) {
        try {
            // Validar nueva contraseña
            const passwordRegex = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[!@#$%^&*(),.?":{}|<>])[A-Za-z\d!@#$%^&*(),.?":{}|<>]{8,}$/;
            if (!passwordRegex.test(newPassword)) {
                throw new Error('La nueva contraseña no cumple con los requisitos de seguridad');
            }

            const response = await fetch(`${this.API_URL}/usuarios/${userId}/password`, {
                method: 'PUT',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({
                    currentPassword: currentPassword,
                    newPassword: newPassword
                })
            });

            if (!response.ok) {
                const errorData = await response.json();
                throw new Error(errorData.message || 'Error al cambiar contraseña');
            }

            return await response.json();
        } catch (error) {
            console.error('Error en changePassword:', error);
            throw error;
        }
    }

    /**
     * Actualizar configuraciones del usuario
     * @param {number} userId - ID del usuario
     * @param {Object} settings - Configuraciones
     * @returns {Promise<Object>}
     */
    async updateSettings(userId, settings) {
        try {
            const response = await fetch(`${this.API_URL}/usuarios/${userId}/settings`, {
                method: 'PUT',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(settings)
            });

            if (!response.ok) {
                throw new Error('Error al actualizar configuraciones');
            }

            // Guardar en localStorage
            localStorage.setItem('userSettings', JSON.stringify(settings));

            return await response.json();
        } catch (error) {
            console.error('Error en updateSettings:', error);
            throw error;
        }
    }

    /**
     * Obtener configuraciones del usuario
     * @param {number} userId - ID del usuario
     * @returns {Object} Configuraciones
     */
    getSettings(userId) {
        const settings = localStorage.getItem('userSettings');
        return settings ? JSON.parse(settings) : {
            matches: true,
            promo: false,
            visible: true,
            location: true
        };
    }

    /**
     * Verificar disponibilidad de nickname
     * @param {string} nickname - Nickname a verificar
     * @returns {Promise<boolean>}
     */
    async checkNicknameAvailability(nickname) {
        try {
            const response = await fetch(`${this.API_URL}/usuarios/check-nickname/${nickname}`);
            const data = await response.json();
            return data.available;
        } catch (error) {
            console.error('Error al verificar nickname:', error);
            return false;
        }
    }

    /**
     * Verificar disponibilidad de email
     * @param {string} email - Email a verificar
     * @returns {Promise<boolean>}
     */
    async checkEmailAvailability(email) {
        try {
            const response = await fetch(`${this.API_URL}/usuarios/check-email/${email}`);
            const data = await response.json();
            return data.available;
        } catch (error) {
            console.error('Error al verificar email:', error);
            return false;
        }
    }

    /**
     * Obtener estadísticas del usuario
     * @param {number} userId - ID del usuario
     * @returns {Promise<Object>} Estadísticas
     */
    async getUserStats(userId) {
        try {
            const response = await fetch(`${this.API_URL}/usuarios/${userId}/stats`);
            
            if (!response.ok) {
                throw new Error('Error al obtener estadísticas');
            }
            
            return await response.json();
        } catch (error) {
            console.error('Error en getUserStats:', error);
            return {
                totalMatches: 0,
                totalLikes: 0,
                totalSuperLikes: 0,
                profileViews: 0
            };
        }
    }

    /**
     * Reportar un problema o bug
     * @param {Object} reportData - Datos del reporte
     * @returns {Promise<Object>}
     */
    async reportProblem(reportData) {
        try {
            const response = await fetch(`${this.API_URL}/usuarios/report`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({
                    ...reportData,
                    userId: localStorage.getItem('userId'),
                    timestamp: new Date().toISOString()
                })
            });

            if (!response.ok) {
                throw new Error('Error al enviar reporte');
            }

            return await response.json();
        } catch (error) {
            console.error('Error en reportProblem:', error);
            throw error;
        }
    }

    /**
     * Obtener usuario actual del localStorage
     * @returns {Object|null}
     */
    getCurrentUser() {
        const userId = localStorage.getItem('userId');
        if (!userId) return null;

        return {
            id: userId,
            nickname: localStorage.getItem('userNickname'),
            nombre: localStorage.getItem('userName'),
            email: localStorage.getItem('userEmail')
        };
    }

    /**
     * Actualizar foto de perfil
     * @param {File} file - Archivo de imagen
     * @returns {Promise<string>} URL de la foto
     */
    async updateProfilePhoto(file) {
        try {
            const userId = localStorage.getItem('userId');
            const formData = new FormData();
            formData.append('foto', file);
            formData.append('usuarioId', userId);
            formData.append('esPrincipal', true);

            const response = await fetch(`${this.API_URL}/fotos/upload`, {
                method: 'POST',
                body: formData
            });

            if (!response.ok) {
                throw new Error('Error al subir foto');
            }

            const result = await response.json();
            return result.url;
        } catch (error) {
            console.error('Error en updateProfilePhoto:', error);
            throw error;
        }
    }
}

// Crear instancia global
const userService = new UserService();

// Exportar para uso en otros archivos
if (typeof module !== 'undefined' && module.exports) {
    module.exports = UserService;
}