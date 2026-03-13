import axios from "axios";

const api = axios.create({
  baseURL: process.env.REACT_APP_API_URL,
  withCredentials: true,
});

// TOKEN INTERCEPTOR — SINGLE SOURCE OF TRUTH
api.interceptors.request.use(
  (config) => {
    // const token = localStorage.getItem("authToken");
    const token = sessionStorage.getItem("authToken");
    console.log("[API INTERCEPTOR] token:", token);

    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }

    return config;
  },
  (error) => Promise.reject(error)
);

export default api;
