import React, { useEffect, useState } from "react";
import { useNavigate, useParams, useLocation } from "react-router-dom";
import { getRoleByIdAPI, saveRoleAPI, newRoleAPI } from "./RoleAPI";
import ConfirmDialog from "../components/common/ConfirmDialog";

export default function RoleEdit() {
  const { objectId } = useParams();
  const navigate = useNavigate();
  const location = useLocation();
  const isNew = objectId === "-1";

  console.log('RoleEdit objectId=' + objectId + ', isNew=' + isNew);

  const query = new URLSearchParams(location.search);
  const page = query.get("page") || 1;

  const [role, setRole] = useState({ objectId: "", name: "" });
  const [message, setMessage] = useState(null);
  const [confirmCancel, setConfirmCancel] = useState(false);
  const [isDirty, setIsDirty] = useState(false);

  useEffect(() => {
    if (isNew) {
      newRoleAPI()
        .then((res) => setRole(res.data))
        .catch((err) => setMessage(err.message));
    } else {
      getRoleByIdAPI(objectId)
        .then((res) => setRole(res.data))
        .catch((err) => setMessage(err.message));
    }
  }, [objectId, isNew]);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setRole((prev) => ({ ...prev, [name]: value }));
    setIsDirty(true);
  };

  const doSave = () => {
    if (!isDirty) {
      navigate(`/roleList?page=${page}`);
      return;
    }
    saveRoleAPI(role)
      .then(() => navigate(`/roleList?page=${page}`))
      .catch((err) => setMessage(err.message));
  };

  const doCancel = () => {
    navigate(`/roleList?page=${page}`);
  };

  return (
    <div className="container mt-4">
      <div
        className="row align-items-center mb-3 bg-white border-bottom py-2"
        style={{ position: "sticky", top: 0, zIndex: 1020 }}
      >
        <div className="col-sm-6">
          <h4 className="mb-0">{isNew ? "Add New Role" : "Edit Role"}</h4>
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

      <form>
        <div className="row mb-2 py-2 align-items-center">
          <label className="col-sm-2 col-form-label">Role Name</label>
          <div className="col-sm-10">
            <input
              type="text"
              className="form-control"
              name="name"
              value={role.name}
              onChange={handleChange}
            />
          </div>
        </div>
      </form>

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
