import React, { useEffect, useState } from "react";
import { useNavigate, useParams, useLocation } from "react-router-dom";
import { getUserByIdAPI, saveUserAPI, newUserAPI } from "./UserAPI";
import CompanyLookupModal from "../components/company/CompanyLookupModal";
import ConfirmDialog from "../components/common/ConfirmDialog";

export default function UserEdit() {
    const { objectId } = useParams();
    const navigate = useNavigate();
    const location = useLocation();
    const isNew = objectId === "-1";

    const query = new URLSearchParams(location.search);
    const page = query.get("page") || 1;

    const [user, setUser] = useState({
        objectId: "",
        username: "",
        password: "",
        enabled: true,
        roles: [],
        companyObjectId: "",
        companyName: ""
    });

    const [message, setMessage] = useState(null);
    const [showCompanyModal, setShowCompanyModal] = useState(false);
    const [confirmCancel, setConfirmCancel] = useState(false);
    const [isDirty, setIsDirty] = useState(false);

    useEffect(() => {
        if (isNew) {
            newUserAPI()
                .then(res => setUser(res.data))
                .catch(err => setMessage(err.message));
        } else {
            getUserByIdAPI(objectId)
                .then(res => setUser(res.data))
                .catch(err => setMessage(err.message));
        }
    }, [objectId, isNew]);

    const handleChange = (e) => {
        const { name, value, type, checked } = e.target;
        setUser(prev => ({ ...prev, [name]: type === "checkbox" ? checked : value }));
        setIsDirty(true);
    };

    const handleCompanySelect = (company) => {
        setUser(prev => ({
            ...prev,
            companyObjectId: company.objectId,
            companyName: company.name
        }));
        setIsDirty(true);
        setShowCompanyModal(false);
    };

    const doSave = () => {
        if (!isDirty) {
            navigate(`/userList?page=${page}`);
            return;
        }
        saveUserAPI(user)
            .then(() => navigate(`/userList?page=${page}`))
            .catch(err => setMessage(err.message));
    };

    const doCancel = () => {
        navigate(`/userList?page=${page}`);
    };

    const renderRow = (label, name, type = "text", readOnly = false) => {
        const cls =
            (renderRow.index % 2 === 0 ? "bg-white" : "bg-gray-light") +
            " hover-row row mb-2 py-2 align-items-center";
        renderRow.index++;
        return (
            <div className={cls}>
                <label className="col-sm-2 col-form-label">{label}</label>
                <div className="col-sm-10">
                    <input
                        type={type}
                        className="form-control"
                        name={name}
                        value={user[name]}
                        onChange={handleChange}
                        readOnly={readOnly}
                    />
                </div>
            </div>
        );
    };
    renderRow.index = 0;

    return (
        <div className="container mt-4">
            <div
                className="row align-items-center mb-3 bg-white border-bottom py-2"
                style={{ position: "sticky", top: 0, zIndex: 1020 }}
            >
                <div className="col-sm-6">
                    <h4 className="mb-0">{isNew ? "Add New User" : "Edit User"}</h4>
                </div>
                <div className="col-sm-6 text-end">
                    <button
                        className="btn btn-success me-2"
                        type="button"
                        onClick={doSave}
                    >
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

            <form>
                {renderRow("Username", "username")}
                {renderRow("Password", "password", "password")}
                {/* Enabled checkbox */}
                <div className="row mb-2 py-2 align-items-center bg-white">
                    <label className="col-sm-2 col-form-label">Enabled</label>
                    <div className="col-sm-10">
                        <input
                            type="checkbox"
                            name="enabled"
                            checked={user.enabled}
                            onChange={handleChange}
                        />
                    </div>
                </div>
                {/* Company */}
                <div
                    className={
                        (renderRow.index % 2 === 0 ? "bg-white" : "bg-gray-light") +
                        " hover-row row mb-2 py-2 align-items-center"
                    }
                >
                    <label className="col-sm-2 col-form-label">Company</label>
                    <div className="col-sm-10 d-flex">
                        <input
                            type="text"
                            className="form-control"
                            readOnly
                            value={user.companyName}
                        />
                        <button
                            type="button"
                            className="btn btn-outline-secondary ms-2"
                            onClick={() => setShowCompanyModal(true)}
                        >
                            Lookup
                        </button>
                    </div>
                </div>
            </form>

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

            <style>{`
                .bg-gray-light { background-color: #e9ecef; }
                .hover-row:hover { background-color: #d6d8db; }
            `}</style>
        </div>
    );
}
