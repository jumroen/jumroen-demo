import React, { useEffect, useState } from "react";
import { useNavigate, useParams, useLocation } from "react-router-dom";
import {
    getSalesIssueAPI,
    newSalesIssueAPI,
    saveSalesIssueAPI
} from "./SalesIssueAPI";
import CompanyLookupModal from "../components/company/CompanyLookupModal";
import ConfirmDialog from "../components/common/ConfirmDialog";
import InputNumber from "rc-input-number";
import { formatNumber, parseNumber, handleKeyDown, handleFocus } from "../components/common/NumberFormatter";
import SalesIssueDetailsEdit from "./SalesIssueDetailsEdit";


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

    // ✅ แยก state ของ Details ออกมา
    const [salesIssueDetails, setSalesIssueDetails] = useState([]);

    // โหลดข้อมูล
    useEffect(() => {
        if (isNew) {
            newSalesIssueAPI()
                .then(res => {
                    console.log('salesIssueEdit1 ' + res.data);
                    setSalesIssue(res.data);
                    setSalesIssueDetails(res.data.salesIssueDetails || []);
                })
                .catch(err => setMessage(err.message));
        } else {
            getSalesIssueAPI(objectId)
                .then(res => {
                    console.log('salesIssueEdit2 ' + res.data);
                    setSalesIssue(res.data);
                    setSalesIssueDetails(res.data.salesIssueDetails || []);
                })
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
        saveSalesIssueAPI({ ...salesIssue, details: salesIssueDetails })
            .then(() => navigate(`/salesIssueList?page=${page}`))
            .catch(err => setMessage(err.message));
    };

    const doCancel = () => {
        navigate(`/salesIssueList?page=${page}`);
    };

    // ✅ field definitions section 1
    const fieldDefinitionsGeneral = [
        { label: "Transaction ID", name: "transactionId" },
        { label: "Entry Date", name: "entryDate", type: "date" },
        { label: "Modified Date", name: "modifiedDate", type: "date" },
        { label: "Transaction Date", name: "transactionDate", type: "date" },
        { label: "Description", name: "description", fullWidth: true },
        { label: "Remark", name: "remark", type: "textarea", fullWidth: true },
        { label: "External ID", name: "externalId" },
        { label: "Manual Calculate", name: "manualCalculateStatus", type: "checkbox" },
        {
            label: "Vat Included Type",
            name: "vatIncludedType",
            type: "select",
            options: ["Include", "Exclude"]
        },
        { label: "No Vat Transaction", name: "noVatTransactionStatus", type: "checkbox" },
        { label: "Address Ship To", name: "addressShipTo", type: "textarea", fullWidth: true },
        { label: "Address Invoice", name: "addressInvoice", type: "textarea", fullWidth: true },
        { label: "Account Name", name: "accountName" },
        { label: "Account Email", name: "accountEmail" },
        { label: "Account Website", name: "accountWebsite" },
        { label: "Account Phone No", name: "accountPhoneNo" },
        { label: "Account Fax No", name: "accountFaxNo" },
        { label: "Account Contact Name", name: "accountContactName" },
        { label: "Account Contact Phone No", name: "accountContactPhoneNo" },
    ];

    // ✅ field definitions section 2 (Amount group)
    const fieldDefinitionsAmounts = [
        { label: "Amount", name: "amount", type: "number" },
        { label: "Total Product No Vat", name: "totalProductAmountNoVat", type: "number", pattern: "#,###" },
        { label: "Total Product With Vat", name: "totalProductAmountWithVat", type: "number" },
        { label: "Master Discount Amount", name: "masterDiscountAmount", type: "number" },
        { label: "Total Discount Amount", name: "totalDiscountAmount", type: "number" },
        { label: "Total Transportation Amount", name: "totalTransportationAmount", type: "number" },
        { label: "Total Transportation Amount 2", name: "totalTransportationAmount2", type: "number" },
        { label: "Total Vat Amount", name: "totalVatAmount", type: "number" },
        { label: "Sub Total Amount", name: "subTotalAmount", type: "number" },
        { label: "Net Total Amount", name: "netTotalAmount", type: "number" },
        { label: "Total Amount", name: "totalAmount", type: "number" },
    ];

    // 🔹 ฟังก์ชัน renderCell เดียว ใช้ได้ทั้ง 1 item และ 2 items
    const renderCell = (field) => {
        const { label, name, type = "text", options = [], pattern } = field;

        const inputElement = (() => {
            switch (type) {
                case "checkbox":
                    return (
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
                    );
                case "textarea":
                    return (
                        <textarea
                            className="form-control"
                            name={name}
                            rows={3}
                            value={salesIssue[name] || ""}
                            onChange={handleChange}
                        />
                    );
                case "select":
                    return (
                        <select
                            className="form-select"
                            name={name}
                            value={salesIssue[name] || ""}
                            onChange={handleChange}
                        >
                            <option value="">-- Select --</option>
                            {options.map((opt) => (
                                <option key={opt} value={opt}>{opt}</option>
                            ))}
                        </select>
                    );
                case "number":
                    return (
                        <InputNumber
                            className="text-end"
                            name={name}
                            value={salesIssue[name] ?? 0}
                            min={0}
                            step={1}
                            precision={2}
                            formatter={formatNumber}
                            parser={parseNumber}
                            onChange={(value) =>
                                setSalesIssue((prev) => ({
                                    ...prev,
                                    [name]: value ?? 0,
                                }))
                            }
                            onKeyDown={handleKeyDown}
                            onFocus={handleFocus}                            
                        />
                    );
                default:
                    return (
                        <input
                            type={type}
                            className="form-control"
                            name={name}
                            value={salesIssue[name] || ""}
                            onChange={handleChange}
                        />
                    );
            }
        })();

        return { label, name, inputElement };
    };

    // 🔹 ใช้ table 4 columns (label,input,label,input)
    const renderRowsDouble = (fields) => {
        const rows = [];
        for (let i = 0; i < fields.length;) {
            const leftField = fields[i];
            const rightField = fields[i + 1];

            const left = leftField ? renderCell(leftField) : null;
            const right = rightField ? renderCell(rightField) : null;

            rows.push(
                <tr key={(left?.name || "") + (right?.name || "")}>
                    {left ? (
                        <>
                            <td style={{ width: "20%" }}><label>{left.label}</label></td>
                            <td style={{ width: "30%" }}>{left.inputElement}</td>
                        </>
                    ) : <><td></td><td></td></>}
                    {right ? (
                        <>
                            <td style={{ width: "20%" }}><label>{right.label}</label></td>
                            <td style={{ width: "30%" }}>{right.inputElement}</td>
                        </>
                    ) : <><td></td><td></td></>}
                </tr>
            );
            i += 2;
        }
        return rows;
    };

    // 🔹 ใช้ table 2 columns (label,value) แนวตั้ง column เดียว
    const renderRowsSingle = (fields) => {
        return fields.map((f) => {
            const { label, inputElement, name } = renderCell(f);
            return (
                <tr key={name}>
                    <td style={{ textAlign: "right", width: "50%" }}>
                        <label>{label}</label>
                    </td>
                    <td style={{ width: "50%" }}>{inputElement}</td>
                </tr>
            );
        });
    };

    return (
        <div className="container mt-4">
            {/* Header */}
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

            {/* Section 1: General */}
            <h5 className="mt-3">General Information</h5>
            <table className="table table-striped">
                <tbody>
                    {renderRowsDouble(fieldDefinitionsGeneral)}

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

            {/* Details Section */}
            <SalesIssueDetailsEdit
                details={salesIssueDetails}
                setDetails={setSalesIssueDetails}
            />

            <div className="row mt-3">
                <div className="col-md-6">
                    {/* พื้นที่ว่างสำหรับข้อมูลอื่น */}
                    <table className="table table-striped">
                        <tbody>
                            {/* {renderRowsSingle(fieldDefinitionsRemark)} */}
                        </tbody>
                    </table>
                </div>
                <div className="col-md-6">
                    <table className="table table-striped">
                        <tbody>
                            {renderRowsSingle(fieldDefinitionsAmounts)}
                        </tbody>
                    </table>
                </div>
            </div>

            {/* Modals */}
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
