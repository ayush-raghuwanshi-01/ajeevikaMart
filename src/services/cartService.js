import api from "./api";

const API_BASE_URL = process.env.REACT_APP_API_URL;

// const API_BASE_URL = "http://localhost:8080/aajiveekamart/api";

export const updateCart = (cartId, quantity, totalPrice) => {
  return api.put(`${API_BASE_URL}/cart/${cartId}`, {
    quantity,
    totalPrice
  });
};
