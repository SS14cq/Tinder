/**
 * utils.js - Utilidades Generales
 * Proyecto: Tinder Frontend
 * Universidad Distrital Francisco José de Caldas
 * Programación Avanzada - Examen Final
 */

/**
 * Utilidades para manejo de UI
 */
const UIUtils = {
    /**
     * Mostrar mensaje de error
     * @param {string} message - Mensaje a mostrar
     * @param {string} containerId - ID del contenedor (opcional)
     */
    showError(message, containerId = null) {
        const errorDiv = document.getElementById(containerId || 'errorMessage');
        const errorText = document.getElementById('errorText');
        
        if (errorDiv && errorText) {
            errorText.textContent = message;
            errorDiv.style.display = 'flex';
            
            // Auto-ocultar después de 5 segundos
            setTimeout(() => {
                errorDiv.style.display = 'none';
            }, 5000);
        } else {
            // Fallback a alert si no existe el elemento
            alert(`Error: ${message}`);
        }
    },

    /**
     * Mostrar mensaje de éxito
     * @param {string} message - Mensaje a mostrar
     * @param {string} containerId - ID del contenedor (opcional)
     */
    showSuccess(message, containerId = null) {
        const successDiv = document.getElementById(containerId || 'successMessage');
        const successText = document.getElementById('successText');
        
        if (successDiv && successText) {
            successText.textContent = message;
            successDiv.style.display = 'flex';
            
            // Auto-ocultar después de 3 segundos
            setTimeout(() => {
                successDiv.style.display = 'none';
            }, 3000);
        }
    },

    /**
     * Mostrar indicador de carga
     * @param {boolean} show - Mostrar u ocultar
     * @param {string} containerId - ID del contenedor
     */
    showLoading(show, containerId = 'loadingContainer') {
        const loadingDiv = document.getElementById(containerId);
        if (loadingDiv) {
            loadingDiv.style.display = show ? 'block' : 'none';
        }
    },

    /**
     * Deshabilitar/Habilitar botón con loading
     * @param {HTMLElement} button - Botón a modificar
     * @param {boolean} loading - Estado de loading
     * @param {string} loadingText - Texto durante loading
     */
    toggleButtonLoading(button, loading, loadingText = 'Cargando...') {
        if (!button) return;

        if (loading) {
            button.disabled = true;
            button.dataset.originalText = button.textContent;
            button.innerHTML = `<span class="spinner"></span> ${loadingText}`;
        } else {
            button.disabled = false;
            button.textContent = button.dataset.originalText || button.textContent;
        }
    },

    /**
     * Crear elemento con clases y atributos
     * @param {string} tag - Tag del elemento
     * @param {Object} options - Opciones del elemento
     * @returns {HTMLElement}
     */
    createElement(tag, options = {}) {
        const element = document.createElement(tag);
        
        if (options.className) {
            element.className = options.className;
        }
        
        if (options.id) {
            element.id = options.id;
        }
        
        if (options.textContent) {
            element.textContent = options.textContent;
        }
        
        if (options.innerHTML) {
            element.innerHTML = options.innerHTML;
        }
        
        if (options.attributes) {
            Object.entries(options.attributes).forEach(([key, value]) => {
                element.setAttribute(key, value);
            });
        }
        
        if (options.styles) {
            Object.assign(element.style, options.styles);
        }
        
        return element;
    },

    /**
     * Confirmar acción con modal
     * @param {string} message - Mensaje de confirmación
     * @param {Function} onConfirm - Callback si confirma
     * @param {Function} onCancel - Callback si cancela
     */
    confirm(message, onConfirm, onCancel) {
        if (confirm(message)) {
            if (onConfirm) onConfirm();
        } else {
            if (onCancel) onCancel();
        }
    },

    /**
     * Scroll suave a un elemento
     * @param {string} elementId - ID del elemento
     */
    smoothScrollTo(elementId) {
        const element = document.getElementById(elementId);
        if (element) {
            element.scrollIntoView({ behavior: 'smooth', block: 'start' });
        }
    }
};

/**
 * Utilidades para validación
 */
const ValidationUtils = {
    /**
     * Validar email
     * @param {string} email - Email a validar
     * @returns {boolean}
     */
    isValidEmail(email) {
        const regex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        return regex.test(email);
    },

    /**
     * Validar contraseña
     * @param {string} password - Contraseña a validar
     * @returns {Object} Resultado de validación
     */
    validatePassword(password) {
        const result = {
            valid: true,
            errors: []
        };

        if (password.length < 8) {
            result.valid = false;
            result.errors.push('Debe tener al menos 8 caracteres');
        }

        if (!/[A-Z]/.test(password)) {
            result.valid = false;
            result.errors.push('Debe tener al menos una mayúscula');
        }

        if (!/[a-z]/.test(password)) {
            result.valid = false;
            result.errors.push('Debe tener al menos una minúscula');
        }

        if (!/\d/.test(password)) {
            result.valid = false;
            result.errors.push('Debe tener al menos un número');
        }

        if (!/[!@#$%^&*(),.?":{}|<>]/.test(password)) {
            result.valid = false;
            result.errors.push('Debe tener al menos un carácter especial');
        }

        return result;
    },

    /**
     * Validar edad
     * @param {number} age - Edad a validar
     * @returns {boolean}
     */
    isValidAge(age) {
        return age >= 18 && age <= 100;
    },

    /**
     * Validar nickname
     * @param {string} nickname - Nickname a validar
     * @returns {boolean}
     */
    isValidNickname(nickname) {
        const regex = /^[a-zA-Z0-9_]{3,20}$/;
        return regex.test(nickname);
    },

    /**
     * Validar campos requeridos de un formulario
     * @param {HTMLFormElement} form - Formulario a validar
     * @returns {Object} Resultado de validación
     */
    validateForm(form) {
        const result = {
            valid: true,
            errors: []
        };

        const requiredFields = form.querySelectorAll('[required]');
        requiredFields.forEach(field => {
            if (!field.value.trim()) {
                result.valid = false;
                result.errors.push(`El campo ${field.name || field.id} es requerido`);
            }
        });

        return result;
    }
};

/**
 * Utilidades para formateo de datos
 */
const FormatUtils = {
    /**
     * Formatear fecha
     * @param {string|Date} date - Fecha a formatear
     * @param {string} format - Formato (short, long, time)
     * @returns {string}
     */
    formatDate(date, format = 'short') {
        const d = new Date(date);
        
        const options = {
            short: { year: 'numeric', month: 'numeric', day: 'numeric' },
            long: { year: 'numeric', month: 'long', day: 'numeric' },
            time: { hour: '2-digit', minute: '2-digit' },
            full: { 
                year: 'numeric', 
                month: 'long', 
                day: 'numeric',
                hour: '2-digit',
                minute: '2-digit'
            }
        };

        return d.toLocaleDateString('es-CO', options[format] || options.short);
    },

    /**
     * Calcular tiempo transcurrido
     * @param {string|Date} date - Fecha
     * @returns {string}
     */
    timeAgo(date) {
        const d = new Date(date);
        const now = new Date();
        const diffMs = now - d;
        const diffSecs = Math.floor(diffMs / 1000);
        const diffMins = Math.floor(diffSecs / 60);
        const diffHours = Math.floor(diffMins / 60);
        const diffDays = Math.floor(diffHours / 24);

        if (diffSecs < 60) return 'Ahora mismo';
        if (diffMins < 60) return `Hace ${diffMins} min`;
        if (diffHours < 24) return `Hace ${diffHours}h`;
        if (diffDays < 7) return `Hace ${diffDays}d`;
        if (diffDays < 30) return `Hace ${Math.floor(diffDays / 7)} semanas`;
        if (diffDays < 365) return `Hace ${Math.floor(diffDays / 30)} meses`;
        return `Hace ${Math.floor(diffDays / 365)} años`;
    },

    /**
     * Capitalizar primera letra
     * @param {string} str - String a capitalizar
     * @returns {string}
     */
    capitalize(str) {
        if (!str) return '';
        return str.charAt(0).toUpperCase() + str.slice(1).toLowerCase();
    },

    /**
     * Truncar texto
     * @param {string} text - Texto a truncar
     * @param {number} maxLength - Longitud máxima
     * @returns {string}
     */
    truncate(text, maxLength = 100) {
        if (!text || text.length <= maxLength) return text;
        return text.substring(0, maxLength) + '...';
    },

    /**
     * Formatear número con separadores de miles
     * @param {number} num - Número a formatear
     * @returns {string}
     */
    formatNumber(num) {
        return new Intl.NumberFormat('es-CO').format(num);
    },

    /**
     * Convertir género a texto legible
     * @param {string} gender - Género (MASCULINO, FEMENINO, OTRO)
     * @returns {string}
     */
    formatGender(gender) {
        const genders = {
            'MASCULINO': 'Hombre',
            'FEMENINO': 'Mujer',
            'OTRO': 'Otro'
        };
        return genders[gender] || gender;
    }
};

/**
 * Utilidades para almacenamiento local
 */
const StorageUtils = {
    /**
     * Guardar en localStorage
     * @param {string} key - Clave
     * @param {any} value - Valor
     */
    set(key, value) {
        try {
            localStorage.setItem(key, JSON.stringify(value));
            return true;
        } catch (error) {
            console.error('Error al guardar en localStorage:', error);
            return false;
        }
    },

    /**
     * Obtener de localStorage
     * @param {string} key - Clave
     * @param {any} defaultValue - Valor por defecto
     * @returns {any}
     */
    get(key, defaultValue = null) {
        try {
            const item = localStorage.getItem(key);
            return item ? JSON.parse(item) : defaultValue;
        } catch (error) {
            console.error('Error al leer de localStorage:', error);
            return defaultValue;
        }
    },

    /**
     * Eliminar de localStorage
     * @param {string} key - Clave
     */
    remove(key) {
        try {
            localStorage.removeItem(key);
            return true;
        } catch (error) {
            console.error('Error al eliminar de localStorage:', error);
            return false;
        }
    },

    /**
     * Limpiar todo el localStorage
     */
    clear() {
        try {
            localStorage.clear();
            return true;
        } catch (error) {
            console.error('Error al limpiar localStorage:', error);
            return false;
        }
    }
};

/**
 * Utilidades para imágenes
 */
const ImageUtils = {
    /**
     * Obtener avatar por defecto
     * @param {string} name - Nombre
     * @param {number} size - Tamaño
     * @param {string} background - Color de fondo
     * @returns {string} URL del avatar
     */
    getDefaultAvatar(name, size = 300, background = 'FE3C72') {
        return `https://ui-avatars.com/api/?name=${encodeURIComponent(name)}&size=${size}&background=${background}&color=fff&bold=true`;
    },

    /**
     * Validar tipo de archivo de imagen
     * @param {File} file - Archivo
     * @returns {boolean}
     */
    isValidImageType(file) {
        const validTypes = ['image/jpeg', 'image/jpg', 'image/png', 'image/gif'];
        return validTypes.includes(file.type);
    },

    /**
     * Validar tamaño de archivo
     * @param {File} file - Archivo
     * @param {number} maxSizeMB - Tamaño máximo en MB
     * @returns {boolean}
     */
    isValidImageSize(file, maxSizeMB = 5) {
        const maxSize = maxSizeMB * 1024 * 1024;
        return file.size <= maxSize;
    },

    /**
     * Previsualizar imagen
     * @param {File} file - Archivo de imagen
     * @returns {Promise<string>} URL de la imagen
     */
    previewImage(file) {
        return new Promise((resolve, reject) => {
            const reader = new FileReader();
            reader.onload = (e) => resolve(e.target.result);
            reader.onerror = reject;
            reader.readAsDataURL(file);
        });
    },

    /**
     * Comprimir imagen (básico)
     * @param {File} file - Archivo de imagen
     * @param {number} maxWidth - Ancho máximo
     * @param {number} maxHeight - Alto máximo
     * @returns {Promise<Blob>}
     */
    async compressImage(file, maxWidth = 1200, maxHeight = 1200) {
        return new Promise((resolve, reject) => {
            const reader = new FileReader();
            reader.readAsDataURL(file);
            reader.onload = (event) => {
                const img = new Image();
                img.src = event.target.result;
                img.onload = () => {
                    const canvas = document.createElement('canvas');
                    let width = img.width;
                    let height = img.height;

                    if (width > height) {
                        if (width > maxWidth) {
                            height *= maxWidth / width;
                            width = maxWidth;
                        }
                    } else {
                        if (height > maxHeight) {
                            width *= maxHeight / height;
                            height = maxHeight;
                        }
                    }

                    canvas.width = width;
                    canvas.height = height;
                    const ctx = canvas.getContext('2d');
                    ctx.drawImage(img, 0, 0, width, height);

                    canvas.toBlob(resolve, file.type, 0.8);
                };
                img.onerror = reject;
            };
            reader.onerror = reject;
        });
    }
};

/**
 * Utilidades para detección de dispositivo
 */
const DeviceUtils = {
    /**
     * Detectar si es dispositivo móvil
     * @returns {boolean}
     */
    isMobile() {
        return /Android|webOS|iPhone|iPad|iPod|BlackBerry|IEMobile|Opera Mini/i.test(navigator.userAgent);
    },

    /**
     * Detectar si es tablet
     * @returns {boolean}
     */
    isTablet() {
        return /iPad|Android/i.test(navigator.userAgent) && window.innerWidth >= 768;
    },

    /**
     * Detectar orientación
     * @returns {string} 'portrait' o 'landscape'
     */
    getOrientation() {
        return window.innerHeight > window.innerWidth ? 'portrait' : 'landscape';
    },

    /**
     * Obtener información del navegador
     * @returns {Object}
     */
    getBrowserInfo() {
        const ua = navigator.userAgent;
        let browserName = 'Unknown';
        
        if (ua.indexOf('Firefox') > -1) browserName = 'Firefox';
        else if (ua.indexOf('Chrome') > -1) browserName = 'Chrome';
        else if (ua.indexOf('Safari') > -1) browserName = 'Safari';
        else if (ua.indexOf('Edge') > -1) browserName = 'Edge';
        
        return {
            name: browserName,
            userAgent: ua,
            isMobile: this.isMobile(),
            isTablet: this.isTablet()
        };
    }
};

/**
 * Utilidades para URLs
 */
const URLUtils = {
    /**
     * Obtener parámetros de la URL
     * @returns {Object}
     */
    getQueryParams() {
        const params = {};
        const searchParams = new URLSearchParams(window.location.search);
        for (const [key, value] of searchParams) {
            params[key] = value;
        }
        return params;
    },

    /**
     * Actualizar parámetro de URL sin recargar
     * @param {string} key - Clave
     * @param {string} value - Valor
     */
    updateQueryParam(key, value) {
        const url = new URL(window.location);
        url.searchParams.set(key, value);
        window.history.pushState({}, '', url);
    },

    /**
     * Construir URL con parámetros
     * @param {string} baseUrl - URL base
     * @param {Object} params - Parámetros
     * @returns {string}
     */
    buildURL(baseUrl, params = {}) {
        const url = new URL(baseUrl, window.location.origin);
        Object.entries(params).forEach(([key, value]) => {
            url.searchParams.append(key, value);
        });
        return url.toString();
    }
};

// Exportar utilidades
if (typeof module !== 'undefined' && module.exports) {
    module.exports = {
        UIUtils,
        ValidationUtils,
        FormatUtils,
        StorageUtils,
        ImageUtils,
        DeviceUtils,
        URLUtils
    };
}