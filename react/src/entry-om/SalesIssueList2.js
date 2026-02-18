import React from "react";
import { useNavigate } from "react-router-dom";
import FormListControl from "../components/common/FormListControl";
import { enquirySalesIssueAPI, deleteSalesIssueAPI } from "./SalesIssueAPI";

export default function SalesIssueList() {
    const navigate = useNavigate();

    const columns = [
        { key: "transactionId", label: "ID", align: "start" },
        { key: "description", label: "Description", align: "start" },
        { key: "transactionDate", label: "Transaction Date", align: "center" },
        { key: "companyId", label: "Company", align: "start" },
        { key: "totalAmount", label: "Total Amount", align: "end" },
    ];

    const filtersConfig = [
        { name: "id", placeholder: "Sales Issue ID" },
        { name: "description", placeholder: "Description" },
        { name: "company", placeholder: "Company" },
    ];

    const actions = (row) => (
        <>
            <button
                className="btn-icon-only text-primary me-2 btn-sm"
                onClick={() => navigate(`/salesIssueEdit/${row.objectId}`)}
            >
                <i className="bi bi-pencil-square"></i>
                <span>Edit</span>
            </button>

            <button
                className="btn-icon-only text-danger btn-sm"
                onClick={() => deleteSalesIssueAPI(row.objectId)}
            >
                <i className="bi bi-trash-fill"></i>
                <span>Delete</span>
            </button>
        </>
    );

    return (
        <FormListControl
            title="Sales Issue List"
            fetchData={enquirySalesIssueAPI}
            columns={columns}
            filtersConfig={filtersConfig}
            actions={actions}
            actionNew={
                <button
                    className="btn btn-success btn-sm"
                    onClick={() => navigate(`/salesIssueEdit/-1?page=0`)}
                >
                    <i className="bi bi-plus-circle me-1"></i> Add
                </button>
            }
            maxTableHeight="500px"
        />
    );
}
