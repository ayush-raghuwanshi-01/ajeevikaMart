
import { toast } from "react-toastify";
import api from "./api";

/**
 * Fetch Sanction Orders
 */
export const fetchSanctionOrders = async (
  { page = 0, size = 10, search = "" } = {}
) => {

  try {

    const res = await api.get(
      "/api/sanctionOrder/getSanctionOrders",
      {
        params: {
          page,
          size,
          search: search || null
        }
      }
    );

    return res;

  } catch (error) {

    console.error("Failed to fetch sanction orders:", error);

    toast.error(
      error?.response?.data?.message ||
      "Failed to load sanction orders"
    );

    return null;
  }
};


export const getSanctionOrderMemberDetailBySONumber = async (sanctionOrderNumber) => {

  if (!sanctionOrderNumber) {
    toast.error("Invalid Sanction Order Number");
    return null;
  }

  try {

    const res = await api.get(
      "/api/sanctionOrder/getSanctionOrderMemberDetailBySONumber",
      {
        params: { sanctionOrderNumber }
      }
    );

    return res;

  } catch (error) {

    console.error("Failed to fetch member details:", error);

    toast.error(
      error?.response?.data?.message ||
      "Failed to load member details"
    );

    return null;
  }
};