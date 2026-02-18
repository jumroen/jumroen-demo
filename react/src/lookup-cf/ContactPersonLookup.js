import React, { useEffect, useState } from "react";
import { Modal, Button, Table, Form, InputGroup } from "react-bootstrap";
import { enquiryContactPersonAPI } from "../entry-cf/ContactPersonAPI";
import PaginationControl from "../components/common/PaginationControl";

// ✅ UPDATED: Added Clear button support, Enter key, double-click, better cascade handling

export default function ContactPersonLookup({ show, onHide, onSelect, accountObjectId }) {
  const [contactPersons, setContactPersons] = useState([]);
  const [search, setSearch] = useState("");
  const [pageNo, setPageNo] = useState(0);
  const [pageSize, setPageSize] = useState(10);
  const [totalPages, setTotalPages] = useState(0);
  const [showWarning, setShowWarning] = useState(false);

  console.log("ContactPersonLookup accountObjectId =" + accountObjectId);

  // ✅ Reset search + reload full list when modal opens
  useEffect(() => {
    if (show) {
      setSearch("");
      setPageNo(0);
      setShowWarning(!accountObjectId);
      if (accountObjectId) {
        fetchData("");
      } else {
        setContactPersons([]);
      }
    }
  }, [show, accountObjectId]);

  // ✅ Auto refresh when page changes
  useEffect(() => {
    if (show && accountObjectId) fetchData(search);
  }, [pageNo, pageSize]);

  const fetchData = (keyword = "") => {
    if (!accountObjectId) {
      setContactPersons([]);
      return;
    }

    const filters = {
      "account.objectId:eq": accountObjectId,
      ...(keyword ? { "transactionId:like": keyword } : {})
    };

    enquiryContactPersonAPI(pageNo, pageSize, filters)
      .then((res) => {
        const data = res.data?.content || res.data || [];
        setContactPersons(data);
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

  // ✅ Handle Enter key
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
          <i className="bi bi-search me-2"></i>Select Contact Person
        </Modal.Title>
      </Modal.Header>
      <Modal.Body>
        {/* ⚠️ Warning if no account selected */}
        {showWarning && (
          <div className="alert alert-warning mb-3">
            <i className="bi bi-exclamation-triangle me-2"></i>
            Please select an account first.
          </div>
        )}

        {/* 🔍 Search box */}
        <InputGroup className="mb-3">
          <Form.Control
            type="text"
            placeholder="Search by ID or Name..."
            value={search}
            onChange={(e) => setSearch(e.target.value)}
            onKeyDown={handleKeyDown}
            disabled={!accountObjectId}
            autoFocus={!!accountObjectId}
          />
          <button
            type="button"
            className="btn btn-outline-secondary"
            style={{ width: "45px" }}
            onClick={handleSearchClick}
            disabled={!accountObjectId}
            title="Search"
          >
            <i className="bi bi-search"></i>
          </button>
          <button
            type="button"
            className="btn btn-outline-secondary"
            style={{ width: "45px" }}
            onClick={handleClearClick}
            disabled={!accountObjectId}
            title="Clear"
          >
            <i className="bi bi-x-circle"></i>
          </button>
        </InputGroup>

        <div style={{ maxHeight: "400px", overflowY: "auto" }}>
          <Table bordered hover size="sm" className="mb-2">
            <thead className="table-light sticky-top">
              <tr>
                <th style={{ width: "100px" }}>ID</th>
                <th>Name</th>
                <th style={{ width: "120px" }}>Phone</th>
                <th style={{ width: "60px" }}></th>
              </tr>
            </thead>
            <tbody>
              {contactPersons.length > 0 ? (
                contactPersons.map((item, idx) => (
                  <tr 
                    key={idx}
                    style={{ cursor: "pointer" }}
                    onDoubleClick={() => handleRowSelect(item)}
                  >
                    <td>{item.transactionId}</td>
                    <td>{item.firstName + ' ' + item.lastName}</td>
                    <td>{item.phone + ' ' + item.mobile}</td>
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
                  <td colSpan="4" className="text-center text-muted py-3">
                    {showWarning ? "Select account first" : "No data found"}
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
