import { useEffect } from "react";
import { useNavigate } from "react-router-dom";
import { apiClient } from "../api/APIClient";
import keycloak from "../../keycloak"; // Import your keycloak instance

export default function AxiosInterceptor({ children }) {
    const navigate = useNavigate();

    useEffect(() => {
        // Request interceptor - add token and refresh if needed
        const requestInterceptor = apiClient.interceptors.request.use(
            async (config) => {
                try {
                    // Check and refresh token if it expires within 30 seconds
                    await keycloak.updateToken(30);
                    
                    // Add Authorization header with fresh token
                    if (keycloak.token) {
                        config.headers.Authorization = `Bearer ${keycloak.token}`;
                    }
                } catch (error) {
                    console.error("Failed to refresh token:", error);
                    // If token refresh fails, redirect to login
                    keycloak.login();
                }
                
                return config;
            },
            (error) => Promise.reject(error)
        );

        // Response interceptor - handle 401 errors
        const responseInterceptor = apiClient.interceptors.response.use(
            (response) => response,
            async (error) => {
                if (error.response && error.response.status === 401) {
                    console.warn("Unauthorized request. Attempting token refresh...");
                    
                    try {
                        // Try to force refresh the token
                        const refreshed = await keycloak.updateToken(0); // Force refresh
                        
                        if (refreshed && keycloak.token) {
                            // Retry the original request with new token
                            const originalRequest = error.config;
                            originalRequest.headers.Authorization = `Bearer ${keycloak.token}`;
                            console.log("Token refreshed, retrying request...");
                            return apiClient.request(originalRequest);
                        }
                    } catch (refreshError) {
                        console.error("Token refresh failed:", refreshError);
                    }
                    
                    // If refresh fails or no token, redirect to Keycloak login
                    console.warn("Session expired. Redirecting to Keycloak login...");
                    localStorage.removeItem("jwtToken"); // Clean up any old tokens
                    keycloak.login();
                }
                
                return Promise.reject(error);
            }
        );

        return () => {
            apiClient.interceptors.request.eject(requestInterceptor);
            apiClient.interceptors.response.eject(responseInterceptor);
        };
    }, [navigate]);

    return children;
}