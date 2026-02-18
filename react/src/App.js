import React from "react";
import "bootstrap/dist/css/bootstrap.min.css";
import "bootstrap-icons/font/bootstrap-icons.css";
import "bootstrap/dist/js/bootstrap.bundle.min.js";
import "./mycss.css";

import { BrowserRouter as Router, Routes, Route, Navigate } from "react-router-dom";
import { AuthenticationProvider, useAuth } from "./context/AuthenticationContext";

import AxiosInterceptor from "./components/common/AxiosInterceptor";

// ✅ Import LanguageProvider
import { LanguageProvider } from "./components/common/LanguageContext";

import LoginForm from "./LoginForm";

import SalesIssueList from "./entry-om/SalesIssueList";
import SalesIssueEdit from "./entry-om/SalesIssueEdit";

import AccountList from "./setup-cf/AccountList";
import AccountEdit from "./setup-cf/AccountEdit";
import AccountGroupList from "./setup-cf/AccountGroupList";
import AccountGroupEdit from "./setup-cf/AccountGroupEdit";
import FiscalPeriodList from "./setup-cf/FiscalPeriodList";
import FiscalPeriodEdit from "./setup-cf/FiscalPeriodEdit";
import FiscalYearList from "./setup-cf/FiscalYearList";
import FiscalYearEdit from "./setup-cf/FiscalYearEdit";
import SalesPersonList from "./setup-cf/SalesPersonList";
import SalesPersonEdit from "./setup-cf/SalesPersonEdit";
import SalesTeamList from "./setup-cf/SalesTeamList";
import SalesTeamEdit from "./setup-cf/SalesTeamEdit";
import TransactionSourceList from "./setup-cf/TransactionSourceList";
import TransactionSourceEdit from "./setup-cf/TransactionSourceEdit";
import TransactionTypeList from "./setup-cf/TransactionTypeList";
import TransactionTypeEdit from "./setup-cf/TransactionTypeEdit";

import UserGroupList from "./setup-gf/UserGroupList";
import UserGroupEdit from "./setup-gf/UserGroupEdit";
import UserList from "./setup-gf/UserList";
import UserEdit from "./setup-gf/UserEdit";

import AnalysisGroupList from "./setup-gl/AnalysisGroupList";
import AnalysisGroupEdit from "./setup-gl/AnalysisGroupEdit";
import AnalysisCodeList from "./setup-gl/AnalysisCodeList";
import AnalysisCodeEdit from "./setup-gl/AnalysisCodeEdit";

import { UserSessionProvider } from "./context/UserSessionContext";

// Wrapper เพื่อเช็คว่า login หรือยัง
function AppContent() {
  const { authData, loading, error } = useAuth();

  if (loading) return <div>⏳ Loading Keycloak...</div>;
  if (error) return <div>❌ Error: {String(error)}</div>;
  if (!authData?.token) return <div>❌ Not authenticated</div>;

  // ถ้ามี token → แสดงระบบ
  return (
    <Routes>
      
      <Route path="/salesIssueList" element={<SalesIssueList />} />
      <Route path="/salesIssueEdit/:objectId" element={<SalesIssueEdit />} />

      <Route path="/analysisGroupList" element={<AnalysisGroupList />} />
      <Route path="/analysisGroupEdit/:objectId" element={<AnalysisGroupEdit />} />
      <Route path="/analysisCodeList" element={<AnalysisCodeList />} />
      <Route path="/analysisCodeEdit/:objectId" element={<AnalysisCodeEdit />} />

      <Route path="/accountList" element={<AccountList />} />
      <Route path="/accountEdit/:objectId" element={<AccountEdit />} />
      <Route path="/accountGroupList" element={<AccountGroupList />} />
      <Route path="/accountGroupEdit/:objectId" element={<AccountGroupEdit />} />
      <Route path="/fiscalPeriodList" element={<FiscalPeriodList />} />
      <Route path="/fiscalPeriodEdit/:objectId" element={<FiscalPeriodEdit />} />
      <Route path="/fiscalYearList" element={<FiscalYearList />} />
      <Route path="/fiscalYearEdit/:objectId" element={<FiscalYearEdit />} />
      <Route path="/salesPersonList" element={<SalesPersonList />} />
      <Route path="/salesPersonEdit/:objectId" element={<SalesPersonEdit />} />
      <Route path="/salesTeamList" element={<SalesTeamList />} />
      <Route path="/salesTeamEdit/:objectId" element={<SalesTeamEdit />} />
      <Route path="/transactionSourceList" element={<TransactionSourceList />} />
      <Route path="/transactionSourceEdit/:objectId" element={<TransactionSourceEdit />} />
      <Route path="/transactionTypeList" element={<TransactionTypeList />} />
      <Route path="/transactionTypeEdit/:objectId" element={<TransactionTypeEdit />} />

      <Route path="/userList" element={<UserList />} />
      <Route path="/userEdit/:objectId" element={<UserEdit />} />
      <Route path="/userGroupList" element={<UserGroupList />} />
      <Route path="/userGroupEdit/:objectId" element={<UserGroupEdit />} />

      <Route path="/login" element={<LoginForm />} />
      {/* Default route → redirect ไปหน้า list */}
      <Route path="*" element={<Navigate to="/salesIssueList" replace />} />
    </Routes>
  );
}

export default function App() {
  return (
    <Router>
      <AuthenticationProvider>
        <AxiosInterceptor>
          <UserSessionProvider>
            {/* ✅ LanguageProvider wraps all components that need translations */}
            <LanguageProvider>
              <AppContent />
            </LanguageProvider>
          </UserSessionProvider>
        </AxiosInterceptor>
      </AuthenticationProvider>
    </Router>
  );
}
