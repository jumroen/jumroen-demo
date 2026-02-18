import React, { useEffect, useState } from "react";
import { useNavigate, useParams, useLocation } from "react-router-dom";
import {
    getSalesIssueAPI,
    newSalesIssueAPI,
    saveSalesIssueAPI
} from "./SalesIssueAPI";
import CompanyLookupModal from "../components/company/CompanyLookupModal";
import ConfirmDialog from "../components/common/ConfirmDialog";

export default function SalesIssueEdit() {
    const { objectId } = useParams();
    const navigate = useNavigate();
    const location = useLocation();
    const isNew = objectId === "-1";

    const query = new URLSearchParams(location.search);
    const page = query.get("page") || 1;

    const [salesIssue, setSalesIssue] = useState({});
    const [message, setMessage] = useState(null);
    const [showCompanyModal, setShowCompanyModal] = useState(false);
    const [confirmCancel, setConfirmCancel] = useState(false);
    const [isDirty, setIsDirty] = useState(false);

    // โหลดข้อมูล
    useEffect(() => {
        if (isNew) {
            newSalesIssueAPI()
                .then(res => setSalesIssue(res.data))
                .catch(err => setMessage(err.message));
        } else {
            getSalesIssueAPI(objectId)
                .then(res => setSalesIssue(res.data))
                .catch(err => setMessage(err.message));
        }
    }, [objectId, isNew]);

    const handleChange = (e) => {
        const { name, value, type } = e.target;
        setSalesIssue(prev => ({
            ...prev,
            [name]: type === "number" ? parseFloat(value) || 0 : value
        }));
        setIsDirty(true);
    };

    const handleCompanySelect = (company) => {
        setSalesIssue(prev => ({
            ...prev,
            companyObjectId: company.objectId,
            companyName: company.name
        }));
        setIsDirty(true);
        setShowCompanyModal(false);
    };

    const doSave = () => {
        if (!isDirty) {
            navigate(`/salesIssueList?page=${page}`);
            return;
        }
        saveSalesIssueAPI(salesIssue)
            .then(() => navigate(`/salesIssueList?page=${page}`))
            .catch(err => setMessage(err.message));
    };

    const doCancel = () => {
        navigate(`/salesIssueList?page=${page}`);
    };

    // field definitions
    const fieldDefinitions = [
        { label: "Transaction ID", name: "transactionId" },
        { label: "Entry Date", name: "entryDate", type: "date" },
        { label: "Modified Date", name: "modifiedDate", type: "date" },
        { label: "Transaction Date", name: "transactionDate", type: "date" },
        { label: "Description", name: "description", fullWidth: true },
        { label: "Remark", name: "remark", fullWidth: true },
        { label: "External ID", name: "externalId" },
        { label: "Manual Calculate", name: "manualCalculateStatus", type: "checkbox" },
        { label: "Vat Included Type", name: "vatIncludedType", type: "number" },
        { label: "No Vat Transaction", name: "noVatTransactionStatus", type: "checkbox" },
        { label: "Address Ship To", name: "addressShipTo", fullWidth: true },
        { label: "Address Invoice", name: "addressInvoice", fullWidth: true },
        { label: "Account Name", name: "accountName" },
        { label: "Account Email", name: "accountEmail" },
        { label: "Account Website", name: "accountWebsite" },
        { label: "Account Phone No", name: "accountPhoneNo" },
        { label: "Account Fax No", name: "accountFaxNo" },
        { label: "Account Contact Name", name: "accountContactName" },
        { label: "Account Contact Phone No", name: "accountContactPhoneNo" },
        { label: "Amount", name: "amount", type: "number" },
        { label: "Total Product No Vat", name: "totalProductAmountNoVat", type: "number" },
        { label: "Total Product With Vat", name: "totalProductAmountWithVat", type: "number" },
        { label: "Master Discount Amount", name: "masterDiscountAmount", type: "number" },
        { label: "Total Discount Amount", name: "totalDiscountAmount", type: "number" },
        { label: "Total Transportation Amount", name: "totalTransportationAmount", type: "number" },
        { label: "Total Transportation Amount 2", name: "totalTransportationAmount2", type: "number" },
        { label: "Total Vat Amount", name: "totalVatAmount", type: "number" },
        { label: "Sub Total Amount", name: "subTotalAmount", type: "number" },
        { label: "Net Total Amount", name: "netTotalAmount", type: "number" },
        { label: "Total Amount", name: "totalAmount", type: "number" },
        { label: "Company ID", name: "companyId" },
        { label: "Account Object ID", name: "accountObjectId" },
    ];


    // field definitions
    const fieldDefinitions = [
        { label: "Transaction ID", name: "transactionId" },
        { label: "Entry Date", name: "entryDate", type: "date" },
        { label: "Modified Date", name: "modifiedDate", type: "date" },
        { label: "Transaction Date", name: "transactionDate", type: "date" },

        // full width (textarea)
        { label: "Description", name: "description", type: "textarea", fullWidth: true },
        { label: "Remark", name: "remark", type: "textarea", fullWidth: true },

        // checkbox
        { label: "Manual Calculate", name: "manualCalculateStatus", type: "checkbox" },
        { label: "No Vat Transaction", name: "noVatTransactionStatus", type: "checkbox" },

        // radio button (มี options ให้เลือก)
        {
            label: "Vat Included Type",
            name: "vatIncludedType",
            type: "radio",
            options: ["Include", "Exclude"]
        },

        // select/combobox
        {
            label: "Category",
            name: "category",
            type: "select",
            options: ["Product", "Service", "Other"]
        },

        { label: "External ID", name: "externalId" },

        { label: "Address Ship To", name: "addressShipTo", type: "textarea", fullWidth: true },
        { label: "Address Invoice", name: "addressInvoice", type: "textarea", fullWidth: true },

        { label: "Account Name", name: "accountName" },
        { label: "Account Email", name: "accountEmail" },
        { label: "Account Website", name: "accountWebsite" },
        { label: "Account Phone No", name: "accountPhoneNo" },
        { label: "Account Fax No", name: "accountFaxNo" },
        { label: "Account Contact Name", name: "accountContactName" },
        { label: "Account Contact Phone No", name: "accountContactPhoneNo" },

        { label: "Amount", name: "amount", type: "number" },
        { label: "Total Product No Vat", name: "totalProductAmountNoVat", type: "number" },
        { label: "Total Product With Vat", name: "totalProductAmountWithVat", type: "number" },
        { label: "Master Discount Amount", name: "masterDiscountAmount", type: "number" },
        { label: "Total Discount Amount", name: "totalDiscountAmount", type: "number" },
        { label: "Total Transportation Amount", name: "totalTransportationAmount", type: "number" },
        { label: "Total Transportation Amount 2", name: "totalTransportationAmount2", type: "number" },
        { label: "Total Vat Amount", name: "totalVatAmount", type: "number" },
        { label: "Sub Total Amount", name: "subTotalAmount", type: "number" },
        { label: "Net Total Amount", name: "netTotalAmount", type: "number" },
        { label: "Total Amount", name: "totalAmount", type: "number" },

        { label: "Company ID", name: "companyId" },
        { label: "Account Object ID", name: "accountObjectId" },
    ];


    // render field cell
    const renderCell = (field) => {
        const { label, name, type = "text" } = field;
        const isCheckbox = type === "checkbox" || name.toLowerCase().endsWith("status");

        return (
            <>
                <td style={{ width: "20%" }}><label>{label}</label></td>
                <td style={{ width: "30%" }}>
                    {isCheckbox ? (
                        <input
                            className="form-check-input"
                            type="checkbox"
                            name={name}
                            checked={!!salesIssue[name]}
                            onChange={(e) =>
                                setSalesIssue((prev) => ({
                                    ...prev,
                                    [name]: e.target.checked ? 1 : 0,
                                }))
                            }
                        />
                    ) : (
                        <input
                            type={type}
                            className="form-control"
                            name={name}
                            value={salesIssue[name] || ""}
                            onChange={handleChange}
                        />
                    )}
                </td>
            </>
        );
    };

    // render rows
    const renderRows = () => {
        const rows = [];
        for (let i = 0; i < fieldDefinitions.length;) {
            const field = fieldDefinitions[i];
            if (field.fullWidth) {
                rows.push(
                    <tr key={field.name}>
                        <td style={{ width: "20%" }}><label>{field.label}</label></td>
                        <td colSpan="3">
                            <input
                                type={field.type || "text"}
                                className="form-control"
                                name={field.name}
                                value={salesIssue[field.name] || ""}
                                onChange={handleChange}
                            />
                        </td>
                    </tr>
                );
                i++;
            } else {
                const leftField = fieldDefinitions[i];
                const rightField = fieldDefinitions[i + 1];
                rows.push(
                    <tr key={leftField.name + (rightField ? rightField.name : "")}>
                        {renderCell(leftField)}
                        {rightField ? renderCell(rightField) : <><td></td><td></td></>}
                    </tr>
                );
                i += 2;
            }
        }
        return rows;
    };

    return (
        <div className="container mt-4">
            <div
                className="row align-items-center mb-3 bg-white border-bottom py-2"
                style={{ position: "sticky", top: 0, zIndex: 1020 }}
            >
                <div className="col-sm-6">
                    <h4 className="mb-0">{isNew ? "Add New Sales Issue" : "Edit Sales Issue"}</h4>
                </div>
                <div className="col-sm-6 text-end">
                    <button className="btn btn-success me-2" type="button" onClick={doSave}>
                        <i className="bi bi-save me-1"></i> Save
                    </button>
                    <button
                        className="btn btn-danger"
                        type="button"
                        onClick={() => {
                            if (isDirty) setConfirmCancel(true);
                            else doCancel();
                        }}
                    >
                        <i className="bi bi-x-circle me-1"></i> Cancel
                    </button>
                </div>
            </div>

            {message && <div className="alert alert-danger">{message}</div>}

            <table className="table table-striped">
                <tbody>
                    {renderRows()}

                    {/* Company lookup row */}
                    <tr>
                        <td><label>Company</label></td>
                        <td colSpan="3">
                            <div className="d-flex">
                                <input
                                    type="text"
                                    className="form-control"
                                    readOnly
                                    value={salesIssue.companyName || ""}
                                />
                                <button
                                    type="button"
                                    className="btn btn-outline-secondary ms-2"
                                    onClick={() => setShowCompanyModal(true)}
                                >
                                    Lookup
                                </button>
                            </div>
                        </td>
                    </tr>
                </tbody>
            </table>

            <CompanyLookupModal
                show={showCompanyModal}
                onHide={() => setShowCompanyModal(false)}
                onSelect={handleCompanySelect}
            />

            <ConfirmDialog
                show={confirmCancel}
                title="Confirm Cancel"
                message="Are you sure you want to cancel? Unsaved changes will be lost."
                icon="bi bi-x-circle-fill"
                confirmText="Yes, Cancel"
                cancelText="Back"
                onConfirm={doCancel}
                onCancel={() => setConfirmCancel(false)}
            />
        </div>
    );
}
