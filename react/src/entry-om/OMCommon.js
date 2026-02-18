// src/entry-om/OMCommon.js

/**
 * ================================================================================
 * SALES ISSUE CALCULATION FORMULAS SUMMARY
 * ================================================================================
 * 
 * CALCULATION FLOW:
 * -----------------
 * 1. Determine Product Price (by user level for sales, purchase price for purchases)
 * 2. Determine VAT Included Type (precedence order)
 * 3. Determine VAT Rate (check warehouse, product type, product VAT status)
 * 4. Calculate SubTotal = quantity × unitAmount
 * 5. Calculate NetTotal = subTotal - discount + transport1 + transport2
 * 6. Calculate VAT (different formula for included vs excluded)
 * 7. Calculate Total = netTotal + VAT
 * 8. Apply sign inversion (for discount/voucher products)
 * 
 * 
 * PRODUCT PRICE DETERMINATION (User-Level Pricing):
 * ==================================================
 * 
 * SALES TRANSACTIONS - Multi-Level Pricing:
 * ------------------------------------------
 * 
 * Price Level Hierarchy:
 * 1. SalesPerson.productPriceLevel (if > 0) → Use salesperson's level
 * 2. SalesTeam.productPriceLevel (if salesperson level = 0) → Inherit from team
 * 3. Product.salesUnitPrice{Level1|Level2|Level3} → Get price at level
 * 4. Product.salesUnitPrice (fallback if level price = 0) → Use default
 * 
 * Price Levels:
 *   0 = Use default price or inherit from team
 *   1 = Level 1 (e.g., wholesale) → product.salesUnitPriceLevel1
 *   2 = Level 2 (e.g., distributor) → product.salesUnitPriceLevel2
 *   3 = Level 3 (e.g., retail) → product.salesUnitPriceLevel3
 * 
 * Example Flow:
 *   User → SalesPerson (level 2) → Product Level 2 Price (90.00)
 *   If Level 2 price = 0 → Fallback to default price (100.00)
 * 
 * PURCHASE TRANSACTIONS - Simple Pricing:
 * ----------------------------------------
 * Always use: product.purchaseUnitPrice
 * No level pricing applied for purchases
 * 
 * Transaction Type Detection:
 * - Sales: Invoice, SalesIssue, SalesOrder, Quotation, SalesReturnReceive
 * - Purchase: PurchaseOrder, PurchaseReceive, PurchaseRequisition, PurchaseReceiveReturn
 * 
 * 
 * VAT INCLUDED TYPE DETERMINATION (Priority Order):
 * ==================================================
 * This follows the exact precedence from MyContext.getVatIncludedType()
 * 
 * 1. CONTAINED ENTITY VAT TYPE (HIGHEST PRIORITY)
 *    - Check parent entity (Invoice, SalesOrder, PurchaseOrder, etc.)
 *    - If containedEntityVatIncludedType > 0, use it immediately
 *    - Return: entityVatIncludedType (1 or 2)
 * 
 * 2. WAREHOUSE NO VAT STATUS
 *    - If warehouse.noVatTransactionStatus = 1
 *    - Force: vatIncludedType = 1 (VAT_EXCLUDED)
 *    - This overrides all other settings
 * 
 * 3. PRODUCT VAT INCLUDED TYPE
 *    - Sales transactions: use product.salesVatIncludedType
 *    - Purchase transactions: use product.purchaseVatIncludedType
 *    - If productVatIncludedType != 0, use it
 *    - Return: productVatIncludedType
 * 
 * 4. PRODUCT GROUP VAT INCLUDED TYPE
 *    - Sales transactions: use productGroup.salesVatIncludedType
 *    - Purchase transactions: use productGroup.purchaseVatIncludedType
 *    - If productGroupVatIncludedType != 0, use it
 *    - Return: productGroupVatIncludedType
 * 
 * 5. CONFIGURATION DEFAULT (LOWEST PRIORITY)
 *    - Use system configuration: TAX.VAT_INCLUDED_TYPE_DEFAULT
 *    - If configuration exists, use its value
 *    - If configuration is null, default to 1 (VAT_EXCLUDED)
 *    - Return: configurationValue or 1
 * 
 * Java Reference (MyContext.java):
 * ---------------------------------
 * public static int getVatIncludedType(Product product, OMEntityDetail entityDetail) {
 *     // 1. Check contained entity (parent)
 *     int containedEntityVatIncludedType = MyContext.getContainedEntityVatIncludedType(entityDetail);
 *     if (containedEntityVatIncludedType > 0) {
 *         return containedEntityVatIncludedType;
 *     }
 *     
 *     // 2. Check warehouse no VAT status
 *     Warehouse warehouse = getWarehouse(entityDetail);
 *     if (warehouse != null && warehouse.getNoVatTransactionStatus() == 1) {
 *         // Warehouse has no VAT, force excluded
 *     }
 *     
 *     // 3. Check product VAT type
 *     int productVatIncludedType = 0;
 *     if (className.contains("Purchase")) {
 *         productVatIncludedType = product.getPurchaseVatIncludedType();
 *     } else {
 *         productVatIncludedType = product.getSalesVatIncludedType();
 *     }
 *     if (productVatIncludedType != 0) {
 *         return productVatIncludedType;
 *     }
 *     
 *     // 4. Check product group VAT type
 *     int productGroupVatIncludedType = productGroup.get...VatIncludedType();
 *     if (productGroupVatIncludedType != 0) {
 *         return productGroupVatIncludedType;
 *     }
 *     
 *     // 5. Use configuration default
 *     ConfigurationValue vatIncludedTypeDefault = ...getById("TAX","VAT_INCLUDED_TYPE_DEFAULT");
 *     if (vatIncludedTypeDefault != null) {
 *         return vatIncludedTypeDefault.getValueInteger();
 *     } else {
 *         return 1; // Default to VAT_EXCLUDED
 *     }
 * }
 * 
 * 
 * VAT RATE DETERMINATION (Priority Order):
 * -----------------------------------------
 * 1. IF warehouse.noVatTransactionStatus = 1 THEN vatRate = 0, vatIncludedType = 1
 * 2. IF product.productType = 4 (VOUCHER_AFTER_VAT) THEN vatRate = 0
 * 3. IF product.calculateVATStatus = 0 THEN vatRate = 0
 * 4. ELSE use configured vatRate (default: 7)
 * 
 * 
 * VAT CALCULATION - TWO MODES:
 * =============================
 * 
 * MODE 1: VAT EXCLUDED (vatIncludedType = 1)
 * -------------------------------------------
 * Price does NOT include VAT, VAT is added on top
 * 
 * Formula:
 *   baseRatio = 100 + vatRate
 *   vatAmount = netTotal × vatRate ÷ 100
 *   totalAmount = netTotal + vatAmount
 *   productAmountNoVat = quantity × unitAmount
 *   productAmountWithVat = productAmountNoVat × baseRatio ÷ 100
 * 
 * Example (VAT 7%):
 *   netTotal = 980
 *   vatAmount = 980 × 7 ÷ 100 = 68.60
 *   totalAmount = 980 + 68.60 = 1,048.60
 * 
 * 
 * MODE 2: VAT INCLUDED (vatIncludedType = 2)
 * -------------------------------------------
 * Price INCLUDES VAT, VAT is extracted from price
 * 
 * Formula:
 *   baseRatio = 100 + vatRate
 *   vatAmount = netTotal × vatRate ÷ (100 + vatRate)
 *   netAmountNoVat = netTotal - vatAmount
 *   totalAmount = netAmountNoVat + vatAmount
 *   productAmountWithVat = quantity × unitAmountWithVat
 *   productAmountNoVat = productAmountWithVat × 100 ÷ baseRatio
 * 
 * Example (VAT 7%):
 *   netTotal = 1,048.60 (includes VAT)
 *   vatAmount = 1,048.60 × 7 ÷ 107 = 68.60
 *   netAmountNoVat = 1,048.60 - 68.60 = 980.00
 *   totalAmount = 980 + 68.60 = 1,048.60
 * 
 * 
 * UNIT AMOUNT CONVERSIONS:
 * ========================
 * 
 * Convert No VAT → With VAT:
 *   unitAmountWithVat = unitAmount × (100 + vatRate) ÷ 100
 *   Example: 100 × 107 ÷ 100 = 107
 * 
 * Convert With VAT → No VAT:
 *   unitAmount = unitAmountWithVat × 100 ÷ (100 + vatRate)
 *   Example: 107 × 100 ÷ 107 = 100
 * 
 * 
 * DISCOUNT AMOUNT CONVERSIONS:
 * ============================
 * 
 * Convert No VAT → With VAT:
 *   discountAmountWithVat = discountAmount × (100 + vatRate) ÷ 100
 *   Example: 50 × 107 ÷ 100 = 53.50
 * 
 * Convert With VAT → No VAT:
 *   discountAmount = discountAmountWithVat × 100 ÷ (100 + vatRate)
 *   Example: 53.50 × 100 ÷ 107 = 50
 * 
 * 
 * BASE CALCULATIONS:
 * ==================
 * 
 * SubTotal:
 *   subTotalAmount = quantity × unitAmount
 *   Example: 10 × 100 = 1,000
 * 
 * NetTotal:
 *   netTotalAmount = subTotalAmount - discountAmount + transportationAmount + transportationAmount2
 *   Example: 1,000 - 50 + 20 + 10 = 980
 * 
 * Total:
 *   totalAmount = netTotalAmount + vatAmount
 *   Example: 980 + 68.60 = 1,048.60
 * 
 * 
 * PRODUCT TYPE SPECIAL HANDLING:
 * ===============================
 * 
 * Product Types:
 *   0 = PRODUCT (สินค้า) - Normal
 *   1 = PRODUCT_SERVICE (ค่าบริการ) - Normal
 *   2 = ADDITIONAL_EXPENSE (ค่าใช้จ่ายเพิ่ม) - Normal, no VAT
 *   3 = DISCOUNT_NO_VAT (ส่วนลด ก่อน VAT) - NEGATE amounts
 *   4 = VOUCHER_AFTER_VAT (คูปองแทนเงินสด) - NEGATE amounts, vatRate = 0
 * 
 * Sign Inversion (for product types 3 and 4):
 *   productAmountNoVat = -productAmountNoVat
 *   productAmountWithVat = -productAmountWithVat
 *   vatAmount = -vatAmount
 *   totalAmount = -totalAmount
 * 
 * Example:
 *   Before: totalAmount = 100
 *   After: totalAmount = -100
 * 
 * 
 * AMOUNT SELECTION RULES:
 * =======================
 * 
 * When calculating, use appropriate amount based on mode:
 * 
 * IF (warehouse.noVatStatus = 1 OR vatIncludedType = 2) THEN
 *   use unitAmountWithVat
 *   use discountAmountWithVat
 *   use transportationAmountWithVat
 *   use transportationAmountWithVat2
 * ELSE
 *   use unitAmount
 *   use discountAmount
 *   use transportationAmount
 *   use transportationAmount2
 * END IF
 * 
 * 
 * MASTER-LEVEL CALCULATIONS (Grand Total):
 * =========================================
 * 
 * Grand Total Calculation:
 *   netTotal = SUM(all detail netTotalAmount)
 *   adjustedNet = netTotal - masterDiscountAmount + transportationAmount + transportationAmount2
 *   adjustedVat = adjustedNet × vatRate ÷ 100
 *   grandTotal = adjustedNet + adjustedVat
 * 
 * Example:
 *   netTotal = 5,000
 *   masterDiscount = 200
 *   transport1 = 100
 *   transport2 = 50
 *   adjustedNet = 5,000 - 200 + 100 + 50 = 4,950
 *   adjustedVat = 4,950 × 7 ÷ 100 = 346.50
 *   grandTotal = 4,950 + 346.50 = 5,296.50
 * 
 * 
 * COMPLETE EXAMPLE - VAT EXCLUDED:
 * =================================
 * 
 * Input:
 *   quantity = 10
 *   unitAmount = 100
 *   discountAmount = 50
 *   transportationAmount = 20
 *   transportationAmount2 = 10
 *   vatRate = 7
 *   vatIncludedType = 1 (VAT_EXCLUDED)
 * 
 * Calculation:
 *   subTotalAmount = 10 × 100 = 1,000
 *   netTotalAmount = 1,000 - 50 + 20 + 10 = 980
 *   vatAmount = 980 × 7 ÷ 100 = 68.60
 *   totalAmount = 980 + 68.60 = 1,048.60
 *   productAmountNoVat = 10 × 100 = 1,000
 *   productAmountWithVat = 1,000 × 107 ÷ 100 = 1,070
 * 
 * Output:
 *   subTotalAmountNoVat: 1,000.00
 *   subTotalAmountWithVat: 1,070.00
 *   subTotalAmount: 1,000.00
 *   netTotalAmount: 980.00
 *   vatAmount: 68.60
 *   totalAmount: 1,048.60
 * 
 * 
 * COMPLETE EXAMPLE - VAT INCLUDED:
 * =================================
 * 
 * Input:
 *   quantity = 10
 *   unitAmountWithVat = 107
 *   discountAmountWithVat = 53.50
 *   transportationAmountWithVat = 21.40
 *   transportationAmountWithVat2 = 10.70
 *   vatRate = 7
 *   vatIncludedType = 2 (VAT_INCLUDED)
 * 
 * Calculation:
 *   subTotalAmount = 10 × 107 = 1,070
 *   netTotalAmount = 1,070 - 53.50 + 21.40 + 10.70 = 1,048.60
 *   vatAmount = 1,048.60 × 7 ÷ 107 = 68.60
 *   netAmountNoVat = 1,048.60 - 68.60 = 980.00
 *   totalAmount = 980.00 + 68.60 = 1,048.60
 *   productAmountWithVat = 10 × 107 = 1,070
 *   productAmountNoVat = 1,070 × 100 ÷ 107 = 1,000
 * 
 * Output:
 *   subTotalAmountNoVat: 1,000.00
 *   subTotalAmountWithVat: 1,070.00
 *   subTotalAmount: 1,070.00
 *   netTotalAmount: 1,048.60
 *   vatAmount: 68.60
 *   totalAmount: 1,048.60
 * 
 * 
 * ROUNDING RULES:
 * ===============
 * 
 * All calculations use HALF_UP rounding to 2 decimal places:
 *   1.235 → 1.24 (rounds up)
 *   1.234 → 1.23 (rounds down)
 *   1.225 → 1.23 (rounds up - half up)
 * 
 * Implementation: BigNumber.js with ROUND_HALF_UP mode
 * 
 * 
 * QUICK REFERENCE TABLE:
 * ======================
 * 
 * Operation                | VAT Excluded          | VAT Included
 * -------------------------|-----------------------|---------------------------
 * VAT Calculation          | net × vat ÷ 100       | net × vat ÷ (100 + vat)
 * Total Amount             | net + vat             | (net - vat) + vat
 * No VAT → With VAT        | amt × (100+vat) ÷ 100 | Already with VAT
 * With VAT → No VAT        | amt × 100 ÷ (100+vat) | Extract VAT first
 * 
 * 
 * REQUIRED SERVER-SIDE PARAMETERS:
 * =================================
 * 
 * From User (Login Information):
 *   - loginUser: { id, name } - Current logged-in user
 * 
 * From SalesPerson (Price Level Configuration):
 *   - salesPerson: {
 *       userId: string,
 *       productPriceLevel: 0 | 1 | 2 | 3,
 *       salesTeam: {
 *         id: string,
 *         productPriceLevel: 0 | 1 | 2 | 3
 *       }
 *     }
 * 
 * From Product (Pricing):
 *   - product: {
 *       salesUnitPrice: number,           // Default sales price
 *       salesUnitPriceLevel1: number,     // Level 1 price (e.g., wholesale)
 *       salesUnitPriceLevel2: number,     // Level 2 price (e.g., distributor)
 *       salesUnitPriceLevel3: number,     // Level 3 price (e.g., retail)
 *       purchaseUnitPrice: number         // Purchase price (no levels)
 *     }
 * 
 * From Entity (Parent):
 *   - entityVatIncludedType (entity.vatIncludedType: 0, 1, or 2)
 *     0 = use product/group/config
 *     1 = force VAT_EXCLUDED
 *     2 = force VAT_INCLUDED
 * 
 * From Warehouse:
 *   - warehouseNoVatStatus (warehouse.noVatTransactionStatus: 0 or 1)
 * 
 * From Product:
 *   - productTypeCode (product.productType: 0-4)
 *   - productCalculateVATStatus (product.calculateVATStatus: 0 or 1)
 *   - productSalesVatIncludedType (product.salesVatIncludedType: 0, 1, or 2)
 *   - productPurchaseVatIncludedType (product.purchaseVatIncludedType: 0, 1, or 2)
 * 
 * From Product Group:
 *   - productGroupSalesVatIncludedType (productGroup.salesVatIncludedType: 0, 1, or 2)
 *   - productGroupPurchaseVatIncludedType (productGroup.purchaseVatIncludedType: 0, 1, or 2)
 * 
 * From VAT:
 *   - vatRate (vat.rate: e.g., 7 for 7%)
 * 
 * From Configuration:
 *   - configVatIncludedTypeDefault (config: TAX.VAT_INCLUDED_TYPE_DEFAULT)
 * 
 * From Transaction Type:
 *   - transactionType ("sales" or "purchase") - determines which VAT type to use
 * 
 * Optional (if used):
 *   - transportationAmount / transportationAmountWithVat
 *   - transportationAmount2 / transportationAmountWithVat2
 * 
 * 
 * ================================================================================
 * END OF CALCULATION FORMULAS
 * ================================================================================
 */  

import BigNumber from 'bignumber.js';

/**
 * Configure BigNumber for financial calculations
 */
BigNumber.config({
  DECIMAL_PLACES: 2,
  ROUNDING_MODE: BigNumber.ROUND_HALF_UP,
  EXPONENTIAL_AT: [-7, 20],
});

/**
 * Helper to create BigNumber safely
 * @param {number|string} value - Value to convert
 * @returns {BigNumber}
 */
const bn = (value) => new BigNumber(value || 0);

/**
 * Convert BigNumber to regular number with 2 decimal rounding
 * @param {BigNumber} bigNum - BigNumber to convert
 * @returns {number}
 */
const toNum = (bigNum) => parseFloat(bigNum.toFixed(2));

/**
 * VAT Type Constants
 */
export const VAT_EXCLUDED_ID = 1;
export const VAT_INCLUDED_ID = 2;

/**
 * Product Type Constants
 */
export const PRODUCT_TYPE = {
  PRODUCT: 'PRODUCT',                    // 0: สินค้า
  PRODUCT_SERVICE: 'PRODUCT_SERVICE',    // 1: ค่าบริการ
  ADDITIONAL_EXPENSE: 'ADDITIONAL_EXPENSE', // 2: ค่าใช้จ่ายเพิ่ม -> no vat
  DISCOUNT_NO_VAT: 'DISCOUNT_NO_VAT',    // 3: ส่วนลด ก่อน VAT
  VOUCHER_AFTER_VAT: 'VOUCHER_AFTER_VAT' // 4: คูปองแทนเงินสดหลัง VAT -> vatRate = 0
};

/**
 * Transaction Type Constants
 */
export const TRANSACTION_TYPE = {
  SALES: 'sales',
  PURCHASE: 'purchase'
};

/**
 * Price Level Constants
 */
export const PRICE_LEVEL = {
  DEFAULT: 0,   // Use default price or inherit from team
  LEVEL_1: 1,   // First tier (e.g., wholesale)
  LEVEL_2: 2,   // Second tier (e.g., distributor)
  LEVEL_3: 3    // Third tier (e.g., retail)
};

/**
 * ✅ Get product price based on user's price level
 * This matches MyContext.getProductLevelPriceByLoginUser() in Java
 * 
 * Price Level Hierarchy:
 * 1. SalesPerson.productPriceLevel (if > 0)
 * 2. SalesTeam.productPriceLevel (if SalesPerson level = 0)
 * 3. Product price at determined level
 * 4. Fallback to product.salesUnitPrice (if level price = 0)
 * 
 * @param {Object} product - Product with price levels
 * @param {Object} loginUser - Current logged-in user info
 * @param {Object} salesPerson - SalesPerson configuration for user
 * @returns {number} Price at user's level or default price
 */
export const getProductPriceByUser = (product, loginUser = null, salesPerson = null) => {
  
  // Step 1: Determine price level from salesperson or team
  let priceLevel = salesPerson?.productPriceLevel || 0;
  
  if (priceLevel === 0 && salesPerson?.salesTeam) {
    // Inherit from team if salesperson has no level
    priceLevel = salesPerson.salesTeam.productPriceLevel || 0;
  }
  
  // Step 2: Get price at determined level
  let levelPrice = 0;
  
  switch(priceLevel) {
    case PRICE_LEVEL.LEVEL_1:
      levelPrice = product.salesUnitPriceLevel1 || 0;
      break;
    case PRICE_LEVEL.LEVEL_2:
      levelPrice = product.salesUnitPriceLevel2 || 0;
      break;
    case PRICE_LEVEL.LEVEL_3:
      levelPrice = product.salesUnitPriceLevel3 || 0;
      break;
    default:
      levelPrice = product.salesUnitPrice || 0;
      break;
  }
  
  // Step 3: Fallback to default price if level price is 0
  if (levelPrice === 0) {
    levelPrice = product.salesUnitPrice || 0;
  }
  
  console.log('getProductPriceByUser:', {
    loginUserId: loginUser?.id,
    priceLevel: priceLevel,
    levelPrice: levelPrice
  });
  
  return levelPrice;
};

/**
 * Get product type from product type code
 * @param {number} productTypeCode - Product type code (0-4)
 * @returns {string} Product type constant
 */
const getProductType = (productTypeCode) => {
  switch (productTypeCode) {
    case 0: return PRODUCT_TYPE.PRODUCT;
    case 1: return PRODUCT_TYPE.PRODUCT_SERVICE;
    case 2: return PRODUCT_TYPE.ADDITIONAL_EXPENSE;
    case 3: return PRODUCT_TYPE.DISCOUNT_NO_VAT;
    case 4: return PRODUCT_TYPE.VOUCHER_AFTER_VAT;
    default: return PRODUCT_TYPE.PRODUCT;
  }
};

/**
 * Get VAT rate from row data
 * @param {Object} row - The detail row data
 * @returns {number} VAT rate (default: 7)
 */
const getVatRate = (row) => {
  return row.vatRate || 7;
};

/**
 * Check if warehouse has no VAT transaction status
 * @param {Object} row - The detail row data
 * @returns {boolean}
 */
const isNoVatWarehouse = (row) => {
  return row.warehouseNoVatStatus === 1;
};

/**
 * ✅ Get VAT included type with correct precedence matching Java logic
 * This matches MyContext.getVatIncludedType() exactly
 * 
 * Precedence Order (highest to lowest):
 * 1. Contained Entity VAT Type (from parent entity like Invoice, SalesOrder)
 * 2. Warehouse No VAT Status (forces VAT_EXCLUDED if warehouse has no VAT)
 * 3. Product VAT Included Type (sales or purchase specific)
 * 4. Product Group VAT Included Type (inherited from product group)
 * 5. Configuration Default (system-wide setting, or 1 if null)
 * 
 * @param {Object} row - The detail row data with all VAT type information
 * @returns {number} VAT_EXCLUDED_ID (1) or VAT_INCLUDED_ID (2)
 */
export const getVatIncludedType = (row) => {
  console.log('getVatIncludedType - Input:', {
    entityVatIncludedType: row.entityVatIncludedType,
    warehouseNoVatStatus: row.warehouseNoVatStatus,
    transactionType: row.transactionType,
    productSalesVatIncludedType: row.productSalesVatIncludedType,
    productPurchaseVatIncludedType: row.productPurchaseVatIncludedType,
    productGroupSalesVatIncludedType: row.productGroupSalesVatIncludedType,
    productGroupPurchaseVatIncludedType: row.productGroupPurchaseVatIncludedType,
    configVatIncludedTypeDefault: row.configVatIncludedTypeDefault
  });

  // 1. HIGHEST PRIORITY: Check contained entity VAT type (from parent)
  // If the parent entity (Invoice, SalesOrder, etc.) has a VAT type set (> 0), use it
  const entityVatIncludedType = row.entityVatIncludedType || 0;
  if (entityVatIncludedType > 0) {
    console.log('getVatIncludedType - Using entity type:', entityVatIncludedType);
    return entityVatIncludedType;
  }

  // 2. Check warehouse no VAT status
  // If warehouse doesn't calculate VAT, force VAT_EXCLUDED
  if (isNoVatWarehouse(row)) {
    console.log('getVatIncludedType - Warehouse has no VAT, forcing VAT_EXCLUDED');
    return VAT_EXCLUDED_ID;
  }

  // Determine transaction type (sales or purchase)
  const transactionType = row.transactionType || TRANSACTION_TYPE.SALES;
  const isPurchase = transactionType === TRANSACTION_TYPE.PURCHASE;

  // 3. Check product VAT included type (sales or purchase specific)
  const productVatIncludedType = isPurchase
    ? (row.productPurchaseVatIncludedType || 0)
    : (row.productSalesVatIncludedType || 0);

  if (productVatIncludedType !== 0) {
    console.log('getVatIncludedType - Using product type:', productVatIncludedType);
    return productVatIncludedType;
  }

  // 4. Check product group VAT included type
  const productGroupVatIncludedType = isPurchase
    ? (row.productGroupPurchaseVatIncludedType || 0)
    : (row.productGroupSalesVatIncludedType || 0);

  if (productGroupVatIncludedType !== 0) {
    console.log('getVatIncludedType - Using product group type:', productGroupVatIncludedType);
    return productGroupVatIncludedType;
  }

  // 5. LOWEST PRIORITY: Use configuration default or fallback to VAT_EXCLUDED
  const configDefault = row.configVatIncludedTypeDefault || 0;
  const finalType = configDefault !== 0 ? configDefault : VAT_EXCLUDED_ID;
  
  console.log('getVatIncludedType - Using config/default:', finalType);
  return finalType;
};

/**
 * Get unit amount based on VAT type
 * @param {Object} row - The detail row data
 * @param {number} vatIncludedType - VAT included type
 * @returns {number}
 */
export const getUnitAmount = (row, vatIncludedType) => {
  if (isNoVatWarehouse(row)) {
    return row.unitAmountWithVat || 0;
  } else if (vatIncludedType === VAT_INCLUDED_ID) {
    return row.unitAmountWithVat || 0;
  } else {
    return row.unitAmount || 0;
  }
};

/**
 * Get discount amount based on VAT type
 * @param {Object} row - The detail row data
 * @param {number} vatIncludedType - VAT included type
 * @returns {number}
 */
export const getDiscountAmount = (row, vatIncludedType) => {
  if (isNoVatWarehouse(row)) {
    return row.discountAmountWithVat || 0;
  } else if (vatIncludedType === VAT_INCLUDED_ID) {
    return row.discountAmountWithVat || 0;
  } else {
    return row.discountAmount || 0;
  }
};

/**
 * Get transportation amount based on VAT type
 * @param {Object} row - The detail row data
 * @param {number} vatIncludedType - VAT included type
 * @returns {number}
 */
export const getTransportationAmount = (row, vatIncludedType) => {
  if (isNoVatWarehouse(row)) {
    return row.transportationAmountWithVat || 0;
  } else if (vatIncludedType === VAT_INCLUDED_ID) {
    return row.transportationAmountWithVat || 0;
  } else {
    return row.transportationAmount || 0;
  }
};

/**
 * Get transportation amount 2 based on VAT type
 * @param {Object} row - The detail row data
 * @param {number} vatIncludedType - VAT included type
 * @returns {number}
 */
export const getTransportationAmount2 = (row, vatIncludedType) => {
  if (isNoVatWarehouse(row)) {
    return row.transportationAmountWithVat2 || 0;
  } else if (vatIncludedType === VAT_INCLUDED_ID) {
    return row.transportationAmountWithVat2 || 0;
  } else {
    return row.transportationAmount2 || 0;
  }
};

/**
 * ✅ Calculate entity detail line using BigNumber (Full Java logic translation)
 * This is the complete calculation matching the Java calculateEntityDetail method
 * 
 * @param {Object} row - The detail row data
 * @param {number} defaultVatRate - Default VAT rate percentage (e.g., 7 for 7%)
 * @returns {Object} Hash of calculated values
 */
export const varCalculateDetailLine = (row, defaultVatRate = 7) => {
  
  // ✅ Use the new getVatIncludedType function with correct precedence
  let vatIncludedType = getVatIncludedType(row);
  
  // Check if warehouse has no VAT status
  const warehouseNoVatStatusIsTrue = isNoVatWarehouse(row);
  
  // Initialize VAT rate
  let vatRate = row.vatRate != null ? row.vatRate : defaultVatRate;
  
  // If warehouse has no VAT, override settings
  if (warehouseNoVatStatusIsTrue) {
    vatRate = 0;
    vatIncludedType = VAT_EXCLUDED_ID;
  }
  
  // Get product type and adjust VAT rate accordingly
  let productType = '';
  if (row.productTypeCode != null) {
    productType = getProductType(row.productTypeCode);
    
    // VOUCHER_AFTER_VAT: set VAT rate to 0
    if (productType === PRODUCT_TYPE.VOUCHER_AFTER_VAT) {
      vatRate = 0;
    }
  }
  
  // If product has calculateVATStatus = 0, don't calculate VAT
  if (row.productCalculateVATStatus === 0) {
    vatRate = 0;
  }
  
  // ✅ Extract input values and convert to BigNumber
  const quantity = bn(row.quantity || 0);
  const unitAmount = bn(getUnitAmount(row, vatIncludedType));
  const discountAmount = bn(getDiscountAmount(row, vatIncludedType));
  const transportationAmount = bn(getTransportationAmount(row, vatIncludedType));
  const transportationAmount2 = bn(getTransportationAmount2(row, vatIncludedType));
  const bnVatRate = bn(vatRate);
  
  console.log('varCalculateDetailLine:', {
    vatIncludedType: vatIncludedType + ' (1=excluded, 2=included)',
    unitAmount: unitAmount.toString(),
    discountAmount: discountAmount.toString(),
    transportationAmount: transportationAmount.toString(),
    transportationAmount2: transportationAmount2.toString(),
    'row.unitAmount': row.unitAmount,
    'row.unitAmountWithVat': row.unitAmountWithVat
  });
  
  // ✅ Calculate sub total using BigNumber
  const subTotalAmount = quantity.times(unitAmount);
  
  // ✅ Calculate net total (after discount + transportation)
  const netTotalAmount = subTotalAmount
    .minus(discountAmount)
    .plus(transportationAmount)
    .plus(transportationAmount2);
  
  let vatAmount;
  let totalAmount;
  let productAmountNoVat;
  let productAmountWithVat;
  
  if (vatIncludedType === VAT_INCLUDED_ID) {
    // ✅ VAT INCLUDED calculation using BigNumber
    const baseRatio = bn(100).plus(bnVatRate); // 100 + vatRate
    
    // Calculate VAT: netTotal × vatRate / (100 + vatRate)
    vatAmount = netTotalAmount.times(bnVatRate).dividedBy(baseRatio);
    
    // Net amount without VAT
    const netAmountNoVat = netTotalAmount.minus(vatAmount);
    
    // Total = netAmountNoVat + VAT
    totalAmount = netAmountNoVat.plus(vatAmount);
    
    // Product amounts
    const unitAmountWithVatValue = bn(row.unitAmountWithVat || 0);
    productAmountWithVat = quantity.times(unitAmountWithVatValue);
    productAmountNoVat = productAmountWithVat.times(bn(100)).dividedBy(baseRatio);
    
  } else {
    // ✅ VAT EXCLUDED calculation using BigNumber
    const baseRatio = bn(100).plus(bnVatRate); // 100 + vatRate
    
    // Calculate VAT: netTotal × vatRate / 100
    vatAmount = netTotalAmount.times(bnVatRate).dividedBy(bn(100));
    
    // Total = netTotal + VAT
    totalAmount = netTotalAmount.plus(vatAmount);
    
    // Product amounts
    const unitAmountValue = bn(row.unitAmount || 0);
    productAmountNoVat = quantity.times(unitAmountValue);
    productAmountWithVat = productAmountNoVat.times(baseRatio).dividedBy(bn(100));
  }
  
  console.log('Calculated:', {
    subTotalAmount: subTotalAmount.toString(),
    netTotalAmount: netTotalAmount.toString(),
    vatAmount: vatAmount.toString(),
    totalAmount: totalAmount.toString(),
    productAmountNoVat: productAmountNoVat.toString(),
    productAmountWithVat: productAmountWithVat.toString()
  });
  
  // ✅ Apply sign inversion for discount/voucher types
  if (productType === PRODUCT_TYPE.DISCOUNT_NO_VAT || 
      productType === PRODUCT_TYPE.VOUCHER_AFTER_VAT) {
    productAmountNoVat = productAmountNoVat.negated();
    productAmountWithVat = productAmountWithVat.negated();
    vatAmount = vatAmount.negated();
    totalAmount = totalAmount.negated();
  }
  
  // ✅ Calculate unit amounts with VAT using BigNumber
  const unitAmountWithVat = row.unitAmount 
    ? bn(row.unitAmount).times(bn(100).plus(bnVatRate)).dividedBy(bn(100))
    : bn(0);
    
  const discountAmountWithVat = row.discountAmount
    ? bn(row.discountAmount).times(bn(100).plus(bnVatRate)).dividedBy(bn(100))
    : bn(0);
  
  // ✅ Return all calculated values as regular numbers
  return {
    subTotalAmountNoVat: toNum(productAmountNoVat),     // qty × unitPrice (no VAT)
    subTotalAmountWithVat: toNum(productAmountWithVat), // qty × unitPrice (with VAT)
    subTotalAmount: toNum(subTotalAmount),              // Base subtotal
    netTotalAmount: toNum(netTotalAmount),              // subTotal - discount + transport
    vatAmount: toNum(vatAmount),                        // VAT of netTotalAmount
    totalAmount: toNum(totalAmount),                    // netTotalAmount + VAT
    
    // Also return unit amounts with VAT for reference
    unitAmountWithVat: toNum(unitAmountWithVat),
    discountAmountWithVat: toNum(discountAmountWithVat),
    totalDiscountAmount: toNum(discountAmount),
    
    // Return the determined VAT included type for reference
    vatIncludedType: vatIncludedType,
  };
};

/**
 * ✅ Apply calculated values to the row
 * This function calls varCalculateDetailLine and merges results into the row
 * 
 * Auto-populates unit amount from product price if not provided:
 * - If row has product but no unitAmount/unitAmountWithVat
 * - Gets price using getProductUnitPrice (respects user level and transaction type)
 * - Sets appropriate amount field based on VAT included type
 * 
 * @param {Object} row - The detail row data
 * @param {number} vatRate - VAT rate percentage (e.g., 7 for 7%)
 * @returns {Object} Updated row with calculated values
 */
export const calculateDetailLine = (row, vatRate = 7) => {
  // Create a copy to avoid mutations
  const updatedRow = { ...row };

  // ✅ Auto-populate price if product is set but price is not
  if (updatedRow.product && 
      !updatedRow.unitAmount && 
      !updatedRow.unitAmountWithVat) {
    
    const unitPrice = getProductUnitPrice(updatedRow.product, updatedRow);
    
    // Determine VAT included type to set correct field
    const vatIncludedType = getVatIncludedType(updatedRow);
    
    if (vatIncludedType === VAT_INCLUDED_ID) {
      updatedRow.unitAmountWithVat = unitPrice;
      console.log('Auto-populated unitAmountWithVat:', unitPrice);
    } else {
      updatedRow.unitAmount = unitPrice;
      console.log('Auto-populated unitAmount:', unitPrice);
    }
  }

  // ✅ Call varCalculateDetailLine to get calculated values
  const calculatedValues = varCalculateDetailLine(updatedRow, vatRate);

  // ✅ Merge calculated values into the updated row
  Object.assign(updatedRow, calculatedValues);

  return updatedRow;
};

/**
 * Set unit amount and calculate with/without VAT using BigNumber
 * @param {Object} row - The detail row data
 * @param {number} amount - The amount to set
 * @returns {Object} Updated row with calculated amounts
 */
export const setUnitAmount = (row, amount) => {
  const vatRate = getVatRate(row);
  const vatIncludedType = getVatIncludedType(row);
  const updatedRow = { ...row };
  
  const bnAmount = bn(amount);
  const bnVatRate = bn(vatRate);
  const baseRatio = bn(100).plus(bnVatRate);
  
  if (isNoVatWarehouse(row)) {
    updatedRow.unitAmountWithVat = amount;
    updatedRow.unitAmount = amount;
  } else if (vatIncludedType === VAT_INCLUDED_ID) {
    updatedRow.unitAmountWithVat = amount;
    // Calculate amount without VAT: amount × 100 / (100 + vatRate)
    const nonVatAmount = bnAmount.times(bn(100)).dividedBy(baseRatio);
    updatedRow.unitAmount = toNum(nonVatAmount);
  } else {
    updatedRow.unitAmount = amount;
    // Calculate amount with VAT: amount × (100 + vatRate) / 100
    const withVatAmount = bnAmount.times(baseRatio).dividedBy(bn(100));
    updatedRow.unitAmountWithVat = toNum(withVatAmount);
  }
  
  return updatedRow;
};

/**
 * Set discount amount and calculate with/without VAT using BigNumber
 * @param {Object} row - The detail row data
 * @param {number} amount - The amount to set
 * @returns {Object} Updated row with calculated amounts
 */
export const setDiscountAmount = (row, amount) => {
  const vatRate = getVatRate(row);
  const vatIncludedType = getVatIncludedType(row);
  const updatedRow = { ...row };
  
  const bnAmount = bn(amount);
  const bnVatRate = bn(vatRate);
  const baseRatio = bn(100).plus(bnVatRate);
  
  if (isNoVatWarehouse(row)) {
    updatedRow.discountAmountWithVat = amount;
    updatedRow.discountAmount = amount;
  } else if (vatIncludedType === VAT_INCLUDED_ID) {
    updatedRow.discountAmountWithVat = amount;
    const nonVatAmount = bnAmount.times(bn(100)).dividedBy(baseRatio);
    updatedRow.discountAmount = toNum(nonVatAmount);
  } else {
    updatedRow.discountAmount = amount;
    const withVatAmount = bnAmount.times(baseRatio).dividedBy(bn(100));
    updatedRow.discountAmountWithVat = toNum(withVatAmount);
  }
  
  return updatedRow;
};

/**
 * ✅ Get product unit price for entity detail
 * Matches OMEntityDetailHelper.getProductUnitPrice() in Java
 * 
 * Price Selection Logic:
 * - Sales Transactions: Use level-based pricing (getProductPriceByUser)
 * - Purchase Transactions: Use simple purchase price (no level pricing)
 * 
 * Note: Warehouse noVatTransactionStatus does NOT affect price selection.
 * It only affects VAT calculation, not the base price.
 * 
 * @param {Object} product - Product data with price information
 * @param {Object} row - Entity detail row data
 * @returns {number} Unit price based on transaction type and user level
 */
export const getProductUnitPrice = (product, row) => {
  
  if (!product) {
    return 0;
  }
  
  // Determine if this is a sales or purchase transaction
  const transactionType = row.transactionType || TRANSACTION_TYPE.SALES;
  
  if (transactionType === TRANSACTION_TYPE.PURCHASE) {
    // Purchase: use simple purchase price (no level pricing)
    const purchasePrice = product.purchaseUnitPrice || 0;
    console.log('getProductUnitPrice (purchase):', {
      productId: product.id,
      purchasePrice: purchasePrice
    });
    return purchasePrice;
  } else {
    // Sales: use level-based pricing
    const salesPrice = getProductPriceByUser(product, row.loginUser, row.salesPerson);
    console.log('getProductUnitPrice (sales):', {
      productId: product.id,
      salesPrice: salesPrice
    });
    return salesPrice;
  }
};

/**
 * Calculate totals from all detail lines using BigNumber
 * @param {Array} details - Array of detail rows
 * @returns {Object} Totals object
 */
export const calculateTotalsFromDetails = (details) => {
  console.log('calculateTotalsFromDetails');

  if (!Array.isArray(details) || details.length === 0) {
    return {
      totalProductAmountNoVat: 0,
      totalProductAmountWithVat: 0,
      totalDiscountAmount: 0,
      totalVatAmount: 0,
      subTotalAmount: 0,
      netTotalAmount: 0,
      totalAmount: 0,
    };
  }

  // ✅ Use BigNumber for summing to avoid floating point errors
  let sumProductNoVat = bn(0);
  let sumProductWithVat = bn(0);
  let sumDiscount = bn(0);
  let sumVat = bn(0);
  let sumSubTotal = bn(0);
  let sumNetTotal = bn(0);
  let sumTotal = bn(0);

  details.forEach(detail => {
    sumProductNoVat = sumProductNoVat.plus(bn(detail.subTotalAmountNoVat || 0));
    sumProductWithVat = sumProductWithVat.plus(bn(detail.subTotalAmountWithVat || 0));
    sumDiscount = sumDiscount.plus(bn(detail.discountAmount || 0));
    sumVat = sumVat.plus(bn(detail.vatAmount || 0));
    sumSubTotal = sumSubTotal.plus(bn(detail.subTotalAmount || 0));
    sumNetTotal = sumNetTotal.plus(bn(detail.netTotalAmount || 0));
    sumTotal = sumTotal.plus(bn(detail.totalAmount || 0));
  });

  // ✅ Return rounded values
  return {
    totalProductAmountNoVat: toNum(sumProductNoVat),
    totalProductAmountWithVat: toNum(sumProductWithVat),
    totalDiscountAmount: toNum(sumDiscount),
    totalVatAmount: toNum(sumVat),
    subTotalAmount: toNum(sumSubTotal),
    netTotalAmount: toNum(sumNetTotal),
    totalAmount: toNum(sumTotal),
  };
};

/**
 * Calculate grand total with master discount and transportation using BigNumber
 * @param {Object} totals - Totals from details
 * @param {number} masterDiscountAmount - Master discount
 * @param {number} transportationAmount - Transportation cost
 * @param {number} transportationAmount2 - Additional transportation cost
 * @param {number} vatRate - VAT rate as percentage (e.g., 7 for 7%)
 * @returns {Object} Grand totals
 */
export const calculateGrandTotal = (
  totals,
  masterDiscountAmount = 0,
  transportationAmount = 0,
  transportationAmount2 = 0,
  vatRate = 0
) => {
  console.log('calculateGrandTotal vatRate=' + vatRate);

  // ✅ Convert to BigNumber
  const netTotal = bn(totals.netTotalAmount || 0);
  const masterDiscount = bn(masterDiscountAmount);
  const transport1 = bn(transportationAmount);
  const transport2 = bn(transportationAmount2);
  const bnVatRate = bn(vatRate);

  // ✅ Calculate: netTotal - masterDiscount + transport1 + transport2
  const afterMasterDiscount = netTotal.minus(masterDiscount);
  const withTransport = afterMasterDiscount.plus(transport1).plus(transport2);

  // ✅ Recalculate VAT on adjusted amount
  const adjustedVat = withTransport.times(bnVatRate).dividedBy(bn(100));
  const grandTotal = withTransport.plus(adjustedVat);

  return {
    ...totals,
    masterDiscountAmount: toNum(masterDiscount),
    totalTransportationAmount: toNum(transport1),
    totalTransportationAmount2: toNum(transport2),
    totalVatAmount: toNum(adjustedVat),
    totalAmount: toNum(grandTotal),
  };
};
