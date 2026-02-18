// src/components/api/APIClient.js

import axios from "axios";

const baseURL = null; //window._env_?.API_BASE_URL || "http://localhost:8080";
//const baseURL = window._env_.API_BASE_URL;

console.log("APIClient pass1 baseURL = " + baseURL); // + " config=" + window._env_?.API_BASE_URL);

export const apiClient = axios.create({
  baseURL,
  withCredentials: true,
});

// ✅ Only attach JWT
apiClient.interceptors.request.use(
  (config) => {
    console.log("++++++++++ apiClient.interceptors.request - ", config.url);
    const token = localStorage.getItem("jwtToken");
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => Promise.reject(error)
);

apiClient.interceptors.response.use(
  (response) => response,
  (error) => {
    if (!error.response) {
      // 🛑 Backend is unreachable
      alert("⚠️ Cannot connect to server. Please check if the server is running.");
      // Optionally, redirect to a maintenance page
      // window.location.href = "/server-down";
    } else if (error.response.status === 401) {
      // Token expired, handle re-login if needed
    }
    return Promise.reject(error);
  }
);

// Function to update baseURL after config.json is loaded
export function configureApiClient(baseURL) {
  console.log("============ APIClient.configureApiClient baseURL=", baseURL);
  apiClient.defaults.baseURL = baseURL;
}
