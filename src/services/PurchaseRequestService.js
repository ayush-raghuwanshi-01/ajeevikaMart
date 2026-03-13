import api from "./api";

const BASE = process.env.REACT_APP_API_URL || "";

// Main Product Request API
//const API_PRODUCT_LIST = `${BASE}/department/fetchProductReqListUser`;
const API_PRODUCT_LIST = `${BASE}/api/orders/getAllOrders`;

//Action
const ACTION_URL = `${BASE}/department/updateRequirementList`;

/** Normalize DataTables response */
const normalizeResponse = (resp) => ({
  
  data: resp.aaData ?? resp.data ?? [],
  totalRecords: resp.iTotalDisplayRecords ?? 0,
});

/**
 * Build DataTables Params for Purchase Product API
 */
const buildParams = ({
  page = 1,
  pageSize = 10,
  search = "",
  status = "",
  orderStatus = "",
  itemStatus = "",
  district = "",
  block = "",
  localbody = "",
} = {}) => {
  const iDisplayStart = (page - 1) * pageSize;
  const iDisplayLength = pageSize;

  // DataTables requires these fixed 17 columns
  const params = {
    sEcho: 1,
    iColumns: 17,
    sColumns: ",,,,,,,,,,,,,,,",
    iDisplayStart,
    iDisplayLength,
    sSearch: search,
    searchBoxVal: search,
    bRegex: false,
    iSortingCols: 0, // No sorting used for products by backend
    status,
    orderStatus,
    itemStatus,
    district,
    block,
    localbody,
  };

  // Build mandatory columns mDataProp_*, sSearch_*, etc.
  for (let i = 0; i <= 16; i++) {
    params[`mDataProp_${i}`] = i === 0 ? "index" : "function";
    params[`sSearch_${i}`] = "";
    params[`bRegex_${i}`] = false;
    params[`bSearchable_${i}`] = true;
    params[`bSortable_${i}`] = false;
  }

  return params;
};

/**
 * Fetch paginated Purchase Product List
 */
export const fetchPurchaseProductList = async (options = {}) => {
  const params = buildParams(options);

  try {
    const { data } = await api.get(API_PRODUCT_LIST, {
      params,
      withCredentials: true,
    });
    console.log("data::", data);
    return normalizeResponse(data);
  } catch (err) {
    throw err?.response?.data ?? err?.message ?? err;
  }
};

/**
 * Fetch Full Data for Export
 */
export const fetchPurchaseProductListFull = async (options = {}) => {
  // Fetch only total count first
  const first = await fetchPurchaseProductList({
    ...options,
    page: 1,
    pageSize: 1,
  });

  const total = first.totalRecords || 0;
  if (total === 0) return [];

  // Fetch all rows
  const full = await fetchPurchaseProductList({
    ...options,
    page: 1,
    pageSize: total,
  });

  return full.data || [];
};

export default {
  fetchPurchaseProductList,
  fetchPurchaseProductListFull,
  // updateRequirementList
};
