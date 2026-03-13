// src/services/categoryService.js
import axios from "axios";

const API_URL = `${process.env.REACT_APP_API_URL}/mpmart/`;

export const getCategories = async () => {
  console.log("category service");
  const response = await axios.get(API_URL+`fetchCategoriesWithChild`);
  return response.data;
};
