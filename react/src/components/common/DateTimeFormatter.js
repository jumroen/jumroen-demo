/**
 * DateTimeFormatter.js
 * 
 * Utility functions for date/time formatting and date range generation
 * Default display format: dd/MM/yyyy
 */

// ========================================
// Date Format Constants
// ========================================
const DATE_FORMATS = {
    DISPLAY: 'dd/MM/yyyy',      // For display to user
    INPUT: 'yyyy-MM-dd',        // For HTML date input
    ISO: 'ISO'                  // For storage/API
};

/**
 * Formats date to dd/MM/yyyy for display
 * @param {string|Date} date - ISO date string or Date object
 * @returns {string} Date in dd/MM/yyyy format
 */
const formatDateDisplay = (date) => {
    if (!date) return "";
    try {
        const dateObj = typeof date === "string" ? new Date(date) : date;
        if (isNaN(dateObj.getTime())) return "";
        
        const day = String(dateObj.getDate()).padStart(2, "0");
        const month = String(dateObj.getMonth() + 1).padStart(2, "0");
        const year = dateObj.getFullYear();
        
        return `${day}/${month}/${year}`;
    } catch (error) {
        console.error("Error formatting date for display:", error);
        return "";
    }
};

/**
 * Formats ISO date string to yyyy-MM-dd for HTML date input
 * @param {string|Date} date - ISO date string or Date object
 * @returns {string} Date in yyyy-MM-dd format
 */
const formatDateForInput = (date) => {
    if (!date) return "";
    try {
        const dateObj = typeof date === "string" ? new Date(date) : date;
        if (isNaN(dateObj.getTime())) return "";
        
        const year = dateObj.getFullYear();
        const month = String(dateObj.getMonth() + 1).padStart(2, "0");
        const day = String(dateObj.getDate()).padStart(2, "0");
        
        return `${year}-${month}-${day}`;
    } catch (error) {
        console.error("Error formatting date:", error);
        return "";
    }
};

/**
 * Converts yyyy-MM-dd string to ISO date string for storage
 * @param {string} dateString - Date in yyyy-MM-dd format
 * @returns {string} ISO date string
 */
const formatDateForStorage = (dateString) => {
    if (!dateString) return null;
    try {
        // Create date at midnight UTC to avoid timezone issues
        const date = new Date(dateString + "T00:00:00.000Z");
        return date.toISOString();
    } catch (error) {
        console.error("Error formatting date for storage:", error);
        return null;
    }
};

/**
 * Parse dd/MM/yyyy string to Date object
 * @param {string} dateString - Date in dd/MM/yyyy format
 * @returns {Date|null} Date object or null
 */
const parseDateDisplay = (dateString) => {
    if (!dateString) return null;
    try {
        const parts = dateString.split('/');
        if (parts.length !== 3) return null;
        
        const day = parseInt(parts[0], 10);
        const month = parseInt(parts[1], 10) - 1; // Month is 0-indexed
        const year = parseInt(parts[2], 10);
        
        const date = new Date(year, month, day);
        return isNaN(date.getTime()) ? null : date;
    } catch (error) {
        console.error("Error parsing date:", error);
        return null;
    }
};

/**
 * Convert dd/MM/yyyy to yyyy-MM-dd for HTML input
 * @param {string} displayDate - Date in dd/MM/yyyy format
 * @returns {string} Date in yyyy-MM-dd format
 */
const displayToInput = (displayDate) => {
    const date = parseDateDisplay(displayDate);
    return date ? formatDateForInput(date) : "";
};

/**
 * Convert yyyy-MM-dd to dd/MM/yyyy for display
 * @param {string} inputDate - Date in yyyy-MM-dd format
 * @returns {string} Date in dd/MM/yyyy format
 */
const inputToDisplay = (inputDate) => {
    if (!inputDate) return "";
    try {
        const date = new Date(inputDate);
        return formatDateDisplay(date);
    } catch (error) {
        return "";
    }
};

/**
 * Formats ISO datetime string to yyyy-MM-ddTHH:mm for datetime-local input
 * @param {string|Date} datetime - ISO datetime string or Date object
 * @returns {string} Datetime in yyyy-MM-ddTHH:mm format
 */
const formatDateTimeForInput = (datetime) => {
    if (!datetime) return "";
    try {
        const dateObj = typeof datetime === "string" ? new Date(datetime) : datetime;
        if (isNaN(dateObj.getTime())) return "";
        
        const year = dateObj.getFullYear();
        const month = String(dateObj.getMonth() + 1).padStart(2, "0");
        const day = String(dateObj.getDate()).padStart(2, "0");
        const hours = String(dateObj.getHours()).padStart(2, "0");
        const minutes = String(dateObj.getMinutes()).padStart(2, "0");
        
        return `${year}-${month}-${day}T${hours}:${minutes}`;
    } catch (error) {
        console.error("Error formatting datetime:", error);
        return "";
    }
};

/**
 * Formats datetime to dd/MM/yyyy HH:mm for display
 * @param {string|Date} datetime - ISO datetime string or Date object
 * @returns {string} Datetime in dd/MM/yyyy HH:mm format
 */
const formatDateTimeDisplay = (datetime) => {
    if (!datetime) return "";
    try {
        const dateObj = typeof datetime === "string" ? new Date(datetime) : datetime;
        if (isNaN(dateObj.getTime())) return "";
        
        const day = String(dateObj.getDate()).padStart(2, "0");
        const month = String(dateObj.getMonth() + 1).padStart(2, "0");
        const year = dateObj.getFullYear();
        const hours = String(dateObj.getHours()).padStart(2, "0");
        const minutes = String(dateObj.getMinutes()).padStart(2, "0");
        
        return `${day}/${month}/${year} ${hours}:${minutes}`;
    } catch (error) {
        console.error("Error formatting datetime for display:", error);
        return "";
    }
};

/**
 * Get default date range for filters
 * @param {number} daysBack - Number of days back from today (default: 30)
 * @returns {object} { from: "yyyy-MM-dd", to: "yyyy-MM-dd" }
 */
const getDefaultDateRange = (daysBack = 30) => {
    const today = new Date();
    const fromDate = new Date();
    fromDate.setDate(today.getDate() - daysBack);
    
    return {
        from: formatDateForInput(fromDate),
        to: formatDateForInput(today)
    };
};

/**
 * Get default date range for display (dd/MM/yyyy format)
 * @param {number} daysBack - Number of days back from today (default: 30)
 * @returns {object} { from: "dd/MM/yyyy", to: "dd/MM/yyyy" }
 */
const getDefaultDateRangeDisplay = (daysBack = 30) => {
    const today = new Date();
    const fromDate = new Date();
    fromDate.setDate(today.getDate() - daysBack);
    
    return {
        from: formatDateDisplay(fromDate),
        to: formatDateDisplay(today)
    };
};

/**
 * Get today's date in yyyy-MM-dd format (for input)
 * @returns {string} Today's date
 */
const getToday = () => {
    return formatDateForInput(new Date());
};

/**
 * Get today's date in dd/MM/yyyy format (for display)
 * @returns {string} Today's date
 */
const getTodayDisplay = () => {
    return formatDateDisplay(new Date());
};

/**
 * Get date range for current month
 * @returns {object} { from: "yyyy-MM-dd", to: "yyyy-MM-dd" }
 */
const getCurrentMonthRange = () => {
    const today = new Date();
    const firstDay = new Date(today.getFullYear(), today.getMonth(), 1);
    const lastDay = new Date(today.getFullYear(), today.getMonth() + 1, 0);
    
    return {
        from: formatDateForInput(firstDay),
        to: formatDateForInput(lastDay)
    };
};

/**
 * Get date range for current year
 * @returns {object} { from: "yyyy-MM-dd", to: "yyyy-MM-dd" }
 */
const getCurrentYearRange = () => {
    const today = new Date();
    const firstDay = new Date(today.getFullYear(), 0, 1);
    const lastDay = new Date(today.getFullYear(), 11, 31);
    
    return {
        from: formatDateForInput(firstDay),
        to: formatDateForInput(lastDay)
    };
};

/**
 * Get date range for previous month
 * @returns {object} { from: "yyyy-MM-dd", to: "yyyy-MM-dd" }
 */
const getPreviousMonthRange = () => {
    const today = new Date();
    const firstDay = new Date(today.getFullYear(), today.getMonth() - 1, 1);
    const lastDay = new Date(today.getFullYear(), today.getMonth(), 0);
    
    return {
        from: formatDateForInput(firstDay),
        to: formatDateForInput(lastDay)
    };
};

/**
 * Get date range for last N days
 * @param {number} days - Number of days
 * @returns {object} { from: "yyyy-MM-dd", to: "yyyy-MM-dd" }
 */
const getLastNDaysRange = (days) => {
    return getDefaultDateRange(days);
};

/**
 * Get date range for last week (7 days)
 * @returns {object} { from: "yyyy-MM-dd", to: "yyyy-MM-dd" }
 */
const getLastWeekRange = () => {
    return getDefaultDateRange(7);
};

/**
 * Get date range for last 3 months (90 days)
 * @returns {object} { from: "yyyy-MM-dd", to: "yyyy-MM-dd" }
 */
const getLast3MonthsRange = () => {
    return getDefaultDateRange(90);
};

/**
 * Get date range for last 6 months (180 days)
 * @returns {object} { from: "yyyy-MM-dd", to: "yyyy-MM-dd" }
 */
const getLast6MonthsRange = () => {
    return getDefaultDateRange(180);
};

// Export utility functions for use in other components
export { 
    // Display format (dd/MM/yyyy)
    formatDateDisplay,
    formatDateTimeDisplay,
    parseDateDisplay,
    getDefaultDateRangeDisplay,
    getTodayDisplay,
    
    // Input format (yyyy-MM-dd) - for HTML inputs
    formatDateForInput, 
    formatDateForStorage, 
    formatDateTimeForInput,
    
    // Conversion helpers
    displayToInput,
    inputToDisplay,
    
    // Date range helpers
    getDefaultDateRange,
    getToday,
    getCurrentMonthRange,
    getCurrentYearRange,
    getPreviousMonthRange,
    getLastNDaysRange,
    getLastWeekRange,
    getLast3MonthsRange,
    getLast6MonthsRange,
    
    // Constants
    DATE_FORMATS
};
