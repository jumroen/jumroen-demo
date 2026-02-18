import { apiClient } from "../components/api/APIClient"; // ที่คุณเขียน axios interceptor ไว้แล้ว

// 🔎 ค้นหา/Enquiry
export const enquiryUserAPI = (pageNo, pageSize, filters) => {
  return apiClient.post(`/api/users/enquiry?page=${pageNo}&size=${pageSize}`, filters);
};

// ❌ ลบ
export const deleteUserAPI = (objectId) => {
  return apiClient.delete(`/api/users/${objectId}`);
};

// 📌 ดึงข้อมูลตาม id
export const getUserByIdAPI = (objectId) => {
  return apiClient.get(`/api/users/${objectId}`);
};

// 🆕 สร้าง user ใหม่ (default DTO)
export const newUserAPI = () => {
  return apiClient.get(`/api/users/new`);
};

// 💾 บันทึก user (insert/update)
export const saveUserAPI = (user) => {
  return apiClient.post(`/api/users`, user);
};
