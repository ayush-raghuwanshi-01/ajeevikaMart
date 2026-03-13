import { toast } from "react-toastify";
import api from "./api";

export const fetchReceipts = async ({ page = 0, size = 10, search = "" } = {}) => {

    try {
        const res = await api.get("/api/receipt/getAllReceipt", {
            params: {
                page,
                size,
                search: search || null,
            },
        });
        return res;
    } catch (error) {
        console.error("Failed to fetch data from api ", error);
    }

};

export const createReceipt = async (payload) => {
    try {
        const res = await api.post("/api/receipt/addReceipt", payload);

        toast.success("Receipt generated");
        return res.data;
    } catch (error) {
        console.error("Receipt creation failed:", error);

        toast.error(
            error?.response?.data?.message || "Receipt failed to generate"
        );
        throw error; 
    }

}