import { createContext, useContext, useEffect, useState } from "react";
import { apiClient } from "../components/api/APIClient";
import { useAuth } from "./AuthenticationContext";

const UserSessionContext = createContext();

export function UserSessionProvider({ children }) {
  const { authData } = useAuth();
  const [session, setSession] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    if (!authData?.username) {
      setSession(null);
      setLoading(false);
      return;
    }

    const initSession = async () => {
      try {
        // 1️⃣ Try to fetch existing session
        const res = await apiClient.get("/api/auth/session/me");
        
        if (res.data) {
          console.log("✅ Existing UserSession:", res.data);
          
          // 2️⃣ Fetch user permissions/roles
          let userWithPermissions = { ...res.data };
          
          try {
            // Option A: If you have a separate permissions endpoint
            const permRes = await apiClient.get(`/api/user/${res.data.userId}/permissions`);
            userWithPermissions.permissions = permRes.data.permissions || [];
            userWithPermissions.roles = permRes.data.roles || [];
            
            console.log("✅ User permissions:", userWithPermissions.permissions);
          } catch (permErr) {
            console.warn("⚠️ Failed to fetch permissions, using defaults:", permErr);
            
            // Option B: Fallback - derive from userGroup or set default
            userWithPermissions.permissions = derivePermissionsFromUserGroup(res.data.userGroup);
            userWithPermissions.roles = [res.data.userGroup || "USER"];
          }
          
          setSession(userWithPermissions);
        } else {
          // 3️⃣ If not found, create new session
          console.log("⚡ No session found → creating new " + authData.username);
          const createRes = await apiClient.post("/api/auth/session", null, {
            params: {
              userName: authData.username,
              activeCompany: "DEFAULT",
            },
          });
          
          console.log("✅ Created UserSession:", createRes.data);
          
          // Fetch permissions for newly created session
          let newSession = { ...createRes.data };
          try {
            const permRes = await apiClient.get(`/api/user/${createRes.data.userId}/permissions`);
            newSession.permissions = permRes.data.permissions || [];
            newSession.roles = permRes.data.roles || [];
          } catch (permErr) {
            console.warn("⚠️ Failed to fetch permissions for new session:", permErr);
            newSession.permissions = derivePermissionsFromUserGroup(createRes.data.userGroup);
            newSession.roles = [createRes.data.userGroup || "USER"];
          }
          
          setSession(newSession);
        }
      } catch (err) {
        console.error("❌ Failed to init UserSession:", err);
        setError(err);
      } finally {
        setLoading(false);
      }
    };

    initSession();
  }, [authData]);

  return (
    <UserSessionContext.Provider value={{ session, loading, error, setSession }}>
      {children}
    </UserSessionContext.Provider>
  );
}

export function useUserSession() {
  return useContext(UserSessionContext);
}

// Helper function to derive permissions from userGroup
// This is a fallback when permissions API is not available
function derivePermissionsFromUserGroup(userGroup) {

  console.log("Deriving permissions for userGroup:", userGroup);
  
  const permissionMap = {
    "ADMIN": ["ADMIN"],
    "SALES_MANAGER": [
      "SALES_VIEW",
      "SALES_ISSUE_VIEW",
      "SALES_PERSON_VIEW",
      "SALES_TEAM_VIEW"
    ],
    "ACCOUNTANT": [
      "GL_VIEW",
      "ANALYSIS_GROUP_VIEW",
      "ANALYSIS_CODE_VIEW",
      "SETTING_VIEW",
      "ACCOUNTING_VIEW",
      "ACCOUNT_VIEW",
      "ACCOUNT_GROUP_VIEW",
      "BANK_BOOK_VIEW",
      "FISCAL_VIEW",
      "FISCAL_PERIOD_VIEW",
      "FISCAL_YEAR_VIEW",
      "TRANSACTION_VIEW",
      "TRANSACTION_SOURCE_VIEW",
      "TRANSACTION_TYPE_VIEW",
      "COMPANY_VIEW"
    ],
    "SALES_STAFF": [
      "SALES_VIEW",
      "SALES_ISSUE_VIEW"
    ],
    "USER": []
  };

  //return permissionMap[userGroup] || permissionMap["USER"];
  return null;
}