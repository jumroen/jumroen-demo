import React, { createContext, useContext, useState, useMemo, useCallback } from 'react';
import { tLang, setLanguage as setLang, getLanguage, LANGUAGES, initLanguage } from './LanguageConfig';

/**
 * Language Context
 * 
 * Provides language switching and translation functions to all components
 * 
 * Usage:
 * 1. Wrap app with <LanguageProvider>
 * 2. Use hook: const { t, language, setLanguage } = useLanguage();
 * 3. Translate: {t('save')} → "Save" or "บันทึก"
 * 
 * ✅ IMPORTANT: When language changes, all components using useLanguage() will re-render
 * ✅ Language is persisted to localStorage and restored on app start
 */

const LanguageContext = createContext(null);

export const LanguageProvider = ({ children, defaultLanguage = 'th' }) => {
    const [language, setLanguageState] = useState(() => {
        initLanguage();  // ✅ Load from localStorage on start
        return getLanguage();
    });

    // ✅ setLanguage callback - stable reference
    const setLanguage = useCallback((lang) => {
        console.log('LanguageProvider setLanguage called:', lang);
        setLang(lang);  // ✅ Update localStorage and module variable
        setLanguageState(lang);  // ✅ Update React state - triggers re-render
    }, []);

    // ✅ Toggle language callback
    const toggleLanguage = useCallback(() => {
        setLanguageState(prev => {
            const newLang = prev === LANGUAGES.EN ? LANGUAGES.TH : LANGUAGES.EN;
            setLang(newLang);  // ✅ Save to localStorage
            return newLang;
        });
    }, []);

    // ✅ Translation function - depends on language
    const t = useCallback((key, defaultValue) => {
        const result = tLang(key, language);
        if (result === key && defaultValue) {
            return defaultValue;
        }
        return result;
    }, [language]);

    // ✅ Memoize context value
    const value = useMemo(() => ({
        language,
        setLanguage,
        toggleLanguage,
        t,
        LANGUAGES,
        isEnglish: language === LANGUAGES.EN,
        isThai: language === LANGUAGES.TH
    }), [language, setLanguage, toggleLanguage, t]);

    return (
        <LanguageContext.Provider value={value}>
            {children}
        </LanguageContext.Provider>
    );
};

/**
 * Hook to use language context
 */
export const useLanguage = () => {
    const context = useContext(LanguageContext);
    if (!context) {
        // Return default functions if not in provider (for backwards compatibility)
        const lang = getLanguage();
        return {
            language: lang,
            setLanguage: setLang,
            toggleLanguage: () => {},
            t: (key, defaultValue) => {
                const result = tLang(key, lang);
                return result === key && defaultValue ? defaultValue : result;
            },
            LANGUAGES,
            isEnglish: lang === LANGUAGES.EN,
            isThai: lang === LANGUAGES.TH
        };
    }
    return context;
};

/**
 * Language Switcher Component (Button style)
 */
export const LanguageSwitcher = ({ className = "" }) => {
    const { toggleLanguage, isEnglish } = useLanguage();

    return (
        <button
            type="button"
            className={`btn btn-outline-secondary btn-sm ${className}`}
            onClick={toggleLanguage}
            title={isEnglish ? "Switch to Thai" : "Switch to English"}
        >
            <i className="bi bi-globe me-1"></i>
            {isEnglish ? "TH" : "EN"}
        </button>
    );
};

/**
 * Language Dropdown Component
 * Format: EN 🇺🇸, TH 🇹🇭
 */
export const LanguageDropdown = ({ className = "" }) => {
    const { language, setLanguage } = useLanguage();

    const handleChange = (e) => {
        const newLang = e.target.value;
        console.log('Language changing to:', newLang);
        setLanguage(newLang);  // ✅ Saves to localStorage via setLang()
    };

    return (
        <select
            className={`form-select form-select-sm ${className}`}
            value={language}
            onChange={handleChange}
            style={{ width: "auto", minWidth: "90px" }}
        >
            <option value="en">EN 🇺🇸</option>
            <option value="th">TH 🇹🇭</option>
        </select>
    );
};

export default {
    LanguageProvider,
    useLanguage,
    LanguageSwitcher,
    LanguageDropdown
};
