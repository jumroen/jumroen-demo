import React, { useEffect, useState } from "react";
import { Modal, Button, Table, Form, InputGroup } from "react-bootstrap";
import { lookupWarehouseAPI } from "../entry-wh/WarehouseAPI";
import PaginationControl from "../components/common/PaginationControl";

// ✅ FIXED: Now uses lookupWarehouseAPI for simple keyword search

export default function WarehouseLookup({ show, onHide, onSelect }) {
  const [warehouses, setWarehouses] = useState([]);
  const [search, setSearch] = useState("");
  const [pageNo, setPageNo] = useState(0);
  const [pageSize, setPageSize] = useState(10);
  const [totalPages, setTotalPages] = useState(0);

  // ✅ Reset search + reload full list when modal opens
  useEffect(() => {
    if (show) {
      setSearch("");
      setPageNo(0);
      fetchData("");
    }
  }, [show]);

  // ✅ Auto refresh when page changes (but not when modal opens)
  useEffect(() => {
    if (show) fetchData(search);
  }, [pageNo, pageSize]);

  const fetchData = (keyword = "") => {
    // ✅ Simple lookup API - just pass keyword
    lookupWarehouseAPI(pageNo, pageSize, keyword)
      .then((res) => {
        const data = res.data?.content || res.data || [];
        setWarehouses(data);
        setTotalPages(res.data?.totalPages || 1);
      })
      .catch((err) => console.error(err));
  };

  const handleSearchClick = () => {
    setPageNo(0);
    fetchData(search);
  };

  const handleClearClick = () => {
    setSearch("");
    setPageNo(0);
    fetchData("");
  };

  const handleRowSelect = (item) => {
    onSelect(item);
  };

  // ✅ NEW: Handle Enter key in search box
  const handleKeyDown = (e) => {
    if (e.key === "Enter") {
      e.preventDefault();
      handleSearchClick();
    }
  };

  return (
    <Modal show={show} onHide={onHide} size="lg" centered backdrop="static">
      <Modal.Header closeButton>
        <Modal.Title style={{ fontSize: "1rem" }}>
          <i className="bi bi-search me-2"></i>Select Warehouse
        </Modal.Title>
      </Modal.Header>
      <Modal.Body>
        {/* 🔍 Search box with Search + Clear button */}
        <InputGroup className="mb-3">
          <Form.Control
            type="text"
            placeholder="Search by ID, Description, or Address..."
            value={search}
            onChange={(e) => setSearch(e.target.value)}
            onKeyDown={handleKeyDown}
            autoFocus
          />
          <button
            type="button"
            className="btn btn-outline-secondary"
            style={{ width: "45px" }}
            onClick={handleSearchClick}
            title="Search"
          >
            <i className="bi bi-search"></i>
          </button>
          <button
            type="button"
            className="btn btn-outline-secondary"
            style={{ width: "45px" }}
            onClick={handleClearClick}
            title="Clear"
          >
            <i className="bi bi-x-circle"></i>
          </button>
        </InputGroup>

        <div style={{ maxHeight: "400px", overflowY: "auto" }}>
          <Table bordered hover size="sm" className="mb-2">
            <thead className="table-light sticky-top">
              <tr>
                <th style={{ width: "120px" }}>ID</th>
                <th>Description</th>
                <th style={{ width: "80px" }}></th>
              </tr>
            </thead>
            <tbody>
              {warehouses.length > 0 ? (
                warehouses.map((item, idx) => (
                  <tr 
                    key={idx} 
                    style={{ cursor: "pointer" }}
                    onDoubleClick={() => handleRowSelect(item)}
                  >
                    <td>{item.transactionId}</td>
                    <td>{item.description}</td>
                    <td style={{ textAlign: "center" }}>
                      <button
                        type="button"
                        className="btn btn-outline-primary btn-sm"
                        onClick={() => handleRowSelect(item)}
                        title="Select"
                      >
                        <i className="bi bi-check-lg"></i>
                      </button>
                    </td>
                  </tr>
                ))
              ) : (
                <tr>
                  <td colSpan="3" className="text-center text-muted py-3">
                    No data found
                  </td>
                </tr>
              )}
            </tbody>
          </Table>
        </div>

        {totalPages > 1 && (
          <PaginationControl
            pageNo={pageNo}
            setPageNo={setPageNo}
            totalPages={totalPages}
          />
        )}
      </Modal.Body>
      <Modal.Footer>
        <Button 
          variant="outline-secondary" 
          size="sm" 
          onClick={() => {
            onSelect(null);
            onHide();
          }}
        >
          <i className="bi bi-x me-1"></i>Clear
        </Button>
        <Button variant="secondary" size="sm" onClick={onHide}>
          Close
        </Button>
      </Modal.Footer>
    </Modal>
  );
}
