// utils/NumberFormatter.js

/**
 * formatter: Add comma separators for thousands
 * Works for both integers and decimals
 * @param {number|string} value - The number to format
 * @returns {string} Formatted number string with commas
 */
export const formatNumber = (value) => {
  if (value == null || value === "") return "";
  const parts = value.toString().split(".");
  parts[0] = parts[0].replace(/\B(?=(\d{3})+(?!\d))/g, ",");
  return parts.join(".");
};

/**
 * parser: Remove comma separators
 * @param {string} value - The formatted number string
 * @returns {string} Number string without commas
 */
export const parseNumber = (value) => {
  if (value == null || value === "") return "";
  return value.toString().replace(/,/g, "");
};

/**
 * formatInteger: Format as integer (no decimal points)
 * @param {number} value - The number to format
 * @param {boolean} useComma - Whether to use comma separators (default: true)
 * @returns {string} Formatted integer string
 */
export const formatInteger = (value, useComma = true) => {
  if (value == null || value === "") return "";
  const intVal = Math.round(Number(value));
  if (isNaN(intVal)) return value;
  return useComma ? formatNumber(intVal.toString()) : intVal.toString();
};

/**
 * formatDecimal2: Format with 2 decimal places
 * @param {number} value - The number to format
 * @param {boolean} useComma - Whether to use comma separators (default: true)
 * @returns {string} Formatted decimal string with 2 decimal places
 */
export const formatDecimal2 = (value, useComma = true) => {
  if (value == null || value === "") return "";
  const num = Number(value);
  if (isNaN(num)) return value;
  const fixed = num.toFixed(2);
  if (!useComma) return fixed;
  return formatNumber(fixed);
};

/**
 * formatSmart: Intelligently format based on whether value is integer or decimal
 * - If integer (e.g., 10, 100): displays without decimals
 * - If decimal (e.g., 10.5, 100.75): displays with decimals (no trailing zeros)
 * @param {number} value - The number to format
 * @param {number} maxDecimals - Maximum decimal places to show (default: 2)
 * @returns {string} Formatted number string
 */
export const formatSmart = (value, maxDecimals = 2) => {
  if (value == null || value === "") return "";
  const num = Number(value);
  if (isNaN(num)) return value;
  
  // Check if it's an integer (no decimal part)
  if (Number.isInteger(num)) {
    return formatNumber(num.toString());
  }
  
  // It's a decimal - format with up to maxDecimals places, removing trailing zeros
  const fixed = num.toFixed(maxDecimals);
  const trimmed = parseFloat(fixed).toString(); // Removes trailing zeros
  return formatNumber(trimmed);
};

/**
 * handleKeyDown: Handler for Enter key - selects all text
 * @param {Event} e - Keyboard event
 */
export const handleKeyDown = (e) => {
  if (e.key === "Enter") e.target.select();
};

/**
 * handleFocus: Handler for focus event - selects all text
 * @param {Event} e - Focus event
 */
export const handleFocus = (e) => {
  e.target.select();
};
