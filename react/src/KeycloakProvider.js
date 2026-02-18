import React, { createContext, useContext, useEffect, useState } from "react";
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
  }
  
  if (!window.crypto.getRandomValues) {
    window.crypto.getRandomValues = function(array) {
      for (var i = 0; i < array.length; i++) {
        array[i] = Math.floor(Math.random() * 256);
      }
      return array;
    };
  }
}

// =====================================================
// Keycloak Context
// =====================================================
const KeycloakContext = createContext();

let keycloakInstance = null;

const getKeycloakInstance = () => {
  if (!keycloakInstance) {
    keycloakInstance = new Keycloak({
      url: config.KEYCLOAK_URL,
      realm: config.KEYCLOAK_REALM,
      clientId: config.KEYCLOAK_CLIENT_ID,
    });
    
    if (config.DEBUG) {
      console.log("🔐 Keycloak instance created with:", {
        url: config.KEYCLOAK_URL,
        realm: config.KEYCLOAK_REALM,
        clientId: config.KEYCLOAK_CLIENT_ID,
        pkce: config.KEYCLOAK_PKCE,
      });
    }
  }
  return keycloakInstance;
};

export function KeycloakProvider({ children }) {
  const [keycloak] = useState(() => getKeycloakInstance());
  const [authenticated, setAuthenticated] = useState(false);
  const [keycloakReady, setKeycloakReady] = useState(false);
  const [initAttempted, setInitAttempted] = useState(false);

  useEffect(() => {
    if (initAttempted) return;
    
    setInitAttempted(true);
    
    keycloak
      .init({ 
        onLoad: "login-required",
        pkceMethod: config.KEYCLOAK_PKCE,
        checkLoginIframe: false,
      })
      .then((auth) => {
        setAuthenticated(auth);
        setKeycloakReady(true);
        if (auth) {
          console.log("✅ Authenticated");
          if (config.DEBUG) console.log("Token:", keycloak.token);
        } else {
          console.log("❌ Not authenticated");
        }
      })
      .catch((err) => {
        console.error("❌ Keycloak init error:", err);
        setKeycloakReady(true);
        setAuthenticated(false);
      });
  }, [keycloak, initAttempted]);

  return (
    <KeycloakContext.Provider value={{ keycloak, authenticated, keycloakReady }}>
      {children}
    </KeycloakContext.Provider>
  );
}

export const useKeycloak = () => {
  const context = useContext(KeycloakContext);
  if (!context) {
    throw new Error("useKeycloak must be used within KeycloakProvider");
  }
  return context;
};
