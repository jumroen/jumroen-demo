package demo.jumroen.myapp.common;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.Date;

//	  "transactionId": "ACC",
//	  "accountName:like": "Shop",
//	  "balance:gt": "1000",
//	  "entryDate:between": "2025-01-01,2025-12-31",
//	  "account.transactionId": "CUST001"
//    "sort": "transactionDate:desc,transactionId:asc"
	
//With sorting
/*
const filters = {
"assignedToSalesTeam.transactionId": "TeamA",
"totalAmount:gte": "10000",
"sort": "transactionDate:desc,transactionId:asc"
};

//With IN operator
const filters = {
"transactionType.transactionId:in": "TYPE1,TYPE2,TYPE3"
};

//With NOT NULL
const filters = {
"workflowTransaction:notnull": "true"
};

// ✅ React date range filter (from FormListControl.js)
const filters = {
"entryDate:gte": "2024-11-26",           // from date
"entryDate:lte": "2024-12-26",           // to date
"fromWarehouse.transactionId:eq": "WH001",
"assignedToSalesTeam.transactionId:eq": "TEAM-A",
"workflowTransaction.currentWorkflowState.transactionId:eq": "APPROVED"
};
*/
	
/**
 * 🔹 DynamicQueryHelper
 * ใช้สร้าง dynamic JPQL query สำหรับการค้นหาที่ flexible
 * รองรับ:
 *  - field ปกติ (เช่น transactionId)
 *  - nested field (เช่น account.transactionId, workflowTransaction.currentWorkflowState.transactionId)
 *  - operator (eq, ne, like, gt, gte, lt, lte, between, in, isnull, notnull/isnotnull)
 *  - dynamic sorting (sort parameter)
 *  - pageable results
 *  - React FormListControl date range filters
 */
@Component
public class DynamicQueryHelper {

    private static EntityManagerFactory emf;	
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final String DEFAULT_SORT_FIELD = "entryDate";
    private static final String DEFAULT_SORT_DIRECTION = "desc";
    
    // ✅ Multiple date formats to try when parsing React date inputs
    private static final DateTimeFormatter[] DATE_FORMATS = {
        DateTimeFormatter.ofPattern("yyyy-MM-dd"),
        DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"),
        DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS"),
        DateTimeFormatter.ofPattern("dd/MM/yyyy"),
        DateTimeFormatter.ofPattern("dd-MM-yyyy")
    };
    
    private static final DateTimeFormatter[] DATETIME_FORMATS = {
        DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"),
        DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'"),
        DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS"),
        DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"),
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"),
        DateTimeFormatter.ofPattern("yyyy-MM-dd")
    };

    public static void init(EntityManagerFactory factory) {
        emf = factory;
    }
    
    /**
     * 🔸 Query แบบ Pageable - Parallel Execution
     */
    public static <T> Page<T> enquiry(
            EntityManager em,
            Class<T> entityClass,
            Map<String, String> filters,
            Pageable pageable,
            String companyObjectId) {

        CriteriaBuilder cb = em.getCriteriaBuilder();
        
        // Build data query
        CriteriaQuery<T> dataQuery = cb.createQuery(entityClass);
        Root<T> dataRoot = dataQuery.from(entityClass);
        List<Predicate> dataPredicates = buildPredicates(filters, cb, dataRoot, companyObjectId);
        dataQuery.where(dataPredicates.toArray(new Predicate[0]));
        
        List<Order> orders = buildOrderList(filters, cb, dataRoot);
        if (!orders.isEmpty()) {
            dataQuery.orderBy(orders);
        }
        
        // Build count query
        CriteriaQuery<Long> countQuery = cb.createQuery(Long.class);
        Root<T> countRoot = countQuery.from(entityClass);
        List<Predicate> countPredicates = buildPredicates(filters, cb, countRoot, companyObjectId);
        countQuery.select(cb.count(countRoot));
        countQuery.where(countPredicates.toArray(new Predicate[0]));
        
        // Execute both queries
        TypedQuery<Long> countTypedQuery = em.createQuery(countQuery);
        TypedQuery<T> dataTypedQuery = em.createQuery(dataQuery);
        
        dataTypedQuery.setFirstResult((int) pageable.getOffset());
        dataTypedQuery.setMaxResults(pageable.getPageSize());
        
        // Execute count and data query
        long total = countTypedQuery.getSingleResult();
        List<T> results = dataTypedQuery.getResultList();

        return new PageImpl<>(results, pageable, total);
    }

    /**
     * 🔸 Query แบบ list (ไม่แบ่งหน้า)
     */
    public static <T> List<T> enquiryList(
            EntityManager em,
            Class<T> entityClass,
            Map<String, String> filters,
            String companyObjectId) {

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(entityClass);
        Root<T> root = cq.from(entityClass);

        List<Predicate> predicates = buildPredicates(filters, cb, root, companyObjectId);
        cq.where(predicates.toArray(new Predicate[0]));
        
        List<Order> orders = buildOrderList(filters, cb, root);
        if (!orders.isEmpty()) {
            cq.orderBy(orders);
        }

        TypedQuery<T> query = em.createQuery(cq);
        return query.getResultList();
    }
    
    /**
     * 🔸 Query แบบ list with max results
     */
    public static <T> List<T> enquiryList(
            EntityManager em,
            Class<T> entityClass,
            Map<String, String> filters,
            String companyObjectId,
            int maxResults) {

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(entityClass);
        Root<T> root = cq.from(entityClass);

        List<Predicate> predicates = buildPredicates(filters, cb, root, companyObjectId);
        cq.where(predicates.toArray(new Predicate[0]));
        
        List<Order> orders = buildOrderList(filters, cb, root);
        if (!orders.isEmpty()) {
            cq.orderBy(orders);
        }

        TypedQuery<T> query = em.createQuery(cq);
        query.setMaxResults(maxResults);
        return query.getResultList();
    }

    /**
     * 🔸 สร้าง Predicates จาก filters
     */
    private static <T> List<Predicate> buildPredicates(
            Map<String, String> filters,
            CriteriaBuilder cb,
            Root<T> root,
            String companyObjectId) {

        List<Predicate> predicates = new ArrayList<>();

        // ✅ Default: filter ตาม companyObjectId
        if (companyObjectId != null && hasField(root, "company")) {
            predicates.add(cb.equal(root.get("company").get("objectId"), companyObjectId));
        }

        if (filters != null) {
            for (Map.Entry<String, String> entry : filters.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();

                if (value == null || value.isEmpty()) continue;
                
                // Skip pagination and sort params
                if ("page".equalsIgnoreCase(key) || 
                    "size".equalsIgnoreCase(key) || 
                    "sort".equalsIgnoreCase(key)) continue;

                String[] parts = key.split(":");
                String fieldPath = parts[0];
                String operator = (parts.length > 1) ? parts[1] : "like";

                // ✅ Check if the nested path exists before processing
                Path<?> path;
                try {
                    path = getPath(root, fieldPath);
                } catch (IllegalArgumentException e) {
                    // Path doesn't exist, skip this filter
                    System.out.println("⚠️ Skipping filter - path not found: " + fieldPath);
                    continue;
                }

                try {
                    addPredicate(predicates, cb, path, operator, value);
                } catch (Exception e) {
                    System.out.println("⚠️ Error processing filter " + key + ": " + e.getMessage());
                }
            }
        }

        return predicates;
    }
    
    /**
     * 🔸 เพิ่ม Predicate ตาม operator
     */
    private static void addPredicate(
            List<Predicate> predicates,
            CriteriaBuilder cb,
            Path<?> path,
            String operator,
            String value) {
        
        Class<?> javaType = path.getJavaType();
        
        switch (operator.toLowerCase()) {
            case "eq":
                if (isNumericType(javaType)) {
                    predicates.add(cb.equal(path, parseNumber(value, javaType)));
                } else if (BigDecimal.class.equals(javaType)) {
                    predicates.add(cb.equal(path, new BigDecimal(value)));
                } else {
                    predicates.add(cb.equal(path, value));
                }
                break;
                
            case "ne":
                if (isNumericType(javaType)) {
                    predicates.add(cb.notEqual(path, parseNumber(value, javaType)));
                } else if (BigDecimal.class.equals(javaType)) {
                    predicates.add(cb.notEqual(path, new BigDecimal(value)));
                } else {
                    predicates.add(cb.notEqual(path, value));
                }
                break;
                
            case "gt":
            case "gte":
                handleGreaterThan(predicates, cb, path, value, javaType, "gte".equals(operator.toLowerCase()));
                break;
                
            case "lt":
            case "lte":
                handleLessThan(predicates, cb, path, value, javaType, "lte".equals(operator.toLowerCase()));
                break;
                
            case "between":
                handleBetween(predicates, cb, path, value, javaType);
                break;
                
            case "in":
                handleIn(predicates, cb, path, value, javaType);
                break;
                
            case "isnull":
                // ✅ Support both "isnull" with any value and just checking for null
                if ("true".equalsIgnoreCase(value) || "1".equals(value) || value.isEmpty()) {
                    predicates.add(cb.isNull(path));
                }
                break;
                
            case "notnull":
            case "isnotnull":  // ✅ Added alias for React compatibility
                if ("true".equalsIgnoreCase(value) || "1".equals(value) || value.isEmpty()) {
                    predicates.add(cb.isNotNull(path));
                }
                break;
                
            case "like":
            default: // like
                if (String.class.equals(javaType)) {
                    predicates.add(cb.like(cb.lower(path.as(String.class)), "%" + value.toLowerCase() + "%"));
                } else {
                    predicates.add(cb.equal(path, value));
                }
        }
    }
    
    /**
     * 🔸 Handle Greater Than comparisons
     * ✅ Enhanced with better date parsing for React date inputs
     */
    private static void handleGreaterThan(
            List<Predicate> predicates,
            CriteriaBuilder cb,
            Path<?> path,
            String value,
            Class<?> javaType,
            boolean orEqual) {
        
        if (isNumericType(javaType)) {
            Number num = parseNumber(value, javaType);
            if (orEqual) {
                predicates.add(cb.ge(path.as(Number.class), num));
            } else {
                predicates.add(cb.gt(path.as(Number.class), num));
            }
        } else if (BigDecimal.class.equals(javaType)) {
            BigDecimal num = new BigDecimal(value);
            if (orEqual) {
                predicates.add(cb.greaterThanOrEqualTo(path.as(BigDecimal.class), num));
            } else {
                predicates.add(cb.greaterThan(path.as(BigDecimal.class), num));
            }
        } else if (LocalDate.class.equals(javaType)) {
            LocalDate d = parseLocalDate(value);
            if (orEqual) {
                predicates.add(cb.greaterThanOrEqualTo(path.as(LocalDate.class), d));
            } else {
                predicates.add(cb.greaterThan(path.as(LocalDate.class), d));
            }
        } else if (LocalDateTime.class.equals(javaType)) {
            LocalDateTime dt = parseLocalDateTime(value);
            if (orEqual) {
                predicates.add(cb.greaterThanOrEqualTo(path.as(LocalDateTime.class), dt));
            } else {
                predicates.add(cb.greaterThan(path.as(LocalDateTime.class), dt));
            }
        } else if (Date.class.isAssignableFrom(javaType)) {
            // ✅ Parse date with multiple format support
            Date date = parseSqlDate(value);
            if (orEqual) {
                predicates.add(cb.greaterThanOrEqualTo(path.as(Date.class), date));
            } else {
                predicates.add(cb.greaterThan(path.as(Date.class), date));
            }
        } else if (String.class.equals(javaType)) {
            if (orEqual) {
                predicates.add(cb.greaterThanOrEqualTo(path.as(String.class), value));
            } else {
                predicates.add(cb.greaterThan(path.as(String.class), value));
            }
        }
    }
    
    /**
     * 🔸 Handle Less Than comparisons
     * ✅ Enhanced with better date parsing for React date inputs
     */
    private static void handleLessThan(
            List<Predicate> predicates,
            CriteriaBuilder cb,
            Path<?> path,
            String value,
            Class<?> javaType,
            boolean orEqual) {
        
        if (isNumericType(javaType)) {
            Number num = parseNumber(value, javaType);
            if (orEqual) {
                predicates.add(cb.le(path.as(Number.class), num));
            } else {
                predicates.add(cb.lt(path.as(Number.class), num));
            }
        } else if (BigDecimal.class.equals(javaType)) {
            BigDecimal num = new BigDecimal(value);
            if (orEqual) {
                predicates.add(cb.lessThanOrEqualTo(path.as(BigDecimal.class), num));
            } else {
                predicates.add(cb.lessThan(path.as(BigDecimal.class), num));
            }
        } else if (LocalDate.class.equals(javaType)) {
            LocalDate d = parseLocalDate(value);
            if (orEqual) {
                predicates.add(cb.lessThanOrEqualTo(path.as(LocalDate.class), d));
            } else {
                predicates.add(cb.lessThan(path.as(LocalDate.class), d));
            }
        } else if (LocalDateTime.class.equals(javaType)) {
            LocalDateTime dt = parseLocalDateTime(value);
            if (orEqual) {
                predicates.add(cb.lessThanOrEqualTo(path.as(LocalDateTime.class), dt));
            } else {
                predicates.add(cb.lessThan(path.as(LocalDateTime.class), dt));
            }
        } else if (Date.class.isAssignableFrom(javaType)) {
            // ✅ Parse date with multiple format support
            Date date = parseSqlDate(value);
            // ✅ For LTE on dates, add end of day to include the whole day
            if (orEqual && value.length() == 10) { // yyyy-MM-dd format
                // Set to end of day (23:59:59.999)
                Calendar cal = Calendar.getInstance();
                cal.setTime(date);
                cal.set(Calendar.HOUR_OF_DAY, 23);
                cal.set(Calendar.MINUTE, 59);
                cal.set(Calendar.SECOND, 59);
                cal.set(Calendar.MILLISECOND, 999);
                date = cal.getTime();
            }
            if (orEqual) {
                predicates.add(cb.lessThanOrEqualTo(path.as(Date.class), date));
            } else {
                predicates.add(cb.lessThan(path.as(Date.class), date));
            }
        } else if (String.class.equals(javaType)) {
            if (orEqual) {
                predicates.add(cb.lessThanOrEqualTo(path.as(String.class), value));
            } else {
                predicates.add(cb.lessThan(path.as(String.class), value));
            }
        }
    }
    
    /**
     * 🔸 Handle Between comparisons
     */
    private static void handleBetween(
            List<Predicate> predicates,
            CriteriaBuilder cb,
            Path<?> path,
            String value,
            Class<?> javaType) {
        
        String[] values = value.split(",");
        if (values.length != 2) return;
        
        if (LocalDate.class.equals(javaType)) {
            LocalDate start = parseLocalDate(values[0].trim());
            LocalDate end = parseLocalDate(values[1].trim());
            predicates.add(cb.between(path.as(LocalDate.class), start, end));
        } else if (LocalDateTime.class.equals(javaType)) {
            LocalDateTime start = parseLocalDateTime(values[0].trim());
            LocalDateTime end = parseLocalDateTime(values[1].trim());
            predicates.add(cb.between(path.as(LocalDateTime.class), start, end));
        } else if (Date.class.isAssignableFrom(javaType)) {
            Date start = parseSqlDate(values[0].trim());
            Date end = parseSqlDate(values[1].trim());
            // Set end date to end of day
            Calendar cal = Calendar.getInstance();
            cal.setTime(end);
            cal.set(Calendar.HOUR_OF_DAY, 23);
            cal.set(Calendar.MINUTE, 59);
            cal.set(Calendar.SECOND, 59);
            cal.set(Calendar.MILLISECOND, 999);
            end = cal.getTime();
            predicates.add(cb.between(path.as(Date.class), start, end));
        } else if (isNumericType(javaType)) {
            // ✅ Use specific numeric type casting
            if (javaType == Integer.class || javaType == int.class) {
                Integer start = Integer.valueOf(values[0].trim());
                Integer end = Integer.valueOf(values[1].trim());
                predicates.add(cb.between(path.as(Integer.class), start, end));
            } else if (javaType == Long.class || javaType == long.class) {
                Long start = Long.valueOf(values[0].trim());
                Long end = Long.valueOf(values[1].trim());
                predicates.add(cb.between(path.as(Long.class), start, end));
            } else if (javaType == Float.class || javaType == float.class) {
                Float start = Float.valueOf(values[0].trim());
                Float end = Float.valueOf(values[1].trim());
                predicates.add(cb.between(path.as(Float.class), start, end));
            } else { // Double or other numeric types
                Double start = Double.valueOf(values[0].trim());
                Double end = Double.valueOf(values[1].trim());
                predicates.add(cb.between(path.as(Double.class), start, end));
            }
        } else if (BigDecimal.class.equals(javaType)) {
            BigDecimal start = new BigDecimal(values[0].trim());
            BigDecimal end = new BigDecimal(values[1].trim());
            predicates.add(cb.between(path.as(BigDecimal.class), start, end));
        } else if (String.class.equals(javaType)) {
            String start = values[0].trim();
            String end = values[1].trim();
            predicates.add(cb.between(path.as(String.class), start, end));
        }
    }
    
    /**
     * 🔸 Handle IN operator
     */
    private static void handleIn(
            List<Predicate> predicates,
            CriteriaBuilder cb,
            Path<?> path,
            String value,
            Class<?> javaType) {
        
        String[] values = value.split(",");
        CriteriaBuilder.In<Object> inClause = cb.in(path);
        
        for (String val : values) {
            val = val.trim();
            if (isNumericType(javaType)) {
                inClause.value(parseNumber(val, javaType));
            } else if (BigDecimal.class.equals(javaType)) {
                inClause.value(new BigDecimal(val));
            } else {
                inClause.value(val);
            }
        }
        
        predicates.add(inClause);
    }
    
    /**
     * 🔸 สร้าง Order List สำหรับ sorting
     * Format: "sort": "field1:asc,field2:desc"
     */
    private static <T> List<Order> buildOrderList(
            Map<String, String> filters,
            CriteriaBuilder cb,
            Root<T> root) {
        
        List<Order> orders = new ArrayList<>();
        
        if (filters != null && filters.containsKey("sort")) {
            String sortParam = filters.get("sort");
            if (sortParam != null && !sortParam.isEmpty()) {
                String[] sortFields = sortParam.split(",");
                
                for (String sortField : sortFields) {
                    String[] parts = sortField.trim().split(":");
                    String fieldPath = parts[0];
                    String direction = (parts.length > 1) ? parts[1].toLowerCase() : "asc";
                    
                    try {
                        Path<?> path = getPath(root, fieldPath);
                        if ("desc".equals(direction)) {
                            orders.add(cb.desc(path));
                        } else {
                            orders.add(cb.asc(path));
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("⚠️ Skipping sort - path not found: " + fieldPath);
                    }
                }
            }
        }
        
        // ✅ Default sort if no sort specified
        if (orders.isEmpty() && hasField(root, DEFAULT_SORT_FIELD)) {
            if ("desc".equalsIgnoreCase(DEFAULT_SORT_DIRECTION)) {
                orders.add(cb.desc(root.get(DEFAULT_SORT_FIELD)));
            } else {
                orders.add(cb.asc(root.get(DEFAULT_SORT_FIELD)));
            }
        }
        
        return orders;
    }
    
    // ========================================
    // ✅ DATE PARSING HELPERS (Enhanced for React)
    // ========================================
    
    /**
     * 🔸 Parse LocalDate with multiple format support
     */
    private static LocalDate parseLocalDate(String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Date value is empty");
        }
        
        // Remove time portion if present
        if (value.contains("T")) {
            value = value.substring(0, 10);
        }
        
        for (DateTimeFormatter fmt : DATE_FORMATS) {
            try {
                return LocalDate.parse(value, fmt);
            } catch (DateTimeParseException e) {
                // Try next format
            }
        }
        
        // Last resort: try default ISO format
        return LocalDate.parse(value);
    }
    
    /**
     * 🔸 Parse LocalDateTime with multiple format support
     */
    private static LocalDateTime parseLocalDateTime(String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("DateTime value is empty");
        }
        
        // Handle 'Z' suffix
        if (value.endsWith("Z")) {
            value = value.substring(0, value.length() - 1);
        }
        
        for (DateTimeFormatter fmt : DATETIME_FORMATS) {
            try {
                return LocalDateTime.parse(value, fmt);
            } catch (DateTimeParseException e) {
                // Try next format
            }
        }
        
        // If only date provided (no time), use start of day
        if (value.length() == 10) {
            return parseLocalDate(value).atStartOfDay();
        }
        
        // Last resort: try default ISO format
        return LocalDateTime.parse(value);
    }
    
    /**
     * 🔸 Parse java.util.Date (java.sql.Date) with multiple format support
     * ✅ This is what React sends for date range filters
     */
    private static Date parseSqlDate(String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Date value is empty");
        }
        
        // Try LocalDate parsing first (handles most React date inputs like "2024-12-26")
        try {
            LocalDate localDate = parseLocalDate(value);
            return java.sql.Date.valueOf(localDate);
        } catch (Exception e) {
            // Fall back to sql.Date.valueOf
            return java.sql.Date.valueOf(value);
        }
    }
    
    // ========================================
    // UTILITY METHODS
    // ========================================
    
    /**
     * 🔸 ตรวจสอบว่าเป็น numeric type หรือไม่
     */
    private static boolean isNumericType(Class<?> type) {
        return Number.class.isAssignableFrom(type) || 
               type == int.class || type == long.class || 
               type == double.class || type == float.class ||
               type == short.class || type == byte.class;
    }
    
    /**
     * 🔸 Parse number ตาม type
     */
    private static Number parseNumber(String value, Class<?> type) {
        if (type == Integer.class || type == int.class) {
            return Integer.valueOf(value);
        } else if (type == Long.class || type == long.class) {
            return Long.valueOf(value);
        } else if (type == Double.class || type == double.class) {
            return Double.valueOf(value);
        } else if (type == Float.class || type == float.class) {
            return Float.valueOf(value);
        } else if (type == Short.class || type == short.class) {
            return Short.valueOf(value);
        } else if (type == Byte.class || type == byte.class) {
            return Byte.valueOf(value);
        }
        return Double.valueOf(value);
    }
    
    /**
     * 🔸 ตรวจสอบว่า entity มี field นี้ไหม
     */
    private static boolean hasField(Root<?> root, String fieldName) {
        try {
            root.get(fieldName);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * 🔸 หา path จากชื่อ field (รองรับ nested เช่น account.transactionId)
     * ✅ Supports deep nesting like: workflowTransaction.currentWorkflowState.transactionId
     */
    private static Path<?> getPath(From<?, ?> root, String fieldPath) {
        String[] parts = fieldPath.split("\\.");
        Path<?> path = root;
        for (String part : parts) {
            path = path.get(part);
        }
        return path;
    }
}
