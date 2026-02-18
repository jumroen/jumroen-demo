/**
 * Language Configuration
 * 
 * Multi-language support for labels, messages, and UI text
 * 
 * Usage:
 * 1. Import: import { t, setLanguage, getLanguage } from './LanguageConfig';
 * 2. Get label: t('transactionId') → "Transaction ID" or "รหัสรายการ"
 * 3. Change language: setLanguage('th')
 */

// ========================================
// Supported Languages
// ========================================
export const LANGUAGES = {
    EN: 'en',
    TH: 'th'
};

// Default language
let currentLanguage = LANGUAGES.TH;

// ========================================
// Translation Dictionary
// ========================================
const translations = {
    // ----------------------------------------
    // Common Labels
    // ----------------------------------------
    transactionId: {
        en: "Transaction ID",
        th: "รหัสรายการ"
    },
    id: {
        en: "ID",
        th: "รหัส"
    },
    externalId: {
        en: "External ID",
        th: "รหัสภายนอก"
    },
    description: {
        en: "Description",
        th: "รายละเอียด"
    },
    remark: {
        en: "Remark",
        th: "หมายเหตุ"
    },
    status: {
        en: "Status",
        th: "สถานะ"
    },
    state: {
        en: "State",
        th: "สถานะ"
    },
    
    // ----------------------------------------
    // Date/Time Labels
    // ----------------------------------------
    entryDate: {
        en: "Entry Date",
        th: "วันที่บันทึก"
    },
    modifiedDate: {
        en: "Modified Date",
        th: "วันที่แก้ไข"
    },
    transactionDate: {
        en: "Transaction Date",
        th: "วันที่รายการ"
    },
    fromDate: {
        en: "From Date",
        th: "จากวันที่"
    },
    toDate: {
        en: "To Date",
        th: "ถึงวันที่"
    },

    // ----------------------------------------
    // Account / Contact Labels
    // ----------------------------------------
    account: {
        en: "Account",
        th: "ลูกค้า"
    },
    accountName: {
        en: "Account Name",
        th: "ชื่อลูกค้า"
    },
    accountPhoneNo: {
        en: "Account Phone No",
        th: "เบอร์โทรลูกค้า"
    },
    accountFaxNo: {
        en: "Account Fax No",
        th: "เบอร์แฟกซ์"
    },
    accountEmail: {
        en: "Account Email",
        th: "อีเมลลูกค้า"
    },
    accountWebsite: {
        en: "Account Website",
        th: "เว็บไซต์"
    },
    contact: {
        en: "Contact",
        th: "ผู้ติดต่อ"
    },
    contactPerson: {
        en: "Contact Person",
        th: "ผู้ติดต่อ"
    },
    accountContactName: {
        en: "Account Contact Name",
        th: "ชื่อผู้ติดต่อ"
    },
    accountContactPhoneNo: {
        en: "Account Contact Phone No",
        th: "เบอร์โทรผู้ติดต่อ"
    },

    // ----------------------------------------
    // Address Labels
    // ----------------------------------------
    addressShipTo: {
        en: "Address Ship To",
        th: "ที่อยู่จัดส่ง"
    },
    addressInvoice: {
        en: "Address Invoice",
        th: "ที่อยู่ใบแจ้งหนี้"
    },

    // ----------------------------------------
    // Sales Labels
    // ----------------------------------------
    salesTeam: {
        en: "Sales Team",
        th: "ทีมขาย"
    },
    salesPerson: {
        en: "Sales Person",
        th: "พนักงานขาย"
    },
    assignedToSalesTeam: {
        en: "Assigned To Sales Team",
        th: "มอบหมายให้ทีมขาย"
    },
    assignedToSalesPerson: {
        en: "Assigned To Sales Person",
        th: "มอบหมายให้พนักงานขาย"
    },

    // ----------------------------------------
    // Warehouse Labels
    // ----------------------------------------
    fromWarehouse: {
        en: "From Warehouse",
        th: "จากคลังสินค้า"
    },
    toWarehouse: {
        en: "To Warehouse",
        th: "ไปคลังสินค้า"
    },
    warehouse: {
        en: "Warehouse",
        th: "คลังสินค้า"
    },

    // ----------------------------------------
    // Transaction Labels
    // ----------------------------------------
    transactionSource: {
        en: "Transaction Source",
        th: "แหล่งที่มา"
    },
    transactionType: {
        en: "Transaction Type",
        th: "ประเภทรายการ"
    },

    // ----------------------------------------
    // Financial Labels
    // ----------------------------------------
    amount: {
        en: "Amount",
        th: "จำนวนเงิน"
    },
    totalAmount: {
        en: "Total Amount",
        th: "ยอดรวม"
    },
    subTotalAmount: {
        en: "Sub Total Amount",
        th: "ยอดรวมย่อย"
    },
    netTotalAmount: {
        en: "Net Total Amount",
        th: "ยอดสุทธิ"
    },
    vatAmount: {
        en: "VAT Amount",
        th: "ภาษีมูลค่าเพิ่ม"
    },
    totalVatAmount: {
        en: "Total VAT Amount",
        th: "VAT รวม"
    },
    discountAmount: {
        en: "Discount Amount",
        th: "ส่วนลด"
    },
    totalDiscountAmount: {
        en: "Total Discount Amount",
        th: "รวมส่วนลด"
    },
    masterDiscountAmount: {
        en: "Master Discount Amount",
        th: "ส่วนลดหลัก"
    },
    transportationAmount: {
        en: "Transportation Amount",
        th: "ค่าขนส่ง"
    },
    transportShort: {
        en: "Transport",
        th: "ค่าขนส่ง"
    },
    totalTransportationAmount: {
        en: "Total Transportation Amount",
        th: "รวมค่าขนส่ง"
    },
    totalTransportationAmount2: {
        en: "Total Transportation Amount 2",
        th: "รวมค่าขนส่ง 2"
    },
    totalProductAmountNoVat: {
        en: "Total Product Amount (No VAT)",
        th: "รวมราคาสินค้า (ไม่รวม VAT)"
    },
    totalProductAmountWithVat: {
        en: "Total Product Amount (With VAT)",
        th: "รวมราคาสินค้า (รวม VAT)"
    },

    // ----------------------------------------
    // VAT Labels
    // ----------------------------------------
    vat: {
        en: "VAT",
        th: "VAT"
    },
    vatShort: {
        en: "VAT",
        th: "VAT"
    },
    vatIncludedType: {
        en: "VAT Included",
        th: "VAT รวมใน"
    },
    noVatTransactionStatus: {
        en: "No VAT Transaction",
        th: "VAT แยกนอก"
    },

    // ----------------------------------------
    // Payment Labels
    // ----------------------------------------
    paymentMethod: {
        en: "Payment Method",
        th: "วิธีการชำระเงิน"
    },
    paymentTerm: {
        en: "Payment Term",
        th: "เงื่อนไขการชำระเงิน"
    },

    // ----------------------------------------
    // User Labels
    // ----------------------------------------
    enteredUser: {
        en: "Entered User",
        th: "ผู้บันทึก"
    },
    modifiedUser: {
        en: "Modified User",
        th: "ผู้แก้ไข"
    },

    // ----------------------------------------
    // Organization Labels
    // ----------------------------------------
    company: {
        en: "Company",
        th: "บริษัท"
    },
    branch: {
        en: "Branch",
        th: "สาขา"
    },

    // ----------------------------------------
    // Analysis Labels
    // ----------------------------------------
    analysisCodes: {
        en: "Analysis Codes",
        th: "รหัสวิเคราะห์"
    },
    postingAnalysisCodeSet: {
        en: "Posting Analysis Code Set",
        th: "ชุดรหัสวิเคราะห์"
    },

    // ----------------------------------------
    // Product Labels
    // ----------------------------------------
    product: {
        en: "Product",
        th: "สินค้า"
    },
    productCode: {
        en: "Product Code",
        th: "รหัสสินค้า"
    },
    productName: {
        en: "Product Name",
        th: "ชื่อสินค้า"
    },
    partNo: {
        en: "Part No",
        th: "รหัสชิ้นส่วน"
    },
    quantity: {
        en: "Quantity",
        th: "จำนวน"
    },
    qty: {
        en: "Qty",
        th: "จำนวน"
    },
    unitPrice: {
        en: "Unit Price",
        th: "ราคาต่อหน่วย"
    },
    unit: {
        en: "Unit",
        th: "หน่วย"
    },
    discount: {
        en: "Discount",
        th: "ส่วนลด"
    },
    vatShort: {
        en: "VAT",
        th: "VAT"
    },
    total: {
        en: "Total",
        th: "รวม"
    },

    // ----------------------------------------
    // Validation Messages
    // ----------------------------------------
    validationQuantityRequired: {
        en: "Quantity must be greater than 0",
        th: "จำนวนต้องมากกว่า 0"
    },
    validationUnitPriceRequired: {
        en: "Unit price must be greater than 0",
        th: "ราคาต่อหน่วยต้องมากกว่า 0"
    },
    validationDiscountNegative: {
        en: "Discount cannot be negative",
        th: "ส่วนลดต้องไม่ติดลบ"
    },
    validationTotalRequired: {
        en: "Total amount must be greater than 0",
        th: "ยอดรวมต้องมากกว่า 0"
    },
    validationVatNegative: {
        en: "VAT amount cannot be negative",
        th: "ภาษีต้องไม่ติดลบ"
    },
    validationDiscountExceed: {
        en: "Discount cannot exceed sub total amount",
        th: "ส่วนลดต้องไม่เกินยอดรวมย่อย"
    },
    validationTotalGreaterDiscount: {
        en: "Total amount must be greater than discount",
        th: "ยอดรวมต้องมากกว่าส่วนลด"
    },
    validationFixErrors: {
        en: "Please fix validation errors in the details before saving",
        th: "กรุณาแก้ไขข้อผิดพลาดในรายละเอียดก่อนบันทึก"
    },

    // ----------------------------------------
    // Button Labels
    // ----------------------------------------
    save: {
        en: "Save",
        th: "บันทึก"
    },
    cancel: {
        en: "Cancel",
        th: "ยกเลิก"
    },
    delete: {
        en: "Delete",
        th: "ลบ"
    },
    search: {
        en: "Search",
        th: "ค้นหา"
    },
    clear: {
        en: "Clear",
        th: "ล้าง"
    },
    add: {
        en: "Add",
        th: "เพิ่ม"
    },
    edit: {
        en: "Edit",
        th: "แก้ไข"
    },
    close: {
        en: "Close",
        th: "ปิด"
    },
    select: {
        en: "Select",
        th: "เลือก"
    },
    filter: {
        en: "Filter",
        th: "กรอง"
    },
    refresh: {
        en: "Refresh",
        th: "รีเฟรช"
    },
    print: {
        en: "Print",
        th: "พิมพ์"
    },
    export: {
        en: "Export",
        th: "ส่งออก"
    },
    import: {
        en: "Import",
        th: "นำเข้า"
    },
    logout: {
        en: "Logout",
        th: "ออกจากระบบ"
    },

    // ----------------------------------------
    // Section Titles
    // ----------------------------------------
    generalInformation: {
        en: "General Information",
        th: "ข้อมูลทั่วไป"
    },
    salesIssueDetails: {
        en: "Sales Issue Details",
        th: "รายละเอียดสินค้า"
    },
    amounts: {
        en: "Amounts",
        th: "ยอดเงิน"
    },

    // ----------------------------------------
    // Page Titles
    // ----------------------------------------
    salesIssueList: {
        en: "Sales Issue List",
        th: "รายการใบส่งสินค้า"
    },
    salesIssueEdit: {
        en: "Sales Issue",
        th: "ใบส่งสินค้า"
    },
    addNew: {
        en: "Add New",
        th: "เพิ่มใหม่"
    },

    // ----------------------------------------
    // PDF Labels
    // ----------------------------------------
    printPdf: {
        en: "Print PDF",
        th: "พิมพ์ PDF"
    },
    invoice: {
        en: "Invoice",
        th: "ใบแจ้งหนี้"
    },
    deliveryNote: {
        en: "Delivery Note",
        th: "ใบส่งของ"
    },
    receipt: {
        en: "Receipt",
        th: "ใบเสร็จรับเงิน"
    },
    taxInvoice: {
        en: "Tax Invoice",
        th: "ใบกำกับภาษี"
    },
    taxInvoiceMaster: {
        en: "Receipt/Tax Invoice - Original",
        th: "ใบเสร็จรับเงิน/ใบกำกับภาษี-ต้นฉบับ"
    },
    taxInvoiceWithCopies: {
        en: "Receipt/Tax Invoice - Original & Copies",
        th: "ใบเสร็จรับเงิน/ใบกำกับภาษี-ต้นฉบับ-สำเนา(2)"
    },
    generatingPdf: {
        en: "Generating...",
        th: "กำลังสร้าง..."
    },
    savingDocument: {
        en: "Saving document...",
        th: "กำลังบันทึกเอกสาร..."
    },

    // ----------------------------------------
    // Messages
    // ----------------------------------------
    loading: {
        en: "Loading...",
        th: "กำลังโหลด..."
    },
    saving: {
        en: "Saving...",
        th: "กำลังบันทึก..."
    },
    noDataFound: {
        en: "No data found",
        th: "ไม่พบข้อมูล"
    },
    noDetailsYet: {
        en: "No details added yet.",
        th: "ยังไม่มีรายละเอียด"
    },
    clickAddToCreate: {
        en: "Click \"Add\" to create a new row.",
        th: "คลิก \"เพิ่ม\" เพื่อสร้างรายการใหม่"
    },
    confirmDeleteDetailRow: {
        en: "Are you sure you want to delete this detail row?",
        th: "คุณแน่ใจหรือไม่ที่จะลบรายการนี้?"
    },
    confirmDelete: {
        en: "Confirm Delete",
        th: "ยืนยันการลบ"
    },
    confirmCancel: {
        en: "Confirm Cancel",
        th: "ยืนยันการยกเลิก"
    },
    confirmCancelMessage: {
        en: "Are you sure you want to cancel? Unsaved changes will be lost.",
        th: "คุณแน่ใจหรือไม่ที่จะยกเลิก? การเปลี่ยนแปลงที่ไม่ได้บันทึกจะหายไป"
    },
    confirmDeleteMessage: {
        en: "Are you sure you want to delete",
        th: "คุณแน่ใจหรือไม่ที่จะลบ"
    },
    yesCancel: {
        en: "Yes, Cancel",
        th: "ใช่, ยกเลิก"
    },
    yesDelete: {
        en: "Yes, Delete",
        th: "ใช่, ลบ"
    },
    back: {
        en: "Back",
        th: "กลับ"
    },
    errorLoading: {
        en: "Error loading data",
        th: "เกิดข้อผิดพลาดในการโหลดข้อมูล"
    },
    errorSaving: {
        en: "Error saving data",
        th: "เกิดข้อผิดพลาดในการบันทึกข้อมูล"
    },
    errorDeleting: {
        en: "Error deleting data",
        th: "เกิดข้อผิดพลาดในการลบข้อมูล"
    },
    savedSuccessfully: {
        en: "Saved successfully",
        th: "บันทึกสำเร็จ"
    },
    deletedSuccessfully: {
        en: "Deleted successfully",
        th: "ลบสำเร็จ"
    },
    selectParentFirst: {
        en: "Please select the parent filter first.",
        th: "กรุณาเลือกตัวกรองหลักก่อน"
    },

    // ----------------------------------------
    // Placeholders
    // ----------------------------------------
    selectOption: {
        en: "-- Select --",
        th: "-- เลือก --"
    },
    searchPlaceholder: {
        en: "Search...",
        th: "ค้นหา..."
    },

    // ----------------------------------------
    // Workflow Labels
    // ----------------------------------------
    workflowState: {
        en: "Workflow State",
        th: "สถานะกระบวนการ"
    },
    currentState: {
        en: "Current State",
        th: "สถานะปัจจุบัน"
    },

    // ----------------------------------------
    // Actions Column
    // ----------------------------------------
    actions: {
        en: "Actions",
        th: "การดำเนินการ"
    },

    // ----------------------------------------
    // Filter Labels
    // ----------------------------------------
    hideFilters: {
        en: "Hide Filters",
        th: "ซ่อนตัวกรอง"
    },
    showFilters: {
        en: "Show Filters",
        th: "แสดงตัวกรอง"
    },
};

// ========================================
// Translation Functions
// ========================================

/**
 * Get current language
 */
export const getLanguage = () => currentLanguage;

/**
 * Set current language
 * @param {string} lang - Language code ('en' or 'th')
 */
export const setLanguage = (lang) => {
    if (Object.values(LANGUAGES).includes(lang)) {
        currentLanguage = lang;
        // Store in localStorage for persistence
        localStorage.setItem('appLanguage', lang);
    }
};

/**
 * Initialize language from localStorage
 */
export const initLanguage = () => {
    const savedLang = localStorage.getItem('appLanguage');
    if (savedLang && Object.values(LANGUAGES).includes(savedLang)) {
        currentLanguage = savedLang;
    }
};

/**
 * Translate a key to current language
 * @param {string} key - Translation key
 * @param {string} fallback - Fallback text if key not found
 * @returns {string} Translated text
 */
export const t = (key, fallback = null) => {
    const entry = translations[key];
    if (entry) {
        return entry[currentLanguage] || entry[LANGUAGES.EN] || fallback || key;
    }
    return fallback || key;
};

/**
 * Translate with specific language
 * @param {string} key - Translation key
 * @param {string} lang - Language code
 * @returns {string} Translated text
 */
export const tLang = (key, lang) => {
    const entry = translations[key];
    if (entry) {
        return entry[lang] || entry[LANGUAGES.EN] || key;
    }
    return key;
};

/**
 * Add or update translation entries
 * @param {object} entries - Object with translation entries
 */
export const addTranslations = (entries) => {
    Object.assign(translations, entries);
};

/**
 * Get all translations for a specific language
 * @param {string} lang - Language code
 * @returns {object} All translations for the language
 */
export const getAllTranslations = (lang = currentLanguage) => {
    const result = {};
    Object.keys(translations).forEach(key => {
        result[key] = translations[key][lang] || translations[key][LANGUAGES.EN];
    });
    return result;
};

// Initialize language on module load
initLanguage();

export default {
    t,
    tLang,
    setLanguage,
    getLanguage,
    initLanguage,
    addTranslations,
    getAllTranslations,
    LANGUAGES
};
