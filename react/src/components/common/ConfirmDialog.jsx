import React from "react";

export default function ConfirmDialog({
    show,
    title = "Confirm",
    message = "Are you sure?",
    icon = "bi bi-question-circle-fill",
    confirmText = "OK",
    cancelText = "Cancel",
    onConfirm,
    onCancel,
}) {
    if (!show) return null;

    return (
        <div className="modal show d-block" tabIndex="-1">
            <div className="modal-dialog modal-dialog-centered">
                <div className="modal-content shadow-lg">
                    <div className="modal-header bg-primary text-white">
                        <h5 className="modal-title">
                            <i className={`${icon} me-2`}></i>
                            {title}
                        </h5>
                        <button type="button" className="btn-close btn-close-white" onClick={onCancel}></button>
                    </div>
                    <div className="modal-body text-center">
                        <i className={`${icon} text-primary`} style={{ fontSize: "3rem" }}></i>
                        <p className="mt-3">{message}</p>
                    </div>
                    <div className="modal-footer">
                        <button className="btn btn-secondary" onClick={onCancel}>
                            {cancelText}
                        </button>
                        <button className="btn btn-primary" onClick={onConfirm}>
                            {confirmText}
                        </button>
                    </div>
                </div>
            </div>
        </div>
    );
}
