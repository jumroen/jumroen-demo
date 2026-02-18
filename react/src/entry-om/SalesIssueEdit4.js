import React, { useEffect, useState } from "react";
import { useNavigate, useParams, useLocation } from "react-router-dom";
import {
    getSalesIssueAPI,
    newSalesIssueAPI,
    saveSalesIssueAPI
} from "./SalesIssueAPI";
import CompanyLookupModal from "../components/company/CompanyLookupModal";
import ConfirmDialog from "../components/common/ConfirmDialog";
import SalesIssueDetailsEdit from "./SalesIssueDetailsEdit";
import { RenderRowsDouble, RenderRowsSingle } from "../components/common/FormEditControl";
//import { useKeycloak } from "@react-keycloak/web";
//import { useAuth } from "../context/AuthenticationContext"; // ✅ use this, not useKeycloak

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
    const [isDirty, setDirty] = useState(false);
    //const { keycloak, initialized } = useKeycloak();
    //const { authData, loading } = useAuth(); // ✅ from AuthenticationContext

    // ✅ แยก state ของ Details ออกมา
    const [salesIssueDetails, setSalesIssueDetails] = useState([]);

    // โหลดข้อมูล
    useEffect(() => {

        // console.log('SalesIssueEdit.useEffect pass1 check keycloak.authenticated');
        // if (!initialized || !keycloak.authenticated) return; // wait until ready
        // console.log('SalesIssueEdit.useEffect pass2 pass keycloak.authenticated');

        //if (loading || !authData?.token) return; // wait until authenticated

        setMessage("");
        if (isNew) {
            newSalesIssueAPI()
                .then(res => {
                    console.log('newSalesIssueAPI ' + res.data);
                    setSalesIssue(res.data);
                    setSalesIssueDetails(res.data.salesIssueDetails || []);
                    setMessage("");
                })
                .catch(err => setMessage('error1 ' + err.message));
        } else {
            getSalesIssueAPI(objectId)
                .then(res => {
                    console.log('getSalesIssueAPI pass1 ' + res.data);
                    setSalesIssue(res.data);
                    setSalesIssueDetails(res.data.salesIssueDetails || []);
                    console.log('getSalesIssueAPI pass2 ');
                    setMessage("");
                })
                .catch(err => {
                    setMessage('error2 ' + err.message)
                    console.log('getSalesIssueAPI err ' + err.message);
                });
        }
    }, [objectId, isNew]);

    const handleChange = (e) => {
        const { name, value, type } = e.target;
        setSalesIssue(prev => ({
            ...prev,
            [name]: type === "number" ? parseFloat(value) || 0 : value
        }));
        setDirty(true);
        console.log('SalesIssueEdit.handleChange name=' + name + ' value=' + value + ' isDirty=' + isDirty);
    };

    const handleCompanySelect = (company) => {
        setSalesIssue(prev => ({
            ...prev,
            companyObjectId: company.objectId,
            companyName: company.name
        }));
        setDirty(true);
        setShowCompanyModal(false);
    };

    const doSave = () => {
        console.log('doSave pass1 isDirty=' + isDirty + ' salesIssueDetails.length=' + salesIssueDetails.length);
        if (!isDirty) {
            console.log('doSave pass2 return'); 
            navigate(`/salesIssueList?page=${page}`);
            return;
        }
        console.log('doSave pass3 saveSalesIssueAPI');
        saveSalesIssueAPI({ ...salesIssue, salesIssueDetails: salesIssueDetails })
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
        {
            label: "Company",
            name: "companyObjectId",
            type: "lookup",
            lookupConfig: {
                displayField: "companyName", // field ที่จะแสดงใน input
                onLookup: () => setShowCompanyModal(true), // ฟังก์ชันเปิด modal
            }
        }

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

    return (
        <div className="container mt-4 px-2">
            {/* Header */}
            <div
                className="row align-items-center mb-3 bg-white border-bottom py-2 px-2"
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

            {message && <div className="alert alert-danger px-2">{message}</div>}

            {/* Section 1: General */}
            <div className="px-2">
                <table className="table table-striped w-100">
                    <tbody>
                        <RenderRowsDouble
                            fields={fieldDefinitionsGeneral}
                            data={salesIssue}
                            setData={setSalesIssue}
                            handleChange={handleChange}
                        />
                    </tbody>
                </table>
            </div>

            {/* Details Section */}
            <div className="px-2">
                <SalesIssueDetailsEdit
                    details={salesIssueDetails}
                    setDetails={setSalesIssueDetails}
                    setDirty={setDirty}
                />
            </div>

            {/* Section 2: Split Tables */}
            <div className="row mt-3 gx-3">
                <div className="col-md-6 px-2">
                    <table className="table table-striped w-100">
                        <tbody>
                            {/* {renderRowsSingle(fieldDefinitionsRemark)} */}
                        </tbody>
                    </table>
                </div>
                <div className="col-md-6 px-2">
                    <table className="table table-striped w-100">
                        <tbody>
                            <RenderRowsSingle
                                fields={fieldDefinitionsAmounts}
                                data={salesIssue}
                                setData={setSalesIssue}
                                handleChange={handleChange}
                            />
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
