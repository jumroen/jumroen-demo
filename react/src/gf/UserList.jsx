import React, { useEffect, useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import { enquiryUserAPI, deleteUserAPI } from "./UserAPI";
import PaginationControl from "../components/common/PaginationControl";
import { useAuth } from "../context/AuthenticationContext";
import ScreenHeader from "../components/common/ScreenHeader";

export default function UserList() {
    const { authData } = useAuth();

    const [users, setUsers] = useState([]);
    const [filters, setFilters] = useState({ username: "", role: "", company: "" });
    const [message, setMessage] = useState(null);

    const [pageSize] = useState(14);
    const [totalPages, setTotalPages] = useState(0);
    const navigate = useNavigate();
    const location = useLocation();
    const query = new URLSearchParams(location.search);
    const initialPage = parseInt(query.get("page") || "0", 10);
    const [pageNo, setPageNo] = useState(initialPage);

    const fetchUsers = (page = pageNo) => {
        setMessage("Loading...");
        enquiryUserAPI(page, pageSize, filters)
            .then((res) => {
                setUsers(res.data.content);
                setTotalPages(res.data.totalPages);
                setPageNo(res.data.number);
                setMessage(null);
            })
            .catch((err) => setMessage(err.message));
    };

    useEffect(() => {
        fetchUsers(pageNo);
    }, []);

    const handleChange = (e) => {
        const { name, value } = e.target;
        setFilters((prev) => ({ ...prev, [name]: value }));
    };

    const handleClear = () => {
        setFilters({ username: "", role: "", company: "" });
        fetchUsers(0);
    };

    const handleEdit = (objectId) => {
        navigate(`/userEdit/${objectId}?page=${pageNo}`);
    };

    const handleDelete = (objectId) => {
        if (window.confirm("Are you sure to delete this user?")) {
            deleteUserAPI(objectId)
                .then(() => fetchUsers(0))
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
                    title="User List"
                    rightActions={
                        <button
                            className="btn btn-success btn-sm"
                            onClick={() => navigate(`/userEdit/-1?page=${pageNo}`)}
                        >
                            <i className="bi bi-plus-circle me-1"></i> Add
                        </button>
                    }
                />
            </div>

            {/* 🔹 Search Form */}
            <div className="row bg-light p-2 border-bottom">
                <div className="col-md-3">
                    <input
                        type="text"
                        name="username"
                        value={filters.username}
                        onChange={handleChange}
                        className="form-control form-control-sm"
                        placeholder="Username"
                    />
                </div>
                <div className="col-md-3">
                    <input
                        type="text"
                        name="role"
                        value={filters.role}
                        onChange={handleChange}
                        className="form-control form-control-sm"
                        placeholder="Role"
                    />
                </div>
                <div className="col-md-3">
                    <input
                        type="text"
                        name="company"
                        value={filters.company}
                        onChange={handleChange}
                        className="form-control form-control-sm"
                        placeholder="Company"
                    />
                </div>
                <div className="col-md-3 d-flex">
                    <button className="btn btn-primary btn-sm me-2" onClick={() => fetchUsers(0)}>
                        <i className="bi bi-search"></i> Search
                    </button>
                    <button className="btn btn-secondary btn-sm" onClick={handleClear}>
                        <i className="bi bi-x-circle"></i> Clear
                    </button>
                </div>
            </div>

            {message && <div className="alert alert-warning">{message}</div>}

            <div className="table-responsive" style={{ maxHeight: "500px", overflowY: "auto" }}>
                <table className="table table-striped table-bordered table-hover">
                    <thead className="table-dark" style={{ position: "sticky", top: 0, zIndex: 1020 }}>
                        <tr>
                            <th>Username</th>
                            <th>Enabled</th>
                            <th>Roles</th>
                            <th>Company</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        {users.map((u) => (
                            <tr key={u.objectId}>
                                <td>{u.username}</td>
                                <td>{u.enabled ? "Yes" : "No"}</td>
                                <td>{u.roles?.join(", ")}</td>
                                <td>{u.companyName}</td>
                                <td>
                                    <button
                                        className="btn btn-sm btn-primary me-2"
                                        onClick={() => handleEdit(u.objectId)}
                                    >
                                        Edit
                                    </button>
                                    <button className="btn btn-sm btn-danger" onClick={() => handleDelete(u.objectId)}>
                                        Delete
                                    </button>
                                </td>
                            </tr>
                        ))}
                        {users.length === 0 && (
                            <tr>
                                <td colSpan="5" className="text-center">
                                    No users found.
                                </td>
                            </tr>
                        )}
                    </tbody>
                </table>
            </div>

            <PaginationControl pageNo={pageNo} totalPages={totalPages} onPageChange={fetchUsers} />
        </div>
    );
}
