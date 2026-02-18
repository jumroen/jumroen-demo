import React from "react";
import ReactDOM from "react-dom/client";
import "./index.css";
import App from "./App";
import config from "./config";
import { configureApiClient } from "./components/api/APIClient";

// Configure API client
configureApiClient(config.API_BASE_URL);

// Render app (no async needed - config is already loaded from index.html)
const root = ReactDOM.createRoot(document.getElementById("root"));
root.render(
  <React.StrictMode>
    <App />
  </React.StrictMode>
);
