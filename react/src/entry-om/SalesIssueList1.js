import React, { useEffect, useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import { enquirySalesIssueAPI, deleteSalesIssueAPI } from "./SalesIssueAPI";
import PaginationControl from "../components/common/PaginationControl";
import { useAuth } from "../contexts/AuthenticationContext";
import ScreenHeader from "../components/common/ScreenHeader";

export default function SalesIssueList() {
    const { authData } = useAuth();

    const [salesIssues, setSalesIssues] = useState([]);
    const [filters, setFilters] = useState({ id: "", description: "", company: "" });
    const [message, setMessage] = useState(null);

    const [pageSize] = useState(14);
    const [totalPages, setTotalPages] = useState(0);
    const navigate = useNavigate();
    const location = useLocation();
    const query = new URLSearchParams(location.search);
    const initialPage = parseInt(query.get("page") || "0", 10);
    const [pageNo, setPageNo] = useState(initialPage);

    const fetchSalesIssues = (page = pageNo) => {
        //setMessage("Loading...");
        enquirySalesIssueAPI(page, pageSize, filters)
            .then((res) => {
                console.log(res.data);
                setSalesIssues(res.data.content);
                setTotalPages(res.data.totalPages);
                setPageNo(res.data.number);
                //setMessage(null);
            })
            .catch((err) => setMessage(err.message));
    };

    useEffect(() => {
        fetchSalesIssues(pageNo);
        // eslint-disable-next-line react-hooks/exhaustive-deps
    }, []);

    const handleChange = (e) => {
        const { name, value } = e.target;
        setFilters((prev) => ({ ...prev, [name]: value }));
    };

    const handleClear = () => {
        setFilters({ id: "", description: "", company: "" });
        fetchSalesIssues(0);
    };

    const handleEdit = (objectId) => {
        navigate(`/salesIssueEdit/${objectId}?page=${pageNo}`);
    };

    const handleDelete = (objectId) => {
        if (window.confirm("Are you sure to delete this sales issue?")) {
            deleteSalesIssueAPI(objectId)
                .then(() => fetchSalesIssues(0))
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
                    title="Sales Issue List"
                    rightActions={
                        <button
                            className="btn btn-success btn-sm"
                            onClick={() => navigate(`/salesIssueEdit/-1?page=${pageNo}`)}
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
                        name="id"
                        value={filters.id}
                        onChange={handleChange}
                        className="form-control form-control-sm"
                        placeholder="Sales Issue ID"
                    />
                </div>
                <div className="col-md-3">
                    <input
                        type="text"
                        name="description"
                        value={filters.description}
                        onChange={handleChange}
                        className="form-control form-control-sm"
                        placeholder="Description"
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
                    <button className="btn btn-primary btn-sm me-2" onClick={() => fetchSalesIssues(0)}>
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
                            <th className="text-start">ID</th>
                            <th className="text-start">Description</th>
                            <th className="text-center">Transaction Date</th>
                            <th className="text-start">Company</th>
                            <th className="text-end">Total Amount</th>
                            <th className="text-center">Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        {salesIssues.map((s) => (
                            <tr key={s.objectId}>
                                <td className="text-start">{s.transactionId}</td>
                                <td className="text-start">{s.description}</td>
                                <td className="text-center">{s.transactionDate}</td>
                                <td className="text-start">{s.companyId}</td>
                                <td className="text-end">{s.totalAmount}</td>
                                <td className="text-center">
                                    {/* Edit button */}
                                    <button
                                        className="btn btn-sm btn-primary me-2 position-relative"
                                        onClick={() => handleEdit(s.objectId)}
                                        title="Edit"  // แสดง tooltip บน hover
                                    >
                                        <i className="bi bi-pencil"></i>
                                    </button>

                                    {/* Delete button */}
                                    <button
                                        className="btn btn-sm btn-danger"
                                        onClick={() => handleDelete(s.objectId)}
                                        title="Delete"  // แสดง tooltip บน hover
                                    >
                                        <i className="bi bi-trash"></i>
                                    </button>
                                </td>                            </tr>
                        ))}
                        {salesIssues.length === 0 && (
                            <tr>
                                <td colSpan="6" className="text-center">
                                    No sales issues found.
                                </td>
                            </tr>
                        )}
                    </tbody>
                </table>
            </div>

            <PaginationControl pageNo={pageNo} totalPages={totalPages} onPageChange={fetchSalesIssues} />
        </div>
    );
}
