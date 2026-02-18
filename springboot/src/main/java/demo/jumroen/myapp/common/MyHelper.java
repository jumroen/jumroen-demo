package demo.jumroen.myapp.common;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Component;
import jakarta.persistence.EntityManager;
import demo.jumroen.myapp.auth.UserSession;
import demo.jumroen.myapp.auth.UserSessionContext;
import demo.jumroen.myapp.cf.Account;
import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.cf.CompanyRepository;
import demo.jumroen.myapp.cf.SalesPerson;
import demo.jumroen.myapp.cf.SalesTeam;
import demo.jumroen.myapp.cf.TransactionSource;
import demo.jumroen.myapp.cf.TransactionType;
import demo.jumroen.myapp.gf.ConfigurationValue;
import demo.jumroen.myapp.gf.MasterItem;
import demo.jumroen.myapp.gf.PropertiesValue;
import demo.jumroen.myapp.gf.TransactionSequenceService;
import demo.jumroen.myapp.gf.User;
import demo.jumroen.myapp.tax.Vat;
import demo.jumroen.myapp.wf.WorkflowDefinition;
import demo.jumroen.myapp.wf.WorkflowState;
import demo.jumroen.myapp.wh.Warehouse;

import java.util.ArrayList;
import java.util.List;

/**
 * 🌟 MyHelper — Global utility for accessing user and company context safely.
 * Thread-safe (relies on ThreadLocal via UserSessionContext).
 * Includes per-request caching for Company lookup.
 * 
 * Enhanced with:
 * - Date formatting utilities
 * - Thai number spelling
 * - Configuration value retrieval
 */
@Component
public class MyHelper {

    private static CompanyRepository staticCompanyRepository;
    private static EntityManager staticEntityManager;
    private static TransactionSequenceService staticTransactionSequenceService;

    // ThreadLocal cache for current request
    private static final ThreadLocal<Company> companyCache = new ThreadLocal<>();

    @Autowired
    public MyHelper(CompanyRepository companyRepository, 
                    EntityManager entityManager, 
                    TransactionSequenceService transactionSequenceService) {
        MyHelper.staticCompanyRepository = companyRepository;
        MyHelper.staticEntityManager = entityManager;
        MyHelper.staticTransactionSequenceService = transactionSequenceService;
    }

    // 🧠 ===================== User Session Access =====================

    /** Get current user session */
    public static UserSession getUserSession() {
        return UserSessionContext.getCurrentUserSession();
    }

    /** Get current username (or null if not logged in) */
    public static String getUserName() {
        UserSession session = getUserSession();
        return (session != null) ? session.getUserName() : null;
    }

    /** Get current session ID (sid) */
    public static String getSessionId() {
        UserSession session = getUserSession();
        return (session != null) ? session.getSessionId() : null;
    }

    // 🏢 ===================== Company Context =====================

    /** Get active company (cached for this request) */
    public static Company getActiveCompany() {
        Company cached = companyCache.get();
        if (cached != null) {
            return cached;
        }

        UserSession session = getUserSession();
        if (session == null || session.getActiveCompany() == null) {
            return null;
        }

        Company company = staticCompanyRepository
                .findByObjectId(session.getActiveCompany())
                .orElse(null);

        if (company != null) {
            companyCache.set(company);
        }

        return company;
    }

    /** Get active company ID */
    public static String getActiveCompanyId() {
        UserSession session = getUserSession();
        return (session != null) ? session.getActiveCompany() : null;
    }

    /** Check if current user has an active company */
    public static boolean hasActiveCompany() {
        return getActiveCompanyId() != null;
    }

    // 🧹 ===================== Cleanup =====================

    /** Clear per-request cache (called at end of each request) */
    public static void clearRequestCache() {
        companyCache.remove();
    }

    // 📅 ===================== Date Formatting Utilities =====================

    

    // 💰 ===================== Number Formatting & Thai Spelling =====================

    

 // ⚙️ ===================== Configuration Value Retrieval =====================

    /**
     * Get ConfigurationValue by groupId and configKey
     * 
     * @param groupId The configuration group ID (e.g., "OM", "CF")
     * @param configKey The configuration key (transactionId in ConfigurationValue)
     * @return ConfigurationValue entity or null if not found
     */
    public static ConfigurationValue getConfigurationValue(String groupId, String configKey) {
        if (groupId == null || groupId.isEmpty() || configKey == null || configKey.isEmpty()) {
            return null;
        }
        try {
            String companyObjectId = getActiveCompanyId();
            return staticEntityManager.createQuery(
                    "SELECT cv FROM ConfigurationValue cv " +
                    "JOIN cv.configurationGroup cg " +
                    "WHERE cv.company.objectId = :companyObjectId " +
                    "AND cg.transactionId = :groupId " +
                    "AND cv.transactionId = :configKey",
                    ConfigurationValue.class)
                    .setParameter("companyObjectId", companyObjectId)
                    .setParameter("groupId", groupId)
                    .setParameter("configKey", configKey)
                    .setMaxResults(1)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.out.println("⚠️ Could not load ConfigurationValue: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get configuration string value
     * 
     * @param groupId The configuration group ID
     * @param configKey The configuration key
     * @param defaultValue Default value if not found
     * @return String value or default
     */
    public static String getConfigValueString(String groupId, String configKey, String defaultValue) {
        ConfigurationValue config = getConfigurationValue(groupId, configKey);
        if (config != null && config.getValueString() != null) {
            return config.getValueString();
        }
        return defaultValue;
    }

    /**
     * Get configuration string value (no default)
     * 
     * @param groupId The configuration group ID
     * @param configKey The configuration key
     * @return String value or null
     */
    public static String getConfigValueString(String groupId, String configKey) {
        return getConfigValueString(groupId, configKey, null);
    }

    /**
     * Get configuration integer value
     * 
     * @param groupId The configuration group ID
     * @param configKey The configuration key
     * @param defaultValue Default value if not found
     * @return Integer value or default
     */
    public static Integer getConfigValueInteger(String groupId, String configKey, Integer defaultValue) {
        ConfigurationValue config = getConfigurationValue(groupId, configKey);
        if (config != null && config.getValueInteger() != null) {
            return config.getValueInteger();
        }
        return defaultValue;
    }

    /**
     * Get configuration double value
     * 
     * @param groupId The configuration group ID
     * @param configKey The configuration key
     * @param defaultValue Default value if not found
     * @return Double value or default
     */
    public static Double getConfigValueDouble(String groupId, String configKey, Double defaultValue) {
        ConfigurationValue config = getConfigurationValue(groupId, configKey);
        if (config != null && config.getValueDouble() != null) {
            return config.getValueDouble();
        }
        return defaultValue;
    }

    /**
     * Get configuration boolean value
     * 
     * @param groupId The configuration group ID
     * @param configKey The configuration key
     * @param defaultValue Default value if not found
     * @return Boolean value or default
     */
    public static Boolean getConfigValueBoolean(String groupId, String configKey, Boolean defaultValue) {
        ConfigurationValue config = getConfigurationValue(groupId, configKey);
        if (config != null) {
            // Check valueBoolean first
            if (config.getValueBoolean() != null) {
                return config.getValueBoolean();
            }
            // Fallback to valueString
            if (config.getValueString() != null) {
                String value = config.getValueString().toLowerCase();
                return "true".equals(value) || "1".equals(value) || "yes".equals(value);
            }
        }
        return defaultValue;
    }

    // 🔍 ===================== Entity Lookup by ID =====================
    
    /**
     * Get TransactionSource by transactionId
     */
    public static TransactionSource getTransactionSourceById(String transactionId) {
        if (transactionId == null || transactionId.isEmpty()) {
            return null;
        }
        try {
            String companyObjectId = getActiveCompanyId();
            return staticEntityManager.createQuery(
                    "SELECT ts FROM TransactionSource ts " +
                    "WHERE ts.company.objectId = :companyObjectId " +
                    "AND ts.transactionId = :transactionId",
                    TransactionSource.class)
                    .setParameter("companyObjectId", companyObjectId)
                    .setParameter("transactionId", transactionId)
                    .setMaxResults(1)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.out.println("⚠️ Could not load TransactionSource: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get TransactionType by transactionId
     */
    public static TransactionType getTransactionTypeById(String transactionId) {
        if (transactionId == null || transactionId.isEmpty()) {
            return null;
        }
        try {
            String companyObjectId = getActiveCompanyId();
            return staticEntityManager.createQuery(
                    "SELECT tt FROM TransactionType tt " +
                    "WHERE tt.company.objectId = :companyObjectId " +
                    "AND tt.transactionId = :transactionId",
                    TransactionType.class)
                    .setParameter("companyObjectId", companyObjectId)
                    .setParameter("transactionId", transactionId)
                    .setMaxResults(1)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.out.println("⚠️ Could not load TransactionType: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get VAT by transactionId
     */
    public static Vat getVatById(String transactionId) {
        if (transactionId == null || transactionId.isEmpty()) {
            return null;
        }
        try {
            String companyObjectId = getActiveCompanyId();
            return staticEntityManager.createQuery(
                    "SELECT v FROM Vat v " +
                    "WHERE v.company.objectId = :companyObjectId " +
                    "AND v.transactionId = :transactionId",
                    Vat.class)
                    .setParameter("companyObjectId", companyObjectId)
                    .setParameter("transactionId", transactionId)
                    .setMaxResults(1)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.out.println("⚠️ Could not load VAT: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get Account by transactionId
     */
    public static Account getAccountById(String transactionId) {
        if (transactionId == null || transactionId.isEmpty()) {
            return null;
        }
        try {
            String companyObjectId = getActiveCompanyId();
            return staticEntityManager.createQuery(
                    "SELECT a FROM Account a " +
                    "WHERE a.company.objectId = :companyObjectId " +
                    "AND a.transactionId = :transactionId",
                    Account.class)
                    .setParameter("companyObjectId", companyObjectId)
                    .setParameter("transactionId", transactionId)
                    .setMaxResults(1)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.out.println("⚠️ Could not load Account: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get SalesTeam by transactionId
     */
    public static SalesTeam getSalesTeamById(String transactionId) {
        if (transactionId == null || transactionId.isEmpty()) {
            return null;
        }
        try {
            String companyObjectId = getActiveCompanyId();
            return staticEntityManager.createQuery(
                    "SELECT st FROM SalesTeam st " +
                    "WHERE st.company.objectId = :companyObjectId " +
                    "AND st.transactionId = :transactionId",
                    SalesTeam.class)
                    .setParameter("companyObjectId", companyObjectId)
                    .setParameter("transactionId", transactionId)
                    .setMaxResults(1)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.out.println("⚠️ Could not load SalesTeam: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get SalesPerson by transactionId
     */
    public static SalesPerson getSalesPersonById(String transactionId) {
        if (transactionId == null || transactionId.isEmpty()) {
            return null;
        }
        try {
            String companyObjectId = getActiveCompanyId();
            return staticEntityManager.createQuery(
                    "SELECT sp FROM SalesPerson sp " +
                    "WHERE sp.company.objectId = :companyObjectId " +
                    "AND sp.transactionId = :transactionId",
                    SalesPerson.class)
                    .setParameter("companyObjectId", companyObjectId)
                    .setParameter("transactionId", transactionId)
                    .setMaxResults(1)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.out.println("⚠️ Could not load SalesPerson: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get SalesPerson by User ID (transactionId)
     * @param userId - User.transactionId (username)
     */
    public static SalesPerson getSalesPersonByUserId(String userId) {
        if (userId == null || userId.isEmpty()) {
            return null;
        }
        try {
            String companyObjectId = getActiveCompanyId();
            return staticEntityManager.createQuery(
                    "SELECT sp FROM SalesPerson sp " +
                    "WHERE sp.company.objectId = :companyObjectId " +
                    "AND sp.user.transactionId = :userId",
                    SalesPerson.class)
                    .setParameter("companyObjectId", companyObjectId)
                    .setParameter("userId", userId)
                    .setMaxResults(1)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.out.println("⚠️ Could not load SalesPerson by userId: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Get Warehouse by transactionId
     */
    public static Warehouse getWarehouseById(String transactionId) {
        if (transactionId == null || transactionId.isEmpty()) {
            return null;
        }
        try {
            String companyObjectId = getActiveCompanyId();
            return staticEntityManager.createQuery(
                    "SELECT w FROM Warehouse w " +
                    "WHERE w.company.objectId = :companyObjectId " +
                    "AND w.transactionId = :transactionId",
                    Warehouse.class)
                    .setParameter("companyObjectId", companyObjectId)
                    .setParameter("transactionId", transactionId)
                    .setMaxResults(1)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.out.println("⚠️ Could not load Warehouse: " + e.getMessage());
            return null;
        }
    }

 // 🏭 ===================== Warehouse Utilities =====================

    /**
     * Get default warehouse for a user
     * Looks up user's "Active Warehouse" property, falls back to "MAIN_WAREHOUSE"
     * 
     * @param user User entity
     * @return Warehouse entity or null if not found
     */
    public static Warehouse getDefaultWarehouseByUser(User user) {
        if (user == null) {
            System.out.println("⚠️ getDefaultWarehouseByUser: user is null");
            return getWarehouseById("MAIN_WAREHOUSE");
        }
        
        System.out.println("🏭 getDefaultWarehouseByUser user=" + user.getObjectId());
        
        // Get user's active warehouse property
        PropertiesValue propertiesValue = getPropertiesValueByDescription(
            "User", 
            "Active Warehouse", 
            user.getObjectId()
        );
        
        String warehouseId = (propertiesValue == null) ? null : propertiesValue.getFieldString();
        
        if (warehouseId != null && !warehouseId.isEmpty()) {
            // Try to get user's preferred warehouse
            Warehouse warehouse = getWarehouseById(warehouseId);
            if (warehouse != null) {
                System.out.println("✅ Found user's active warehouse: " + warehouseId);
                return warehouse;
            }
            System.out.println("⚠️ User's active warehouse not found: " + warehouseId + ", using MAIN_WAREHOUSE");
        }
        
        // Fallback to main warehouse
        Warehouse warehouse = getWarehouseById("MAIN_WAREHOUSE");
        if (warehouse == null) {
            System.out.println("⚠️ MAIN_WAREHOUSE not found!");
        }
        return warehouse;
    }

    /**
     * Get default warehouse for current logged-in user
     * 
     * @return Warehouse entity or null if not found
     */
    public static Warehouse getDefaultWarehouseForCurrentUser() {
        String username = getUserName();
        if (username == null) {
            System.out.println("⚠️ getDefaultWarehouseForCurrentUser: no user logged in");
            return getWarehouseById("MAIN_WAREHOUSE");
        }
        
        User user = getUserById(username);
        if (user == null) {
            System.out.println("⚠️ getDefaultWarehouseForCurrentUser: user not found: " + username);
            return getWarehouseById("MAIN_WAREHOUSE");
        }
        
        return getDefaultWarehouseByUser(user);
    }
    
 // 💰 ===================== VAT Utilities =====================

    /**
     * Get default VAT from configuration
     * Reads "CF" -> "VAT_DEFAULT" configuration value
     * 
     * @return Default Vat entity or null if not found
     */
    public static Vat getDefaultVat() {
        try {
            // Get VAT_DEFAULT configuration
            ConfigurationValue configurationValue = getConfigurationValue("CF", "VAT_DEFAULT");
            
            if (configurationValue == null) {
                System.out.println("⚠️ getDefaultVat: VAT_DEFAULT configuration not found");
                return null;
            }
            
            String vatId = configurationValue.getValueString();
            
            if (vatId == null || vatId.isEmpty()) {
                System.out.println("⚠️ getDefaultVat: VAT_DEFAULT configuration has no value");
                return null;
            }
            
            // Get VAT by transactionId
            Vat vat = getVatById(vatId);
            
            if (vat == null) {
                System.out.println("⚠️ getDefaultVat: VAT not found with id: " + vatId);
                return null;
            }
            
            System.out.println("✅ getDefaultVat: " + vat.getTransactionId() + " - " + vat.getDescription());
            return vat;
            
        } catch (Exception e) {
            System.out.println("⚠️ getDefaultVat error: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get default VAT rate (percentage)
     * 
     * @return VAT rate as Double (e.g., 7.0 for 7%) or null if not found
     */
    public static Double getDefaultVatRate() {
        Vat vat = getDefaultVat();
        if (vat != null && vat.getRate() != null) {
            return vat.getRate();
        }
        return null;
    }

    /**
     * Get default VAT or fallback to a specific VAT
     * 
     * @param fallbackVatId Fallback VAT transactionId if default not found
     * @return Vat entity or null if neither found
     */
    public static Vat getDefaultVatOrFallback(String fallbackVatId) {
        Vat vat = getDefaultVat();
        if (vat != null) {
            return vat;
        }
        
        if (fallbackVatId != null && !fallbackVatId.isEmpty()) {
            System.out.println("⚠️ Default VAT not found, using fallback: " + fallbackVatId);
            return getVatById(fallbackVatId);
        }
        
        return null;
    }    
   
    /**
     * Get default VAT included type from configuration
     * Reads "TAX" -> "VAT_INCLUDED_TYPE_DEFAULT" configuration value
     * 
     * VAT Included Types:
     * - 0 = VAT Excluded (price + VAT)
     * - 1 = VAT Included (price includes VAT)
     * 
     * @return Integer value (0 or 1), defaults to 0 if not configured
     */
    public static int getDefaultVatIncludedType() {
        try {
            ConfigurationValue configValue = getConfigurationValue("TAX", "VAT_INCLUDED_TYPE_DEFAULT");
            
            if (configValue != null && configValue.getValueInteger() != null) {
                int value = configValue.getValueInteger();
                System.out.println("✅ getVatIncludedTypeDefault: " + value + 
                    (value == 1 ? " (VAT Included)" : " (VAT Excluded)"));
                return value;
            }
            
            System.out.println("⚠️ getVatIncludedTypeDefault: Configuration not found, using default 0 (VAT Excluded)");
            return 0;
            
        } catch (Exception e) {
            System.out.println("⚠️ getVatIncludedTypeDefault error: " + e.getMessage() + ", using default 0");
            return 0;
        }
    }

    /**
     * Get VAT included type with custom fallback
     * 
     * @param defaultValue Fallback value if configuration not found
     * @return Integer value (0 or 1)
     */
    public static int getVatIncludedType(int defaultValue) {
        try {
            ConfigurationValue configValue = getConfigurationValue("TAX", "VAT_INCLUDED_TYPE_DEFAULT");
            
            if (configValue != null && configValue.getValueInteger() != null) {
                return configValue.getValueInteger();
            }
            
            System.out.println("⚠️ getVatIncludedType: Configuration not found, using custom default " + defaultValue);
            return defaultValue;
            
        } catch (Exception e) {
            System.out.println("⚠️ getVatIncludedType error: " + e.getMessage() + ", using default " + defaultValue);
            return defaultValue;
        }
    }
    
    /**
     * Get MasterItem by masterItemGroupId and masterItemId
     * @param masterItemGroupId - MasterItemGroup.transactionId (not objectId)
     * @param masterItemId - MasterItem.transactionId
     */
    public static MasterItem getMasterItemById(String masterItemGroupId, String masterItemId) {
        if (masterItemGroupId == null || masterItemGroupId.isEmpty() || 
            masterItemId == null || masterItemId.isEmpty()) {
            return null;
        }
        try {
            String companyObjectId = getActiveCompanyId();
            return staticEntityManager.createQuery(
                    "SELECT mi FROM MasterItem mi " +
                    "JOIN mi.masterItemGroup mig " +
                    "WHERE mi.company.objectId = :companyObjectId " +
                    "AND mig.transactionId = :masterItemGroupId " +
                    "AND mi.transactionId = :masterItemId",
                    MasterItem.class)
                    .setParameter("companyObjectId", companyObjectId)
                    .setParameter("masterItemGroupId", masterItemGroupId)
                    .setParameter("masterItemId", masterItemId)
                    .setMaxResults(1)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.out.println("⚠️ Could not load MasterItem: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get User by username
     */
    public static User getUserById(String username) {
        if (username == null || username.isEmpty()) {
            return null;
        }
        try {
            String companyObjectId = getActiveCompanyId();
            
            return staticEntityManager.createQuery(
                    "SELECT u FROM User u WHERE "
            		+ " u.company.objectId = :companyObjectId " 
                    + " AND u.transactionId = :username",
                    User.class)
                    .setParameter("companyObjectId", companyObjectId)
                    .setParameter("username", username)
                    .setMaxResults(1)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.out.println("⚠️ Could not load User: " + e.getMessage());
            return null;
        }
    }

    // 🆔 ===================== Transaction ID Generation =====================

    /**
     * Generate transaction ID for given transaction type
     */
    public static String generateTransactionId(String transactionType) {
        return staticTransactionSequenceService.generateTransactionId(transactionType);
    }
    
 // 🏷️ ===================== PropertiesValue Lookup Methods =====================

    /**
     * Get PropertiesValue by objectId
     * 
     * @param propertiesValueId The PropertiesValue objectId
     * @return PropertiesValue entity or null if not found
     */
    public static PropertiesValue getPropertiesValueById(String propertiesValueId) {
        if (propertiesValueId == null || propertiesValueId.isEmpty()) {
            return null;
        }
        try {
            String companyObjectId = getActiveCompanyId();
            return staticEntityManager.createQuery(
                    "SELECT pv FROM PropertiesValue pv " +
                    "WHERE pv.company.objectId = :companyObjectId " +
                    "AND pv.objectId = :propertiesValueId",
                    PropertiesValue.class)
                    .setParameter("companyObjectId", companyObjectId)
                    .setParameter("propertiesValueId", propertiesValueId)
                    .setMaxResults(1)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.out.println("⚠️ Could not load PropertiesValue by id: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get PropertiesValue by propertiesDefinition, propertiesDefinitionDetail, and sourceObjectId
     * 
     * @param propertiesDefinitionId PropertiesDefinition objectId
     * @param propertiesDefinitionDetailId PropertiesDefinitionDetail objectId
     * @param sourceObjectId Source object ID
     * @return PropertiesValue entity or null if not found
     */
    public static PropertiesValue getPropertiesValueBy(
            String propertiesDefinitionId, 
            String propertiesDefinitionDetailId, 
            String sourceObjectId) {
        
        if (propertiesDefinitionId == null || propertiesDefinitionId.isEmpty() ||
            propertiesDefinitionDetailId == null || propertiesDefinitionDetailId.isEmpty() ||
            sourceObjectId == null || sourceObjectId.isEmpty()) {
            return null;
        }
        
        try {
            String companyObjectId = getActiveCompanyId();
            return staticEntityManager.createQuery(
                    "SELECT pv FROM PropertiesValue pv " +
                    "WHERE pv.company.objectId = :companyObjectId " +
                    "AND pv.propertiesDefinition.objectId = :propertiesDefinitionId " +
                    "AND pv.propertiesDefinitionDetail.objectId = :propertiesDefinitionDetailId " +
                    "AND pv.sourceObjectId = :sourceObjectId",
                    PropertiesValue.class)
                    .setParameter("companyObjectId", companyObjectId)
                    .setParameter("propertiesDefinitionId", propertiesDefinitionId)
                    .setParameter("propertiesDefinitionDetailId", propertiesDefinitionDetailId)
                    .setParameter("sourceObjectId", sourceObjectId)
                    .setMaxResults(1)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.out.println("⚠️ Could not load PropertiesValue: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get PropertiesValue by propertiesDefinition, propertiesDefinitionDetail description, and sourceObjectId
     * 
     * @param propertiesDefinitionId PropertiesDefinition objectId
     * @param propertiesDefinitionDetailDescription PropertiesDefinitionDetail description
     * @param sourceObjectId Source object ID
     * @return PropertiesValue entity or null if not found
     */
    public static PropertiesValue getPropertiesValueByDescription(
            String propertiesDefinitionId, 
            String propertiesDefinitionDetailDescription, 
            String sourceObjectId) {
        
        if (propertiesDefinitionId == null || propertiesDefinitionId.isEmpty() ||
            propertiesDefinitionDetailDescription == null || propertiesDefinitionDetailDescription.isEmpty() ||
            sourceObjectId == null || sourceObjectId.isEmpty()) {
            return null;
        }
        
        try {
            String companyObjectId = getActiveCompanyId();
            return staticEntityManager.createQuery(
                    "SELECT pv FROM PropertiesValue pv " +
                    "WHERE pv.company.objectId = :companyObjectId " +
                    "AND pv.propertiesDefinition.objectId = :propertiesDefinitionId " +
                    "AND pv.propertiesDefinitionDetail.description = :propertiesDefinitionDetailDescription " +
                    "AND pv.sourceObjectId = :sourceObjectId",
                    PropertiesValue.class)
                    .setParameter("companyObjectId", companyObjectId)
                    .setParameter("propertiesDefinitionId", propertiesDefinitionId)
                    .setParameter("propertiesDefinitionDetailDescription", propertiesDefinitionDetailDescription)
                    .setParameter("sourceObjectId", sourceObjectId)
                    .setMaxResults(1)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.out.println("⚠️ Could not load PropertiesValue by description: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get all PropertiesValues for a given source object
     * 
     * @param sourceObjectId Source object ID
     * @return List of PropertiesValue entities
     */
    public static List<PropertiesValue> getPropertiesValuesBySourceObjectId(String sourceObjectId) {
        if (sourceObjectId == null || sourceObjectId.isEmpty()) {
            return new ArrayList<>();
        }
        
        try {
            String companyObjectId = getActiveCompanyId();
            return staticEntityManager.createQuery(
                    "SELECT pv FROM PropertiesValue pv " +
                    "WHERE pv.company.objectId = :companyObjectId " +
                    "AND pv.sourceObjectId = :sourceObjectId " +
                    "ORDER BY pv.propertiesDefinitionDetail.sequence",
                    PropertiesValue.class)
                    .setParameter("companyObjectId", companyObjectId)
                    .setParameter("sourceObjectId", sourceObjectId)
                    .getResultList();
        } catch (Exception e) {
            System.out.println("⚠️ Could not load PropertiesValues by sourceObjectId: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Get all PropertiesValues for a given PropertiesDefinition and source object
     * 
     * @param propertiesDefinitionId PropertiesDefinition objectId
     * @param sourceObjectId Source object ID
     * @return List of PropertiesValue entities
     */
    public static List<PropertiesValue> getPropertiesValuesByDefinition(
            String propertiesDefinitionId, 
            String sourceObjectId) {
        
        if (propertiesDefinitionId == null || propertiesDefinitionId.isEmpty() ||
            sourceObjectId == null || sourceObjectId.isEmpty()) {
            return new ArrayList<>();
        }
        
        try {
            String companyObjectId = getActiveCompanyId();
            return staticEntityManager.createQuery(
                    "SELECT pv FROM PropertiesValue pv " +
                    "WHERE pv.company.objectId = :companyObjectId " +
                    "AND pv.propertiesDefinition.objectId = :propertiesDefinitionId " +
                    "AND pv.sourceObjectId = :sourceObjectId " +
                    "ORDER BY pv.propertiesDefinitionDetail.sequence",
                    PropertiesValue.class)
                    .setParameter("companyObjectId", companyObjectId)
                    .setParameter("propertiesDefinitionId", propertiesDefinitionId)
                    .setParameter("sourceObjectId", sourceObjectId)
                    .getResultList();
        } catch (Exception e) {
            System.out.println("⚠️ Could not load PropertiesValues by definition: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
 // 🔄 ===================== Workflow Utilities =====================

    /**
     * Get WorkflowDefinition by transactionId
     * 
     * @param workflowDefinitionId WorkflowDefinition transactionId
     * @return WorkflowDefinition entity or null if not found
     */
    public static WorkflowDefinition getWorkflowDefinitionById(String workflowDefinitionId) {
        if (workflowDefinitionId == null || workflowDefinitionId.isEmpty()) {
            return null;
        }
        try {
            String companyObjectId = getActiveCompanyId();
            return staticEntityManager.createQuery(
                    "SELECT wd FROM WorkflowDefinition wd " +
                    "WHERE wd.company.objectId = :companyObjectId " +
                    "AND wd.transactionId = :workflowDefinitionId",
                    WorkflowDefinition.class)
                    .setParameter("companyObjectId", companyObjectId)
                    .setParameter("workflowDefinitionId", workflowDefinitionId)
                    .setMaxResults(1)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.out.println("⚠️ Could not load WorkflowDefinition: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get WorkflowState by WorkflowDefinition and transactionId
     * 
     * @param workflowDefinition WorkflowDefinition entity
     * @param workflowStateId WorkflowState transactionId
     * @return WorkflowState entity or null if not found
     */
    public static WorkflowState getWorkflowStateById(WorkflowDefinition workflowDefinition, String workflowStateId) {
        if (workflowDefinition == null || workflowStateId == null || workflowStateId.isEmpty()) {
            return null;
        }
        try {
            String companyObjectId = getActiveCompanyId();
            return staticEntityManager.createQuery(
                    "SELECT ws FROM WorkflowState ws " +
                    "WHERE ws.company.objectId = :companyObjectId " +
                    "AND ws.transactionId = :workflowStateId " +
                    "AND ws.workflowDefinition.objectId = :workflowDefinitionObjectId",
                    WorkflowState.class)
                    .setParameter("companyObjectId", companyObjectId)
                    .setParameter("workflowStateId", workflowStateId)
                    .setParameter("workflowDefinitionObjectId", workflowDefinition.getObjectId())
                    .setMaxResults(1)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.out.println("⚠️ Could not load WorkflowState: " + e.getMessage());
            return null;
        }
    }
    
}