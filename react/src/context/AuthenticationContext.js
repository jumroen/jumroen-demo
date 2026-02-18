import { createContext, useContext, useEffect, useState } from "react";
import keycloak from "../keycloak";
import { apiClient } from "../components/api/APIClient";

const AuthenticationContext = createContext();

export function AuthenticationProvider({ children }) {
  const [authData, setAuthData] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  // 🟢 Initialize Keycloak
  useEffect(() => {
    keycloak
      .init({ onLoad: "login-required", checkLoginIframe: false })
      .then((authenticated) => {
        if (authenticated) {
          // ✅ Save token to localStorage for APIClient
          localStorage.setItem("jwtToken", keycloak.token);
          
          // ✅ Also store keycloak instance globally for token refresh
          window.keycloak = keycloak;
          
          setAuthData({
            token: keycloak.token,
            username: keycloak.tokenParsed?.preferred_username,
            roles: keycloak.tokenParsed?.realm_access?.roles || [],
          });
          
          console.log("✅ Keycloak authenticated, token saved to localStorage");
        }
        setLoading(false);
      })
      .catch((err) => {
        console.error("❌ Keycloak init error:", err);
        console.error("Error message:", err.message);
        console.error("Error details:", JSON.stringify(err, null, 2));
        setError(err);
        setLoading(false);
      });
  }, []);

  // 🔄 Auto refresh token before expiry
  useEffect(() => {
    if (!authData?.token) return;

    // Refresh token every 60 seconds
    const interval = setInterval(() => {
      keycloak
        .updateToken(70) // Refresh if token expires in 70 seconds
        .then((refreshed) => {
          if (refreshed) {
            // ✅ Update localStorage with new token
            localStorage.setItem("jwtToken", keycloak.token);
            
            setAuthData((prev) => ({
              ...prev,
              token: keycloak.token,
            }));
            
            console.log("🔄 Token refreshed and saved to localStorage");
          }
        })
        .catch((err) => {
          console.error("❌ Token refresh failed:", err);
          // Token refresh failed, logout user
          logout();
        });
    }, 60000); // Check every 60 seconds

    return () => clearInterval(interval);
  }, [authData?.token]);

  // 🚪 Logout function
  const logout = async () => {
    try {
      console.log("🔸 Calling backend logout before Keycloak logout...");
      await apiClient.post("/api/auth/logout");
    } catch (err) {
      console.warn("⚠️ Backend logout failed:", err);
    } finally {
      // ✅ Clear localStorage
      localStorage.removeItem("jwtToken");
      
      keycloak.logout();
    }
  };

  return (
    <AuthenticationContext.Provider value={{ authData, logout, loading, error, keycloak }}>
      {children}
    </AuthenticationContext.Provider>
  );
}

export const useAuth = () => useContext(AuthenticationContext);
