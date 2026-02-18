// src/entry-om/SalesIssueDetailsEdit.js
import React, { useState } from "react";
import FormEditDetailsControl from "../components/common/FormEditDetailsControl";
import ProductLookup from "../lookup-wh/ProductLookup";
import { calculateDetailLine, varCalculateDetailLine } from "./OMCommon";

// ✅ Import language support
import { useLanguage } from "../components/common/LanguageContext";

export default function SalesIssueDetailsEdit({ details, setDetails, setDirty, onDetailsChange, vatRate }) {
  const { t } = useLanguage();
  const [showProductLookup, setShowProductLookup] = useState(false);
  const [currentEditingIndex, setCurrentEditingIndex] = useState(null);
  const [validationErrors, setValidationErrors] = useState({}); // ✅ Track validation errors
  
 const fieldDefinitions = [
    { 
      label: t("product"), 
      name: "productObjectId", 
      type: "lookup",
      align: "start",
      width: "200px",
      lookupConfig: {
        displayField: "productId",
        objectIdField: "productObjectId",
        onLookup: (index, row) => {
          setCurrentEditingIndex(index);
          setShowProductLookup(true);
        }
      }
    },
    { label: t("description"), name: "description", type: "text", align: "start", width: "250px" },
    { label: t("partNo"), name: "productVendorPartNo", type: "text", align: "start", width: "150px" },
    { 
      label: t("qty"), 
      name: "quantity", 
      type: "number", 
      align: "end", 
      smartFormat: true,  // ✅ Smart format: shows integer or decimal as needed
      precision: 2,       // ✅ Max 2 decimal places
      width: "100px" 
    },
    { label: t("unit"), name: "unitAmount", type: "number", align: "end", precision: 2, width: "120px", readOnly: false },
    { label: t("discount"), name: "discountAmount", type: "number", align: "end", precision: 2, width: "120px" },
    // ✅ Added transportationAmount field with short label
    { label: t("transportShort"), name: "transportationAmount", type: "number", align: "end", precision: 2, width: "120px" },
    { label: t("vatShort"), name: "vatAmount", type: "number", align: "end", precision: 2, readOnly: true, width: "120px" },
    { label: t("total"), name: "totalAmount", type: "number", align: "end", precision: 2, readOnly: true, width: "120px" },
  ];

  const classDefinitions = [
    // --- String fields ---
    { name: "objectId", type: "text", defaultValue: null },
    { name: "transactionId", type: "text", defaultValue: "" },
    { name: "description", type: "text", defaultValue: "" },
    { name: "productVendorPartNo", type: "text", defaultValue: "" },
    { name: "companyObjectId", type: "text", defaultValue: null },
    { name: "companyId", type: "text", defaultValue: "" },
    { name: "branchObjectId", type: "text", defaultValue: null },
    { name: "branchId", type: "text", defaultValue: "" },
    { name: "salesIssueObjectId", type: "text", defaultValue: null },
    { name: "salesIssueId", type: "text", defaultValue: "" },
    
    // ✅ Product lookup fields
    { name: "productObjectId", type: "text", defaultValue: null },
    { name: "productId", type: "text", defaultValue: "" },
    
    { name: "productSerialObjectId", type: "text", defaultValue: null },
    { name: "productSerialId", type: "text", defaultValue: "" },
    { name: "vatObjectId", type: "text", defaultValue: null },
    { name: "vatId", type: "text", defaultValue: "" },
    { name: "unitObjectId", type: "text", defaultValue: null },
    { name: "unitId", type: "text", defaultValue: "" },

    // --- Number fields with default values ---
    { name: "sequenceNo", type: "number", defaultValue: 0 },
    { name: "status", type: "number", defaultValue: 1 },
    { name: "quantity", type: "number", defaultValue: 1 },
    { name: "unitAmountWithVat", type: "number", defaultValue: 0 },
    { name: "unitAmount", type: "number", defaultValue: 0 },
    { name: "subTotalAmount", type: "number", defaultValue: 0 },
    { name: "subTotalAmountNoVat", type: "number", defaultValue: 0 },
    { name: "subTotalAmountWithVat", type: "number", defaultValue: 0 },
    { name: "masterDiscountAmount", type: "number", defaultValue: 0 },
    { name: "discountAmount", type: "number", defaultValue: 0 },
    { name: "discountAmountWithVat", type: "number", defaultValue: 0 },
    { name: "transportationAmount", type: "number", defaultValue: 0 },
    { name: "transportationAmount2", type: "number", defaultValue: 0 },
    { name: "transportationAmountWithVat", type: "number", defaultValue: 0 },
    { name: "transportationAmountWithVat2", type: "number", defaultValue: 0 },
    { name: "totalDiscountAmount", type: "number", defaultValue: 0 },
    { name: "netTotalAmount", type: "number", defaultValue: 0 },
    { name: "vatAmount", type: "number", defaultValue: 0 },
    { name: "totalAmount", type: "number", defaultValue: 0 },
    { name: "costOfSalesAmount", type: "number", defaultValue: 0 }
  ];

  // ✅ Validation function for sales issue details
  const validateRow = (rowData, index) => {
    const errors = {};
    
    // ✅ STEP 1: Validate input fields first (field-level validation)
    if (rowData.quantity == null || rowData.quantity <= 0) {
      errors.quantity = t("validationQuantityRequired");
    }
    
    if (rowData.unitAmount == null || rowData.unitAmount <= 0) {
      errors.unitAmount = t("validationUnitPriceRequired");
    }
    
    if (rowData.discountAmount == null || rowData.discountAmount < 0) {
      errors.discountAmount = t("validationDiscountNegative");
    }
    
    // ✅ STEP 2: Only proceed with calculation-based validation if field validation passes
    if (Object.keys(errors).length === 0) {
      // Call varCalculateDetailLine to get calculated values
      const calculatedValues = varCalculateDetailLine(rowData, vatRate || 7);
      
      // ✅ STEP 3: Validate calculated values
      
      // Validate total amount > 0
      if (calculatedValues.totalAmount <= 0) {
        errors.totalAmount = t("validationTotalRequired");
      }
      
      // Validate VAT amount >= 0
      if (calculatedValues.vatAmount < 0) {
        errors.vatAmount = t("validationVatNegative");
      }
      
      // Validate net total amount >= discount amount
      if (calculatedValues.netTotalAmount < 0) {
        errors.discountAmount = t("validationDiscountExceed");
      }
      
      // Validate total amount > discount amount (business rule)
      if (calculatedValues.totalAmount < rowData.discountAmount) {
        errors.totalAmount = t("validationTotalGreaterDiscount");
      }
    }
    
    return {
      valid: Object.keys(errors).length === 0,
      errors
    };
  };

  // ✅ Handle product selection from lookup - NULL-SAFE
  const handleProductSelect = (selectedProduct) => {
    if (currentEditingIndex === null) return;

    const updated = [...details];

    // ✅ Handle NULL (Clear button clicked)
    if (!selectedProduct) {
      updated[currentEditingIndex] = {
        ...updated[currentEditingIndex],
        productObjectId: null,
        productId: "",
        description: "",
        productVendorPartNo: "",
        unitAmount: 0,
      };
      
      // ✅ Recalculate with zeros
      const recalculated = calculateDetailLine(updated[currentEditingIndex], vatRate || 7);
      updated[currentEditingIndex] = recalculated;
      
      setDetails(updated);
      setShowProductLookup(false);
      setCurrentEditingIndex(null);
      if (setDirty) setDirty(true);
      
      // ✅ Trigger parent calculation
      if (onDetailsChange) {
        onDetailsChange(updated);
      }
      
      return;
    }

    // ✅ Normal selection (product selected)
    console.log('Product selected:', selectedProduct);
    console.log('Using vatRate:', vatRate || 7);

    updated[currentEditingIndex] = {
      ...updated[currentEditingIndex],
      productObjectId: selectedProduct.objectId,
      productId: selectedProduct.transactionId,
      description: selectedProduct.description || "",
      productVendorPartNo: selectedProduct.vendorPartNo || "",
      unitAmount: selectedProduct.salesUnitPrice || 0,
    };
    
    // ✅ Use common calculation function with vatRate
    const recalculated = calculateDetailLine(updated[currentEditingIndex], vatRate || 7);
    updated[currentEditingIndex] = recalculated;
    
    console.log('Recalculated row:', recalculated);
    
    // ✅ Validate after product selection
    const { valid, errors } = validateRow(recalculated, currentEditingIndex);
    if (!valid) {
      setValidationErrors(prev => ({
        ...prev,
        [currentEditingIndex]: errors
      }));
    } else {
      setValidationErrors(prev => {
        const newErrors = { ...prev };
        delete newErrors[currentEditingIndex];
        return newErrors;
      });
    }
    
    setDetails(updated);
    
    // ✅ Trigger parent calculation immediately
    if (onDetailsChange) {
      console.log('Calling onDetailsChange after product selection');
      onDetailsChange(updated);
    }
    
    setShowProductLookup(false);
    setCurrentEditingIndex(null);
    if (setDirty) setDirty(true);
  };

  // ✅ Custom computation logic with validation
  const handleRowChange = (row, fieldName, value) => {
    const updatedRow = { ...row, [fieldName]: value };
    
    console.log('handleRowChange - field:', fieldName, 'value:', value, 'vatRate:', vatRate || 7);
    
    // ✅ Use calculateDetailLine from OMCommon.js
    const recalculatedRow = calculateDetailLine(updatedRow, vatRate || 7);
    
    console.log('Row after calculation:', recalculatedRow);
    
    return recalculatedRow;
  };

  // ✅ Enhanced handleCellChange with validation - returns validation result
  const handleCellChangeWithValidation = (index, field, value, updatedRow) => {
    // Validate the updated row
    const { valid, errors } = validateRow(updatedRow, index);
    
    if (!valid) {
      setValidationErrors(prev => ({
        ...prev,
        [index]: errors
      }));
    } else {
      setValidationErrors(prev => {
        const newErrors = { ...prev };
        delete newErrors[index];
        return newErrors;
      });
    }
    
    // ✅ Return validation result so FormEditDetailsControl can decide whether to proceed
    return { valid, errors };
  };

  // ✅ Enhanced handleSave with validation check
  const handleSaveValidation = (index, rowData) => {
    // Validate before allowing save
    const { valid, errors } = validateRow(rowData, index);
    
    if (!valid) {
      setValidationErrors(prev => ({
        ...prev,
        [index]: errors
      }));
      return false; // Prevent save
    }
    
    // Clear validation errors
    setValidationErrors(prev => {
      const newErrors = { ...prev };
      delete newErrors[index];
      return newErrors;
    });
    
    return true; // Allow save
  };

  // ✅ Clear validation errors when row is deleted
  const handleDeleteValidation = (index) => {
    setValidationErrors(prev => {
      const newErrors = { ...prev };
      delete newErrors[index];
      return newErrors;
    });
  };

  // ✅ Check if there are any validation errors
  const hasValidationErrors = Object.keys(validationErrors).length > 0;

  return (
    <>
      {/* ✅ Show global validation warning */}
      {hasValidationErrors && (
        <div className="alert alert-warning alert-dismissible fade show mb-3" role="alert">
          <i className="bi bi-exclamation-triangle-fill me-2"></i>
          {t("validationFixErrors")}
          <button
            type="button"
            className="btn-close"
            onClick={() => setValidationErrors({})}
            aria-label="Close"
          ></button>
        </div>
      )}

      <FormEditDetailsControl
        title={t("salesIssueDetails")}
        details={details}
        setDetails={setDetails}
        fieldDefinitions={fieldDefinitions}
        classDefinitions={classDefinitions}
        setDirty={setDirty}
        onRowChange={handleRowChange}
        onDetailsChange={onDetailsChange}
        // ✅ Pass validation props
        validationErrors={validationErrors}
        onCellChangeValidation={handleCellChangeWithValidation}
        onSaveValidation={handleSaveValidation}
        onDeleteValidation={handleDeleteValidation}
      />

      {/* ✅ Product Lookup Modal */}
      <ProductLookup
        show={showProductLookup}
        onHide={() => {
          setShowProductLookup(false);
          setCurrentEditingIndex(null);
        }}
        onSelect={handleProductSelect}
      />
    </>
  );
}
