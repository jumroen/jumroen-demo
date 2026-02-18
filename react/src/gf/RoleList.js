import React, { useEffect, useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import { enquiryRoleAPI, deleteRoleAPI } from "./RoleAPI";
import PaginationControl from "../components/common/PaginationControl";
import ScreenHeader from "../components/common/ScreenHeader";

export default function RoleList() {
  const [roles, setRoles] = useState([]);
  const [filters, setFilters] = useState({ name: "" });
  const [message, setMessage] = useState(null);

  const [pageSize] = useState(14);
  const [totalPages, setTotalPages] = useState(0);
  const navigate = useNavigate();
  const location = useLocation();
  const query = new URLSearchParams(location.search);
  const initialPage = parseInt(query.get("page") || "0", 10);
  const [pageNo, setPageNo] = useState(initialPage);

  const fetchRoles = (page = pageNo) => {
    setMessage("Loading...");
    enquiryRoleAPI(page, pageSize, filters)
      .then((res) => {
        setRoles(res.data.content);
        setTotalPages(res.data.totalPages);
        setPageNo(res.data.number);
        setMessage(null);
      })
      .catch((err) => setMessage(err.message));
  };

  useEffect(() => {
    fetchRoles(pageNo);
  }, []);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFilters((prev) => ({ ...prev, [name]: value }));
  };

  const handleClear = () => {
    setFilters({ name: "" });
    fetchRoles(0);
  };

  const handleEdit = (objectId) => {
    navigate(`/roleEdit/${objectId}?page=${pageNo}`);
  };

  const handleDelete = (objectId) => {
    if (window.confirm("Are you sure to delete this role?")) {
      deleteRoleAPI(objectId)
        .then(() => fetchRoles(0))
        .catch((err) => setMessage(err.message));
    }
  };

  return (
    <div className="container mt-4">

      <div
        className="row align-items-center bg-white border-bottom py-1"
        style={{ position: "sticky", top: 0, zIndex: 1120, marginTop: "4px !important", marginBottom: "4px !important" }}
      >
        <ScreenHeader
          title="Role List"
          rightActions={
            <button
              className="btn btn-success btn-sm"
              onClick={() => navigate(`/roleEdit/-1?page=${pageNo}`)}
            >
              <i className="bi bi-plus-circle me-1"></i> Add
            </button>
          }
        />
      </div>

      {/* Filter */}
      <div className="row mt-2 mb-2">
        <div className="col-sm-4">
          <input
            type="text"
            name="name"
            value={filters.name}
            onChange={handleChange}
            placeholder="Role Name"
            className="form-control"
          />
        </div>
        <div className="col-sm-4">
          <button className="btn btn-primary me-2" onClick={() => fetchRoles(0)}>
            Search
          </button>
          <button className="btn btn-secondary" onClick={handleClear}>
            Clear
          </button>
        </div>
      </div>

      {message && <div className="alert alert-warning">{message}</div>}

      <div className="table-responsive" style={{ maxHeight: "500px", overflowY: "auto" }}>
        <table className="table table-striped table-bordered table-hover">
          <thead className="table-dark" style={{ position: "sticky", top: 0, zIndex: 1020 }}>
            <tr>
              <th>ID</th>
              <th>Role Name</th>
              <th>Actions</th>
            </tr>
          </thead>
          <tbody>
            {roles.map((r) => (
              <tr key={r.objectId}>
                <td>{r.objectId}</td>
                <td>{r.name}</td>
                <td>
                  <button className="btn btn-sm btn-primary me-2" onClick={() => handleEdit(r.objectId)}>
                    Edit
                  </button>
                  <button className="btn btn-sm btn-danger" onClick={() => handleDelete(r.objectId)}>
                    Delete
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      <PaginationControl pageNo={pageNo} totalPages={totalPages} onPageChange={fetchRoles} />
    </div>
  );
}
