/**
 * profile.js - Gestión de Perfiles y Preferencias
 * Proyecto: Tinder Frontend
 * Universidad Distrital Francisco José de Caldas
 * Programación Avanzada - Examen Final
 */

/**
 * Clase para manejar perfiles y preferencias
 */
class ProfileService {
    constructor() {
        this.API_URL = 'http://localhost:8080/api';
    }

    /**
     * Obtener perfiles recomendados
     * @param {number} userId - ID del usuario
     * @returns {Promise<Array>} Lista de perfiles
     */
    async getRecommendedProfiles(userId) {
        try {
            const response = await fetch(`${this.API_URL}/perfiles/recomendados/${userId}`);
            
            if (!response.ok) {
                throw new Error('Error al cargar perfiles');
            }
            
            return await response.json();
        } catch (error) {
            console.error('Error en getRecommendedProfiles:', error);
            throw error;
        }
    }

    /**
     * Obtener perfil por ID
     * @param {number} profileId - ID del perfil
     * @returns {Promise<Object>} Datos del perfil
     */
    async getProfileById(profileId) {
        try {
            const response = await fetch(`${this.API_URL}/perfiles/${profileId}`);
            
            if (!response.ok) {
                throw new Error('Error al obtener perfil');
            }
            
            return await response.json();
        } catch (error) {
            console.error('Error en getProfileById:', error);
            throw error;
        }
    }

    /**
     * Actualizar perfil
     * @param {number} profileId - ID del perfil
     * @param {Object} profileData - Datos del perfil
     * @returns {Promise<Object>} Perfil actualizado
     */
    async updateProfile(profileId, profileData) {
        try {
            const response = await fetch(`${this.API_URL}/perfiles/${profileId}`, {
                method: 'PUT',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(profileData)
            });

            if (!response.ok) {
                throw new Error('Error al actualizar perfil');
            }

            return await response.json();
        } catch (error) {
            console.error('Error en updateProfile:', error);
            throw error;
        }
    }

    /**
     * Crear preferencias del usuario
     * @param {Object} preferencesData - Datos de preferencias
     * @returns {Promise<Object>}
     */
    async createPreferences(preferencesData) {
        try {
            const response = await fetch(`${this.API_URL}/preferencias`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(preferencesData)
            });

            if (!response.ok) {
                throw new Error('Error al crear preferencias');
            }

            return await response.json();
        } catch (error) {
            console.error('Error en createPreferences:', error);
            throw error;
        }
    }

    /**
     * Obtener preferencias del usuario
     * @param {number} userId - ID del usuario
     * @returns {Promise<Object>} Preferencias
     */
    async getPreferences(userId) {
        try {
            const response = await fetch(`${this.API_URL}/preferencias/usuario/${userId}`);
            
            if (!response.ok) {
                throw new Error('Error al obtener preferencias');
            }
            
            return await response.json();
        } catch (error) {
            console.error('Error en getPreferences:', error);
            // Retornar preferencias por defecto si falla
            return {
                interesMostrar: 'TODOS',
                edadMin: 18,
                edadMax: 50,
                distanciaMaxima: 50
            };
        }
    }

    /**
     * Actualizar preferencias
     * @param {number} preferencesId - ID de las preferencias
     * @param {Object} preferencesData - Datos actualizados
     * @returns {Promise<Object>}
     */
    async updatePreferences(preferencesId, preferencesData) {
        try {
            const response = await fetch(`${this.API_URL}/preferencias/${preferencesId}`, {
                method: 'PUT',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(preferencesData)
            });

            if (!response.ok) {
                throw new Error('Error al actualizar preferencias');
            }

            return await response.json();
        } catch (error) {
            console.error('Error en updatePreferences:', error);
            throw error;
        }
    }

    /**
     * Obtener fotos del usuario
     * @param {number} userId - ID del usuario
     * @returns {Promise<Array>} Lista de fotos
     */
    async getUserPhotos(userId) {
        try {
            const response = await fetch(`${this.API_URL}/fotos/usuario/${userId}`);
            
            if (!response.ok) {
                return [];
            }
            
            return await response.json();
        } catch (error) {
            console.error('Error en getUserPhotos:', error);
            return [];
        }
    }

    /**
     * Subir foto
     * @param {File} file - Archivo de imagen
     * @param {number} userId - ID del usuario
     * @param {boolean} esPrincipal - Si es foto principal
     * @returns {Promise<Object>} Datos de la foto
     */
    async uploadPhoto(file, userId, esPrincipal = false) {
        try {
            const formData = new FormData();
            formData.append('foto', file);
            formData.append('usuarioId', userId);
            formData.append('esPrincipal', esPrincipal);

            const response = await fetch(`${this.API_URL}/fotos/upload`, {
                method: 'POST',
                body: formData
            });

            if (!response.ok) {
                throw new Error('Error al subir foto');
            }

            return await response.json();
        } catch (error) {
            console.error('Error en uploadPhoto:', error);
            throw error;
        }
    }

    /**
     * Eliminar foto
     * @param {number} photoId - ID de la foto
     * @returns {Promise<boolean>}
     */
    async deletePhoto(photoId) {
        try {
            const response = await fetch(`${this.API_URL}/fotos/${photoId}`, {
                method: 'DELETE'
            });

            return response.ok;
        } catch (error) {
            console.error('Error en deletePhoto:', error);
            throw error;
        }
    }

    /**
     * Establecer foto como principal
     * @param {number} photoId - ID de la foto
     * @returns {Promise<Object>}
     */
    async setMainPhoto(photoId) {
        try {
            const response = await fetch(`${this.API_URL}/fotos/${photoId}/principal`, {
                method: 'PUT',
                headers: {
                    'Content-Type': 'application/json',
                }
            });

            if (!response.ok) {
                throw new Error('Error al establecer foto principal');
            }

            return await response.json();
        } catch (error) {
            console.error('Error en setMainPhoto:', error);
            throw error;
        }
    }

    /**
     * Validar archivo de imagen
     * @param {File} file - Archivo a validar
     * @returns {Object} Resultado de la validación
     */
    validateImageFile(file) {
        const maxSize = 5 * 1024 * 1024; // 5MB
        const allowedTypes = ['image/jpeg', 'image/jpg', 'image/png', 'image/gif'];

        if (!file) {
            return { valid: false, message: 'No se seleccionó ningún archivo' };
        }

        if (!allowedTypes.includes(file.type)) {
            return { valid: false, message: 'Tipo de archivo no permitido. Usa JPG, PNG o GIF' };
        }

        if (file.size > maxSize) {
            return { valid: false, message: 'El archivo es demasiado grande. Máximo 5MB' };
        }

        return { valid: true, message: 'Archivo válido' };
    }

    /**
     * Obtener URL de avatar por defecto
     * @param {string} name - Nombre del usuario
     * @param {number} size - Tamaño del avatar
     * @returns {string} URL del avatar
     */
    getDefaultAvatar(name, size = 300) {
        return `https://ui-avatars.com/api/?name=${encodeURIComponent(name)}&size=${size}&background=FE3C72&color=fff&bold=true`;
    }

    /**
     * Formatear datos de perfil para mostrar
     * @param {Object} profile - Perfil sin formato
     * @returns {Object} Perfil formateado
     */
    formatProfile(profile) {
        return {
            ...profile,
            imageUrl: profile.fotos && profile.fotos.length > 0 
                ? profile.fotos[0].url 
                : this.getDefaultAvatar(profile.nombre),
            edad: this.calculateAge(profile.fechaNacimiento) || profile.edad,
            distance: this.calculateDistance(profile.ubicacion)
        };
    }

    /**
     * Calcular edad desde fecha de nacimiento
     * @param {string} birthDate - Fecha de nacimiento
     * @returns {number} Edad
     */
    calculateAge(birthDate) {
        if (!birthDate) return null;
        
        const today = new Date();
        const birth = new Date(birthDate);
        let age = today.getFullYear() - birth.getFullYear();
        const monthDiff = today.getMonth() - birth.getMonth();
        
        if (monthDiff < 0 || (monthDiff === 0 && today.getDate() < birth.getDate())) {
            age--;
        }
        
        return age;
    }

    /**
     * Calcular distancia (simulado)
     * @param {Object} location - Ubicación
     * @returns {string} Distancia formateada
     */
    calculateDistance(location) {
        // En una implementación real, usarías geolocalización
        const randomDistance = Math.floor(Math.random() * 50) + 1;
        return `${randomDistance} km`;
    }

    /**
     * Verificar compatibilidad entre perfiles
     * @param {Object} profile1 - Primer perfil
     * @param {Object} profile2 - Segundo perfil
     * @returns {number} Porcentaje de compatibilidad (0-100)
     */
    calculateCompatibility(profile1, profile2) {
        let score = 0;
        
        // Compatibilidad por intereses (si los hubiera)
        // score += interestsMatch * 30;
        
        // Compatibilidad por edad
        const ageDiff = Math.abs(profile1.edad - profile2.edad);
        if (ageDiff <= 5) score += 25;
        else if (ageDiff <= 10) score += 15;
        
        // Compatibilidad por ciudad
        if (profile1.ciudad === profile2.ciudad) score += 25;
        
        // Añadir factor aleatorio para variabilidad
        score += Math.random() * 50;
        
        return Math.min(Math.round(score), 100);
    }
}

// Crear instancia global
const profileService = new ProfileService();

// Exportar para uso en otros archivos
if (typeof module !== 'undefined' && module.exports) {
    module.exports = ProfileService;
}