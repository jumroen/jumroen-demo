import Keycloak from "keycloak-js";
import config from "./config";

// =====================================================
// Crypto Polyfill for HTTP (if needed)
// =====================================================
if (config.USE_CRYPTO_POLYFILL && typeof window !== 'undefined') {
  if (!window.crypto) {
    window.crypto = {};
  }
  
  if (!window.crypto.randomUUID) {
    window.crypto.randomUUID = function() {
      return 'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g, function(c) {
        var r = Math.random() * 16 | 0;
        var v = c === 'x' ? r : (r & 0x3 | 0x8);
        return v.toString(16);
      });
    };
    if (config.DEBUG) console.log("✅ crypto.randomUUID polyfill installed");
  }
  
  if (!window.crypto.getRandomValues) {
    window.crypto.getRandomValues = function(array) {
      for (var i = 0; i < array.length; i++) {
        array[i] = Math.floor(Math.random() * 256);
      }
      return array;
    };
    if (config.DEBUG) console.log("✅ crypto.getRandomValues polyfill installed");
  }
}

// =====================================================
// Keycloak Instance
// =====================================================
let keycloakInstance = null;
let initializationPromise = null;

const createKeycloakInstance = () => {
  if (!keycloakInstance) {
    const kcConfig = {
      url: config.KEYCLOAK_URL,
      realm: config.KEYCLOAK_REALM,
      clientId: config.KEYCLOAK_CLIENT_ID,
    };

    if (config.DEBUG) console.log("🔐 Creating Keycloak instance with:", kcConfig);
    
    keycloakInstance = new Keycloak(kcConfig);
  }
  return keycloakInstance;
};

const keycloak = createKeycloakInstance();

// Override init method to prevent multiple calls
const originalInit = keycloak.init;
keycloak.init = function(options) {
  if (initializationPromise) {
    return initializationPromise;
  }
  
  if (keycloak.authenticated !== undefined) {
    return Promise.resolve(keycloak.authenticated);
  }
  
  // Set PKCE method from config
  const initOptions = {
    ...options,
    pkceMethod: config.KEYCLOAK_PKCE,
    checkLoginIframe: false,
  };
  
  if (config.DEBUG) console.log("🔐 Keycloak init with:", initOptions);
  
  initializationPromise = originalInit.call(this, initOptions);
  return initializationPromise;
};

export default keycloak;
