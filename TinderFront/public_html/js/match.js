/**
 * match.js - Gestión de Swipes y Matches
 * Proyecto: Tinder Frontend
 * Universidad Distrital Francisco José de Caldas
 * Programación Avanzada - Examen Final
 */

/**
 * Clase para manejar swipes y matches
 */
class MatchService {
    constructor() {
        this.API_URL = 'http://localhost:8080/api';
        this.swipeHistory = [];
    }

    /**
     * Registrar un swipe
     * @param {number} usuarioId - ID del usuario que hace swipe
     * @param {number} perfilId - ID del perfil que recibe el swipe
     * @param {string} tipo - Tipo de swipe (LIKE, NOPE, SUPER_LIKE)
     * @returns {Promise<Object>} Resultado del swipe (incluye match si aplica)
     */
    async registerSwipe(usuarioId, perfilId, tipo) {
        try {
            const swipeData = {
                usuarioId: usuarioId,
                perfilId: perfilId,
                tipo: tipo,
                fecha: new Date().toISOString()
            };

            const response = await fetch(`${this.API_URL}/swipes`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(swipeData)
            });

            if (!response.ok) {
                throw new Error('Error al registrar swipe');
            }

            const result = await response.json();
            
            // Agregar al historial
            this.swipeHistory.push({
                perfilId: perfilId,
                tipo: tipo,
                fecha: new Date(),
                result: result
            });

            return result;
        } catch (error) {
            console.error('Error en registerSwipe:', error);
            throw error;
        }
    }

    /**
     * Hacer swipe a la derecha (LIKE)
     * @param {number} usuarioId - ID del usuario
     * @param {number} perfilId - ID del perfil
     * @returns {Promise<Object>}
     */
    async swipeRight(usuarioId, perfilId) {
        return await this.registerSwipe(usuarioId, perfilId, 'LIKE');
    }

    /**
     * Hacer swipe a la izquierda (NOPE)
     * @param {number} usuarioId - ID del usuario
     * @param {number} perfilId - ID del perfil
     * @returns {Promise<Object>}
     */
    async swipeLeft(usuarioId, perfilId) {
        return await this.registerSwipe(usuarioId, perfilId, 'NOPE');
    }

    /**
     * Hacer super like
     * @param {number} usuarioId - ID del usuario
     * @param {number} perfilId - ID del perfil
     * @returns {Promise<Object>}
     */
    async superLike(usuarioId, perfilId) {
        return await this.registerSwipe(usuarioId, perfilId, 'SUPER_LIKE');
    }

    /**
     * Deshacer último swipe
     * @param {number} usuarioId - ID del usuario
     * @returns {Promise<Object>}
     */
    async undoSwipe(usuarioId) {
        try {
            // Verificar si hay historial
            if (this.swipeHistory.length === 0) {
                throw new Error('No hay swipes para deshacer');
            }

            const response = await fetch(`${this.API_URL}/swipes/undo/${usuarioId}`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                }
            });

            if (!response.ok) {
                throw new Error('Error al deshacer swipe');
            }

            // Remover del historial
            const lastSwipe = this.swipeHistory.pop();
            
            return {
                success: true,
                profile: lastSwipe.perfilId
            };
        } catch (error) {
            console.error('Error en undoSwipe:', error);
            throw error;
        }
    }

    /**
     * Obtener todos los matches del usuario
     * @param {number} userId - ID del usuario
     * @returns {Promise<Array>} Lista de matches
     */
    async getMatches(userId) {
        try {
            const response = await fetch(`${this.API_URL}/matches/${userId}`);
            
            if (!response.ok) {
                throw new Error('Error al obtener matches');
            }
            
            return await response.json();
        } catch (error) {
            console.error('Error en getMatches:', error);
            return [];
        }
    }

    /**
     * Eliminar un match
     * @param {number} matchId - ID del match
     * @returns {Promise<boolean>}
     */
    async deleteMatch(matchId) {
        try {
            const response = await fetch(`${this.API_URL}/matches/${matchId}`, {
                method: 'DELETE'
            });

            return response.ok;
        } catch (error) {
            console.error('Error en deleteMatch:', error);
            throw error;
        }
    }

    /**
     * Verificar si existe match entre dos usuarios
     * @param {number} userId - ID del usuario
     * @param {number} perfilId - ID del perfil
     * @returns {Promise<boolean>}
     */
    async checkMatch(userId, perfilId) {
        try {
            const response = await fetch(`${this.API_URL}/matches/check/${userId}/${perfilId}`);
            
            if (!response.ok) {
                return false;
            }
            
            const data = await response.json();
            return data.isMatch;
        } catch (error) {
            console.error('Error en checkMatch:', error);
            return false;
        }
    }

    /**
     * Obtener estadísticas de swipes
     * @param {number} userId - ID del usuario
     * @returns {Promise<Object>} Estadísticas
     */
    async getSwipeStats(userId) {
        try {
            const response = await fetch(`${this.API_URL}/swipes/stats/${userId}`);
            
            if (!response.ok) {
                throw new Error('Error al obtener estadísticas');
            }
            
            return await response.json();
        } catch (error) {
            console.error('Error en getSwipeStats:', error);
            return {
                totalLikes: 0,
                totalNopes: 0,
                totalSuperLikes: 0,
                matchRate: 0
            };
        }
    }

    /**
     * Obtener historial de swipes
     * @param {number} userId - ID del usuario
     * @returns {Promise<Array>} Lista de swipes
     */
    async getSwipeHistory(userId) {
        try {
            const response = await fetch(`${this.API_URL}/swipes/usuario/${userId}`);
            
            if (!response.ok) {
                throw new Error('Error al obtener historial');
            }
            
            return await response.json();
        } catch (error) {
            console.error('Error en getSwipeHistory:', error);
            return [];
        }
    }

    /**
     * Filtrar matches por criterios
     * @param {Array} matches - Lista de matches
     * @param {Object} filters - Filtros a aplicar
     * @returns {Array} Matches filtrados
     */
    filterMatches(matches, filters = {}) {
        let filtered = [...matches];

        // Filtrar por nuevos (últimas 24 horas)
        if (filters.onlyNew) {
            const yesterday = new Date();
            yesterday.setDate(yesterday.getDate() - 1);
            filtered = filtered.filter(match => new Date(match.fechaMatch) > yesterday);
        }

        // Filtrar por ciudad
        if (filters.ciudad) {
            filtered = filtered.filter(match => 
                match.ciudad.toLowerCase().includes(filters.ciudad.toLowerCase())
            );
        }

        // Filtrar por edad
        if (filters.edadMin) {
            filtered = filtered.filter(match => match.edad >= filters.edadMin);
        }
        if (filters.edadMax) {
            filtered = filtered.filter(match => match.edad <= filters.edadMax);
        }

        // Ordenar
        if (filters.sortBy) {
            switch (filters.sortBy) {
                case 'recent':
                    filtered.sort((a, b) => new Date(b.fechaMatch) - new Date(a.fechaMatch));
                    break;
                case 'oldest':
                    filtered.sort((a, b) => new Date(a.fechaMatch) - new Date(b.fechaMatch));
                    break;
                case 'name':
                    filtered.sort((a, b) => a.nombre.localeCompare(b.nombre));
                    break;
            }
        }

        return filtered;
    }

    /**
     * Verificar si un match es nuevo (últimas 24 horas)
     * @param {string} fechaMatch - Fecha del match
     * @returns {boolean}
     */
    isNewMatch(fechaMatch) {
        const matchDate = new Date(fechaMatch);
        const now = new Date();
        const diffHours = (now - matchDate) / (1000 * 60 * 60);
        return diffHours < 24;
    }

    /**
     * Obtener contador de matches nuevos
     * @param {Array} matches - Lista de matches
     * @returns {number} Cantidad de matches nuevos
     */
    getNewMatchesCount(matches) {
        return matches.filter(match => this.isNewMatch(match.fechaMatch)).length;
    }

    /**
     * Agrupar matches por fecha
     * @param {Array} matches - Lista de matches
     * @returns {Object} Matches agrupados
     */
    groupMatchesByDate(matches) {
        const groups = {
            today: [],
            yesterday: [],
            thisWeek: [],
            older: []
        };

        const now = new Date();
        const today = new Date(now.getFullYear(), now.getMonth(), now.getDate());
        const yesterday = new Date(today);
        yesterday.setDate(yesterday.getDate() - 1);
        const weekAgo = new Date(today);
        weekAgo.setDate(weekAgo.getDate() - 7);

        matches.forEach(match => {
            const matchDate = new Date(match.fechaMatch);
            const matchDay = new Date(matchDate.getFullYear(), matchDate.getMonth(), matchDate.getDate());

            if (matchDay.getTime() === today.getTime()) {
                groups.today.push(match);
            } else if (matchDay.getTime() === yesterday.getTime()) {
                groups.yesterday.push(match);
            } else if (matchDay > weekAgo) {
                groups.thisWeek.push(match);
            } else {
                groups.older.push(match);
            }
        });

        return groups;
    }

    /**
     * Calcular tasa de match
     * @param {Object} stats - Estadísticas de swipes
     * @returns {number} Porcentaje de match
     */
    calculateMatchRate(stats) {
        const totalSwipes = (stats.totalLikes || 0) + (stats.totalSuperLikes || 0);
        const totalMatches = stats.totalMatches || 0;
        
        if (totalSwipes === 0) return 0;
        
        return Math.round((totalMatches / totalSwipes) * 100);
    }

    /**
     * Limpiar historial de swipes en memoria
     */
    clearSwipeHistory() {
        this.swipeHistory = [];
    }

    /**
     * Obtener último swipe del historial
     * @returns {Object|null}
     */
    getLastSwipe() {
        return this.swipeHistory.length > 0 
            ? this.swipeHistory[this.swipeHistory.length - 1] 
            : null;
    }
}

// Crear instancia global
const matchService = new MatchService();

// Exportar para uso en otros archivos
if (typeof module !== 'undefined' && module.exports) {
    module.exports = MatchService;
}