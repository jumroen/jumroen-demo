import React from "react";
import { useNavigate } from "react-router-dom";
import FormListControl from "../components/common/FormListControl";
import { enquirySalesIssueAPI, deleteSalesIssueAPI } from "./SalesIssueAPI.js";

// ✅ Import from DateTimeFormatter
import { getDefaultDateRange } from "../components/common/DateTimeFormatter";

// ✅ Import language support
import { useLanguage } from "../components/common/LanguageContext";

// ✅ Import lookup APIs
import { enquiryWarehouseAPI } from "../entry-wh/WarehouseAPI";
import { enquiryTransactionSourceAPI } from "../entry-cf/TransactionSourceAPI";
import { enquiryTransactionTypeAPI } from "../entry-cf/TransactionTypeAPI";
import { enquirySalesTeamAPI } from "../entry-cf/SalesTeamAPI";
import { enquirySalesPersonAPI } from "../entry-cf/SalesPersonAPI";
import { enquiryWorkflowStateAPI } from "../entry-wf/WorkflowStateAPI";
import { enquiryAccountAPI } from "../entry-cf/AccountAPI";
import { enquiryContactPersonAPI } from "../entry-cf/ContactPersonAPI";

export default function SalesIssueList() {
  const navigate = useNavigate();
  const { t } = useLanguage();

  const columns = [
    { key: "transactionId", label: t("id"), align: "start" },
    { key: "entryDate", label: t("entryDate"), align: "center", type: "date" },
    //{ key: "modifiedDate", label: t("modifiedDate"), align: "center", type: "date" },
    //{ key: "transactionDate", label: t("transactionDate"), align: "center", type: "date" },
    { key: "accountName", label: t("account"), align: "start" },
    { key: "accountContactName", label: t("contact"), align: "start" },
    //{ key: "contactPersonId", label: t("contactPerson"), align: "start" },
    // { key: "description", label: t("description"), align: "start" },
    // { key: "amount", label: t("amount"), align: "end", type: "number2" },
    // { key: "totalProductAmountNoVat", label: "Total Product Amount No Vat", align: "end", type: "number2" },
    // { key: "totalProductAmountWithVat", label: "Total Product Amount With Vat", align: "end", type: "number2" },
    // { key: "masterDiscountAmount", label: t("masterDiscountAmount"), align: "end", type: "number2" },
    // { key: "totalDiscountAmount", label: t("totalDiscountAmount"), align: "end", type: "number2" },
    // { key: "totalTransportationAmount", label: t("transportationAmount"), align: "end", type: "number2" },
    // { key: "totalTransportationAmount2", label: "Total Transportation Amount2", align: "end", type: "number2" },
    // { key: "totalVatAmount", label: t("totalVatAmount"), align: "end", type: "number2" },
    // { key: "subTotalAmount", label: t("subTotalAmount"), align: "end", type: "number2" },
    // { key: "netTotalAmount", label: t("netTotalAmount"), align: "end", type: "number2" },
    { key: "totalAmount", label: t("totalAmount"), align: "end", type: "number2" },
    //{ key: "companyId", label: t("company"), align: "start" },
    //{ key: "branchId", label: t("branch"), align: "start" },
    { key: "enteredUserId", label: t("enteredUser"), align: "start" },
    { key: "assignedToSalesTeamId", label: t("salesTeam"), align: "start" },
    { key: "assignedToSalesPersonId", label: t("salesPerson"), align: "start" },
    // ✅ Workflow state column - uses currentWorkflowStateId from DTO
    { key: "currentWorkflowStateId", label: t("status"), align: "center" },
    // { key: "fromWarehouseId", label: t("fromWarehouse"), align: "start" },
    // { key: "transactionSourceId", label: t("transactionSource"), align: "start" },
    // { key: "transactionTypeId", label: t("transactionType"), align: "start" },
    // { key: "vatId", label: t("vat"), align: "start" },
    // { key: "paymentMethodId", label: t("paymentMethod"), align: "start" },
    // { key: "paymentTermId", label: t("paymentTerm"), align: "start" },
    // { key: "postingAnalysisCodeSetId", label: t("postingAnalysisCodeSet"), align: "start" },
    ];

  const filtersConfig = [
    // ✅ Row 1: Basic filters
    { 
      name: "transactionId", 
      label: t("id"),
      placeholder: t("transactionId"),
      type: "text",
      colClass: "col-md-1"
    },
    { 
      name: "externalId", 
      label: t("externalId"),
      placeholder: t("externalId"),
      type: "text",
      colClass: "col-md-1"
    },
    { 
      name: "entryDate", 
      label: t("entryDate"),
      type: "dateRange",
      colClass: "col-md-3",
      // ✅ Use DateTimeFormatter function
      defaultValue: getDefaultDateRange(30)
    },

    // ✅ Row 2: Lookup filters
    {
      name: "fromWarehouse.transactionId:eq",
      label: t("fromWarehouse"),
      placeholder: t("warehouse"),
      type: "lookup",
      colClass: "col-md-2",
      lookupConfig: {
        fetchAPI: enquiryWarehouseAPI,
        displayField: "transactionId",
        descriptionField: "description",
        valueField: "transactionId"
      }
    },

    // ✅ Account → Contact Person (Cascade)
    {
      name: "account.transactionId:eq",
      label: t("account"),
      placeholder: t("account"),
      type: "lookup",
      colClass: "col-md-2",
      lookupConfig: {
        fetchAPI: enquiryAccountAPI,
        displayField: "transactionId",
        descriptionField: "accountName",
        valueField: "transactionId",
        cascadeTo: ["contactPerson.transactionId:eq"]
      }
    },
    {
      name: "contactPerson.transactionId:eq",
      label: t("contact"),
      placeholder: t("contactPerson"),
      type: "lookup",
      colClass: "col-md-2",
      lookupConfig: {
        fetchAPI: enquiryContactPersonAPI,
        displayField: "transactionId",
        descriptionField: "firstName",
        valueField: "transactionId",
        cascadeFrom: {
          field: "account.transactionId:eq",
          filterKey: "account.transactionId:eq"
        },
        requireCascade: true
      }
    },

    // { 
    //   name: "transactionSource.transactionId:eq", 
    //   label: t("transactionSource"),
    //   placeholder: t("transactionSource"),
    //   type: "lookup",
    //   colClass: "col-md-2",
    //   lookupConfig: {
    //     fetchAPI: enquiryTransactionSourceAPI,
    //     displayField: "transactionId",
    //     descriptionField: "description",
    //     valueField: "transactionId"
    //   }
    // },
    // { 
    //   name: "transactionType.transactionId:eq", 
    //   label: t("transactionType"),
    //   placeholder: t("transactionType"),
    //   type: "lookup",
    //   colClass: "col-md-2",
    //   lookupConfig: {
    //     fetchAPI: enquiryTransactionTypeAPI,
    //     displayField: "transactionId",
    //     descriptionField: "description",
    //     valueField: "transactionId"
    //   }
    // },

    // ✅ Sales Team → Sales Person (Cascade)
    { 
      name: "assignedToSalesTeam.transactionId:eq", 
      label: t("salesTeam"),
      placeholder: t("salesTeam"),
      type: "lookup",
      colClass: "col-md-2",
      lookupConfig: {
        fetchAPI: enquirySalesTeamAPI,
        displayField: "transactionId",
        descriptionField: "description",
        valueField: "transactionId",
        cascadeTo: ["assignedToSalesPerson.transactionId:eq"]
      }
    },
    { 
      name: "assignedToSalesPerson.transactionId:eq", 
      label: t("salesPerson"),
      placeholder: t("salesPerson"),
      type: "lookup",
      colClass: "col-md-2",
      lookupConfig: {
        fetchAPI: enquirySalesPersonAPI,
        displayField: "transactionId",
        descriptionField: "description",
        valueField: "transactionId",
        cascadeFrom: {
          field: "assignedToSalesTeam.transactionId:eq",
          filterKey: "salesTeam.transactionId:eq"
        },
        requireCascade: true
      }
    },

    // ✅ Status filter (Workflow State)
    { 
      name: "workflowTransaction.currentWorkflowState.transactionId:eq", 
      label: t("status"),
      placeholder: t("status"),
      type: "lookup",
      colClass: "col-md-2",
      lookupConfig: {
        fetchAPI: (page, size, filters) => enquiryWorkflowStateAPI(page, size, {
          ...filters,
          "workflowDefinition.transactionId:eq": "OM_SALES_ISSUE"
        }),
        displayField: "transactionId",
        descriptionField: "description",
        valueField: "transactionId"
      }
    },
  ];

  const actions = (row) => (
    <>
      <button
        className="btn-icon-only text-primary me-2 btn-sm"
        onClick={() => navigate(`/salesIssueEdit/${row.objectId}`)}
      >
        <i className="bi bi-pencil-square"></i>
        <span>{t("edit")}</span>
      </button>
    </>
  );

  return (
    <FormListControl
      title={t("salesIssueList")}
      fetchData={enquirySalesIssueAPI}
      columns={columns}
      filtersConfig={filtersConfig}
      actions={actions}
      actionNew={
        <button
          className="btn btn-success btn-sm"
          onClick={() => navigate(`/salesIssueEdit/-1`)}
        >
          <i className="bi bi-plus-circle me-1"></i> {t("add")}
        </button>
      }
      maxTableHeight="500px"
    />
  );
}
