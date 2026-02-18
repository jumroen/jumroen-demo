// menuConfig.js
export const menuConfig = [
    {
        id: "sales",
        label: "Sales Management",
        icon: "bi-cart-check",
        permissions: ["SALES_VIEW", "ADMIN", "USER"],  // Multiple roles can see parent
        children: [
            {
                id: "salesIssue",
                label: "Sales Issue",
                path: "/salesIssueList",
                permissions: ["SALES_ISSUE_VIEW", "ADMIN", "USER"]  // ADMIN, USER, or specific permission
            },
            {
                id: "salesPerson",
                label: "Sales Person",
                path: "/salesPersonList",
                permissions: ["SALES_PERSON_VIEW", "ADMIN"]  // Only ADMIN or specific permission
            },
            {
                id: "salesTeam",
                label: "Sales Team",
                path: "/salesTeamList",
                permissions: ["SALES_TEAM_VIEW", "ADMIN", "SALES_MANAGER"]  // Three roles can access
            }
        ]
    },
    {
        id: "general-ledger",
        label: "General Ledger",
        icon: "bi-journal-text",
        permissions: ["GL_VIEW", "ADMIN"],
        children: [
            {
                id: "analysisGroup",
                label: "Analysis Group",
                path: "/analysisGroupList",
                permissions: ["ANALYSIS_GROUP_VIEW", "ADMIN"]
            },
            {
                id: "analysisCode",
                label: "Analysis Code",
                path: "/analysisCodeList",
                permissions: ["ANALYSIS_CODE_VIEW", "ADMIN"]
            }
        ]
    },
    {
        id: "setting",
        label: "Setting",
        icon: "bi-tools",
        permissions: ["SETTING_VIEW", "ADMIN"],
        children: [
            {
                id: "accounting",
                label: "Account",
                icon: "bi-calculator",
                permissions: ["ACCOUNTING_VIEW", "ADMIN"],
                children: [
                    {
                        id: "account",
                        label: "Account",
                        path: "/accountList",
                        permissions: ["ACCOUNT_VIEW", "ADMIN"]
                    },
                    {
                        id: "accountGroup",
                        label: "Account Group",
                        path: "/accountGroupList",
                        permissions: ["ACCOUNT_GROUP_VIEW", "ADMIN"]
                    }
                ]
            },
            {
                id: "fiscal",
                label: "Fiscal",
                icon: "bi-calendar3",
                permissions: ["FISCAL_VIEW", "ADMIN"],
                children: [
                    {
                        id: "fiscalYear",
                        label: "Fiscal Year",
                        path: "/fiscalYearList",
                        permissions: ["FISCAL_YEAR_VIEW", "ADMIN"]
                    },
                    {
                        id: "fiscalPeriod",
                        label: "Fiscal Period",
                        path: "/fiscalPeriodList",
                        permissions: ["FISCAL_PERIOD_VIEW", "ADMIN"]
                    }
                ]
            },
            {
                id: "transaction",
                label: "Transaction",
                icon: "bi-arrow-left-right",
                permissions: ["TRANSACTION_VIEW", "ADMIN"],
                children: [
                    {
                        id: "transactionSource",
                        label: "Transaction Source",
                        path: "/transactionSourceList",
                        permissions: ["TRANSACTION_SOURCE_VIEW", "ADMIN"]
                    },
                    {
                        id: "transactionType",
                        label: "Transaction Type",
                        path: "/transactionTypeList",
                        permissions: ["TRANSACTION_TYPE_VIEW", "ADMIN"]
                    }
                ]
            }
        ]
    },
    {
        id: "users",
        label: "User Management",
        icon: "bi-people",
        permissions: ["USER_MANAGEMENT_VIEW", "ADMIN"],
        children: [
            {
                id: "user",
                label: "User",
                path: "/userList",
                permissions: ["USER_VIEW", "ADMIN"]
            },
            {
                id: "userGroup",
                label: "User Group",
                path: "/userGroupList",
                permissions: ["USER_GROUP_VIEW", "ADMIN"]
            }
        ]
    }
];

// Helper function to check if user has required permissions
export const hasPermission = (userPermissions, requiredPermissions) => {
    if (!requiredPermissions || requiredPermissions.length === 0) return true;
    if (!userPermissions || userPermissions.length === 0) return false;
    
    return requiredPermissions.some(permission => 
        userPermissions.includes(permission)
    );
};

// Helper function to filter menu items based on permissions
export const filterMenuByPermissions = (menuItems, userPermissions) => {
    return menuItems
        .filter(item => hasPermission(userPermissions, item.permissions))
        .map(item => ({
            ...item,
            children: item.children 
                ? filterMenuByPermissions(item.children, userPermissions)
                : undefined
        }))
        .filter(item => !item.children || item.children.length > 0);
};