import React, { useEffect, useState } from "react";
import { Modal, Button, Table, Form, InputGroup } from "react-bootstrap";
import { enquiryAnalysisCodeAPI } from "../entry-gl/AnalysisCodeAPI";
import { getEnabledAnalysisGroupsAPI } from "../entry-gf/ProgramAnalysisGroupSchemeAPI";
import PaginationControl from "../components/common/PaginationControl";

/**
 * PostingAnalysisCodeSetEdit - Embedded multi-row Analysis Code editor
 * 
 * ✅ Styled same as SalesIssueEdit using table-form
 * 
 * Displays as multiple rows within a form section:
 * | AnalysisGroup Label | AnalysisCode Input | Description |
 * 
 * Each row has its own lookup popup for selecting AnalysisCode
 * 
 * @param {object} value - Current PostingAnalysisCodeSet {analysisCodes: [...]}
 * @param {function} onChange - Callback when any code changes
 * @param {string} programId - Program ID to filter enabled AnalysisGroups (e.g., "SALE", "PURCHASE", "AR")
 * @param {boolean} readOnly - Disable editing
 */
export default function PostingAnalysisCodeSetEdit({
  value = null,
  onChange,
  programId = "SALE",
  readOnly = false
}) {
  const [analysisGroups, setAnalysisGroups] = useState([]);
  const [selectedCodes, setSelectedCodes] = useState({});
  
  // Active lookup state
  const [activeLookup, setActiveLookup] = useState(null);
  const [lookupData, setLookupData] = useState([]);
  const [lookupSearch, setLookupSearch] = useState("");
  const [lookupPageNo, setLookupPageNo] = useState(0);
  const [lookupTotalPages, setLookupTotalPages] = useState(0);
  const [lookupLoading, setLookupLoading] = useState(false);

  // Collapsed state - default expanded
  const [isExpanded, setIsExpanded] = useState(false);

  // ========================================
  // Load AnalysisGroups
  // ========================================
  useEffect(() => {
    loadAnalysisGroups();
  }, [programId]);

  useEffect(() => {
    if (value?.analysisCodes && Array.isArray(value.analysisCodes)) {
      const codes = {};
      value.analysisCodes.forEach(ac => {
        if (ac) {
          const groupId = ac.analysisGroup?.transactionId || ac.analysisGroupId;
          if (groupId) {
            codes[groupId] = {
              objectId: ac.objectId,
              transactionId: ac.transactionId,
              description: ac.description
            };
          }
        }
      });
      setSelectedCodes(codes);
    }
  }, [value]);

  const loadAnalysisGroups = async () => {
    try {
      const res = await getEnabledAnalysisGroupsAPI(programId);
      const groups = res.data || [];
      // ✅ Sort by analysisGroup transactionId
      groups.sort((a, b) => {
        const idA = (a.transactionId || "").toUpperCase();
        const idB = (b.transactionId || "").toUpperCase();
        return idA.localeCompare(idB);
      });
      setAnalysisGroups(groups);
    } catch (err) {
      console.error("Failed to load AnalysisGroups:", err);
      setAnalysisGroups([]);
    }
  };

  // ========================================
  // Lookup handlers
  // ========================================
  
  const openLookup = (group) => {
    if (readOnly) return;
    setActiveLookup(group);
    setLookupSearch("");
    setLookupPageNo(0);
    fetchLookupData(group.transactionId, "", 0);
  };

  const closeLookup = () => {
    setActiveLookup(null);
    setLookupData([]);
    setLookupSearch("");
  };

  const fetchLookupData = async (analysisGroupId, keyword = "", pageNo = 0) => {
    try {
      setLookupLoading(true);
      const filters = {
        "analysisGroup.transactionId:eq": analysisGroupId
      };
      if (keyword) {
        filters["transactionId:like"] = keyword;
      }

      const res = await enquiryAnalysisCodeAPI(pageNo, 10, filters);
      setLookupData(res.data?.content || res.data || []);
      setLookupTotalPages(res.data?.totalPages || 1);
    } catch (err) {
      console.error("Failed to load AnalysisCodes:", err);
    } finally {
      setLookupLoading(false);
    }
  };

  useEffect(() => {
    if (activeLookup) {
      fetchLookupData(activeLookup.transactionId, lookupSearch, lookupPageNo);
    }
  }, [lookupPageNo]);

  const handleLookupSearch = () => {
    setLookupPageNo(0);
    if (activeLookup) {
      fetchLookupData(activeLookup.transactionId, lookupSearch, 0);
    }
  };

  const handleLookupClear = () => {
    setLookupSearch("");
    setLookupPageNo(0);
    if (activeLookup) {
      fetchLookupData(activeLookup.transactionId, "", 0);
    }
  };

  const handleLookupSelect = (item) => {
    if (!activeLookup) return;
    
    const newCodes = {
      ...selectedCodes,
      [activeLookup.transactionId]: {
        objectId: item.objectId,
        transactionId: item.transactionId,
        description: item.description
      }
    };
    setSelectedCodes(newCodes);
    closeLookup();
    notifyChange(newCodes);
  };

  const handleClearCode = (groupId) => {
    if (readOnly) return;
    const newCodes = { ...selectedCodes };
    delete newCodes[groupId];
    setSelectedCodes(newCodes);
    notifyChange(newCodes);
  };

  const handleLookupKeyDown = (e) => {
    if (e.key === "Enter") {
      e.preventDefault();
      handleLookupSearch();
    }
  };

  // ========================================
  // Notify parent
  // ========================================
  
  const notifyChange = (codes) => {
    if (onChange) {
      const analysisCodes = Object.entries(codes).map(([groupId, code]) => ({
        analysisGroupId: groupId,
        analysisGroup: { transactionId: groupId },
        objectId: code.objectId,
        transactionId: code.transactionId,
        description: code.description
      }));
      
      const description = Object.values(codes)
        .map(c => c.transactionId)
        .filter(Boolean)
        .join("-");

      onChange({
        analysisCodes,
        description,
        transactionId: description
      });
    }
  };

  // ========================================
  // Render
  // ========================================

  return (
    <div className="posting-analysis-code-set-edit pb-5">
      {/* ✅ Toggle Header - Same style as section header */}
      <div
        className="d-flex align-items-center justify-content-between py-1 px-2"
        style={{
          cursor: "pointer",
          userSelect: "none",
          backgroundColor: isExpanded ? "#e9ecef" : "#f8f9fa",
          borderBottom: "1px solid #dee2e6"
        }}
        onClick={() => setIsExpanded(!isExpanded)}
      >
        <span className="mb-0 d-flex align-items-center">
          <i className={`bi bi-${isExpanded ? 'chevron-down' : 'chevron-right'} me-2`}></i>
          <strong>Analysis Codes</strong>
        </span>
        <span className="text-muted small">
          {Object.keys(selectedCodes).length} / {analysisGroups.length}
        </span>
      </div>

      {/* ✅ Collapsible Content - 1 group per row */}
      {isExpanded && (
        <div className="mb-3">
          <table className="table table-form table-striped w-100 mb-0">
            <tbody>
              {analysisGroups.map((group, idx) => (
                <tr key={idx}>
                  <td style={{ width: "20%" }}>
                    <label>{group.description || group.transactionId}</label>
                  </td>
                  <td style={{ width: "30%" }}>
                    <div className={`d-flex ${readOnly ? 'lookup-disabled' : 'lookup-enabled'}`}>
                      <input
                        type="text"
                        className="form-control"
                        value={selectedCodes[group.transactionId]?.transactionId || ""}
                        readOnly
                        placeholder=""
                        style={{ cursor: readOnly ? "default" : "pointer" }}
                        onClick={() => !readOnly && openLookup(group)}
                        title={selectedCodes[group.transactionId]?.description || ""}
                      />
                      {!readOnly && (
                        <>
                          <button
                            type="button"
                            className="btn btn-outline-secondary"
                            onClick={() => openLookup(group)}
                            title="Search"
                          >
                            <i className="bi bi-search"></i>
                          </button>
                          {selectedCodes[group.transactionId] && (
                            <button
                              type="button"
                              className="btn btn-outline-secondary"
                              onClick={() => handleClearCode(group.transactionId)}
                              title="Clear"
                            >
                              <i className="bi bi-x"></i>
                            </button>
                          )}
                        </>
                      )}
                    </div>
                  </td>
                  <td style={{ width: "50%" }}>
                    <span className="text-muted">
                      {selectedCodes[group.transactionId]?.description || ""}
                    </span>
                  </td>
                </tr>
              ))}

              {analysisGroups.length === 0 && (
                <tr>
                  <td colSpan={3} className="text-center text-muted py-3">
                    <div className="spinner-border spinner-border-sm me-2"></div>
                    Loading Analysis Groups...
                  </td>
                </tr>
              )}
            </tbody>
          </table>
        </div>
      )}

      {/* ✅ Lookup Modal - Same style as other lookups */}
      <Modal 
        show={activeLookup !== null} 
        onHide={closeLookup} 
        size="md" 
        centered
        backdrop="static"
      >
        <Modal.Header closeButton>
          <Modal.Title style={{ fontSize: "1rem" }}>
            <i className="bi bi-search me-2"></i>
            {activeLookup?.description || activeLookup?.transactionId || "Select Analysis Code"}
          </Modal.Title>
        </Modal.Header>
        <Modal.Body>
          {/* Search Box */}
          <InputGroup className="mb-3">
            <Form.Control
              type="text"
              placeholder="Search by ID..."
              value={lookupSearch}
              onChange={(e) => setLookupSearch(e.target.value)}
              onKeyDown={handleLookupKeyDown}
              autoFocus
            />
            <Button variant="outline-secondary" onClick={handleLookupSearch}>
              <i className="bi bi-search"></i>
            </Button>
            <Button variant="outline-secondary" onClick={handleLookupClear}>
              <i className="bi bi-x-circle"></i>
            </Button>
          </InputGroup>

          {/* Results Table */}
          <div style={{ maxHeight: "300px", overflowY: "auto" }}>
            <Table bordered hover size="sm" className="mb-2">
              <thead className="table-light sticky-top">
                <tr>
                  <th style={{ width: "120px" }}>ID</th>
                  <th>Description</th>
                  <th style={{ width: "50px" }}></th>
                </tr>
              </thead>
              <tbody>
                {lookupLoading ? (
                  <tr>
                    <td colSpan="3" className="text-center py-3">
                      <div className="spinner-border spinner-border-sm text-primary"></div>
                    </td>
                  </tr>
                ) : lookupData.length > 0 ? lookupData.map((item, idx) => (
                  <tr 
                    key={idx} 
                    style={{ cursor: "pointer" }} 
                    onDoubleClick={() => handleLookupSelect(item)}
                  >
                    <td>{item.transactionId}</td>
                    <td>{item.description}</td>
                    <td className="text-center">
                      <button 
                        type="button" 
                        className="btn btn-outline-primary btn-sm" 
                        onClick={() => handleLookupSelect(item)}
                      >
                        <i className="bi bi-check-lg"></i>
                      </button>
                    </td>
                  </tr>
                )) : (
                  <tr>
                    <td colSpan="3" className="text-center text-muted py-3">
                      No data found
                    </td>
                  </tr>
                )}
              </tbody>
            </Table>
          </div>

          {lookupTotalPages > 1 && (
            <PaginationControl
              pageNo={lookupPageNo}
              totalPages={lookupTotalPages}
              onPageChange={setLookupPageNo}
            />
          )}
        </Modal.Body>
        <Modal.Footer>
          <Button variant="outline-secondary" size="sm" onClick={() => { 
            if (activeLookup) handleClearCode(activeLookup.transactionId); 
            closeLookup(); 
          }}>
            <i className="bi bi-x me-1"></i>Clear
          </Button>
          <Button variant="secondary" size="sm" onClick={closeLookup}>
            Close
          </Button>
        </Modal.Footer>
      </Modal>
    </div>
  );
}
