import React, { useEffect, useState } from "react";
import { Modal, Button, Table, Form, InputGroup } from "react-bootstrap";
import { enquiryAnalysisCodeAPI } from "../entry-gl/AnalysisCodeAPI";
import PaginationControl from "../components/common/PaginationControl";

/**
 * AnalysisCodeLookup - Reusable lookup with optional AnalysisGroup filter
 * 
 * @param {boolean} show - Show/hide modal
 * @param {function} onHide - Close modal callback
 * @param {function} onSelect - Selection callback
 * @param {string} analysisGroupId - Optional filter by AnalysisGroup.transactionId
 * @param {string} title - Optional custom modal title
 */
export default function AnalysisCodeLookup({ 
  show, 
  onHide, 
  onSelect, 
  analysisGroupId = null,
  title = "Select Analysis Code"
}) {
  const [analysisCodes, setAnalysisCodes] = useState([]);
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

  // ✅ Auto refresh when page changes
  useEffect(() => {
    if (show) fetchData(search);
  }, [pageNo, pageSize]);

  const fetchData = (keyword = "") => {
    const filters = {};
    
    // ✅ Filter by AnalysisGroup if provided
    if (analysisGroupId) {
      filters["analysisGroup.transactionId:eq"] = analysisGroupId;
    }
    
    // ✅ Add search filter if keyword provided
    if (keyword) {
      filters["transactionId:like"] = keyword;
    }

    enquiryAnalysisCodeAPI(pageNo, pageSize, filters)
      .then((res) => {
        const data = res.data?.content || res.data || [];
        setAnalysisCodes(data);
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

  const handleKeyDown = (e) => {
    if (e.key === "Enter") {
      e.preventDefault();
      handleSearchClick();
    }
  };

  return (
    <Modal show={show} onHide={onHide} size="lg" centered>
      <Modal.Header closeButton>
        <Modal.Title>{title}</Modal.Title>
      </Modal.Header>
      <Modal.Body>
        {/* 🔍 Search box */}
        <InputGroup className="mb-3">
          <Form.Control
            type="text"
            placeholder="Search..."
            value={search}
            onChange={(e) => setSearch(e.target.value)}
            onKeyDown={handleKeyDown}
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

        <Table bordered hover size="sm" className="table-list">
          <thead>
            <tr>
              <th>Transaction Id</th>
              <th>Description</th>
              <th style={{ width: "80px" }}></th>
            </tr>
          </thead>
          <tbody>
            {analysisCodes.map((item, idx) => (
              <tr key={idx}>
                <td>{item.transactionId}</td>
                <td>{item.description}</td>
                <td style={{ textAlign: "center" }}>
                  <button
                    type="button"
                    className="btn btn-outline-secondary"
                    style={{ width: "35px" }}
                    onClick={() => handleRowSelect(item)}
                    title="Select"
                  >
                    <i className="bi bi-check-lg"></i>
                  </button>
                </td>
              </tr>
            ))}
            {analysisCodes.length === 0 && (
              <tr>
                <td colSpan="3" className="text-center text-muted">
                  No data found
                </td>
              </tr>
            )}
          </tbody>
        </Table>

        <PaginationControl
          pageNo={pageNo}
          setPageNo={setPageNo}
          totalPages={totalPages}
        />
      </Modal.Body>
      <Modal.Footer>
        <Button variant="secondary" onClick={onHide}>
          Close
        </Button>
      </Modal.Footer>
    </Modal>
  );
}
