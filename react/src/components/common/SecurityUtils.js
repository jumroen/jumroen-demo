/**
 * Sanitize user input to prevent injection attacks
 */
export const sanitizeInput = (input) => {
    if (!input || typeof input !== 'string') return '';
    
    return input
        .trim()
        .replace(/[<>]/g, '') // Remove HTML tags
        .replace(/['";\\]/g, '') // Remove quotes and backslashes
        .replace(/--|\/\*|\*\//g, '') // Remove SQL comment syntax
        .replace(/\bOR\b|\bAND\b/gi, '') // Remove SQL operators (case-insensitive)
        .replace(/\bSELECT\b|\bUNION\b|\bINSERT\b|\bUPDATE\b|\bDELETE\b/gi, '') // Remove SQL keywords
        .substring(0, 200); // Limit length
};

/**
 * Sanitize filters object
 */
export const sanitizeFilters = (filters) => {
    const sanitized = {};
    
    Object.entries(filters).forEach(([key, value]) => {
        // Only allow alphanumeric keys with dots (for nested fields) and colons (for operators)
        if (!/^[a-zA-Z0-9._:]+$/.test(key)) {
            console.warn(`Suspicious filter key rejected: ${key}`);
            return;
        }
        
        if (value && typeof value === 'string') {
            sanitized[key] = sanitizeInput(value);
        }
    });
    
    return sanitized;
};

/**
 * Validate storage data before use
 */
export const validateStorageData = (data, maxAge = 24 * 60 * 60 * 1000) => {
    if (!data || typeof data !== 'object') return null;
    
    // Check timestamp if exists
    if (data.timestamp) {
        const age = Date.now() - data.timestamp;
        if (age > maxAge) {
            console.log('Stored data expired');
            return null;
        }
    }
    
    return data;
};