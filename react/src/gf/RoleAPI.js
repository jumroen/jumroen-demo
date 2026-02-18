import { apiClient } from "../components/api/APIClient";

// Enquiry (search + pagination)
export const enquiryRoleAPI = (pageNo, pageSize, filters) => {
  return apiClient.post(`/api/roles/enquiry?page=${pageNo}&size=${pageSize}`, filters);
};

// Get by ID
export const getRoleByIdAPI = (objectId) => {
  return apiClient.get(`/api/roles/${objectId}`);
};

// New role (default DTO)
export const newRoleAPI = () => {
  return apiClient.get(`/api/roles/new`);
};

// Save (create or update)
export const saveRoleAPI = (role) => {
  return apiClient.post(`/api/roles`, role);
};

// Delete
export const deleteRoleAPI = (objectId) => {
  return apiClient.delete(`/api/roles/${objectId}`);
};
