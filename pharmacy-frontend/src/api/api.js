import axios from "axios";

const API = axios.create({
  baseURL: "http://localhost:8080"
});

// auth
export const registerUser = (data) =>
  API.post("/users/register", data);

export const loginUser = (data) =>
  API.post("/users/login", data);

// medicines
export const getMedicines = () =>
  API.get("/medicines");

export const searchMedicine = (name) =>
  API.get(`/medicines/search?name=${name}`);

// orders
export const placeOrder = (formData) =>
  API.post("/orders", formData, {
    headers: {
      "Content-Type": "multipart/form-data"
    }
  });

export const getOrderHistory = (userId) =>
  API.get(`/orders/history/${userId}`);

export const reorderMedicine = (orderId) =>
  API.post(`/orders/reorder/${orderId}`);
export const uploadPrescription = (file) => {
  const formData = new FormData();
  formData.append("file", file);

  return API.post("/medicines/prescription-search", formData, {
    headers: {
      "Content-Type": "multipart/form-data"
    }
  });
};