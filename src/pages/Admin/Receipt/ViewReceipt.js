// pages/admin/ViewReceipt.js

import React, { useEffect, useMemo, useState } from "react";
import { Container, Row, Col, Form, InputGroup, Button } from "react-bootstrap";
import DataTable from "../../../components/Shared/AdminStyles/DataTable";
import { fetchReceipts } from "../../../services/receiptService";
import { useNavigate } from "react-router-dom";
export default function ViewReceipt() {
  const [search, setSearch] = useState("");
  const [page, setPage] = useState(0);
  const size = 10;
const navigate = useNavigate();

  const [loading, setLoading] = useState(true);
  const [rows, setRows] = useState([]);

  // ✅ Fetch receipts
  const fetchList = async () => {
    setLoading(true);
    try {
      const resp = await fetchReceipts();
      console.log("resp ::", resp);
      const list = Array.isArray(resp.data) ? resp.data : [];

   

      setRows(list);
    } catch (error) {
      console.error("Fetch receipts failed:", error);
      setRows([]);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchList();
  }, []);

  // ✅ Search filter
  const filteredRows = useMemo(() => {
  if (!search.trim()) return rows;

  const s = search.toLowerCase();

  return rows.filter((r) => {
    return Object.values({
      shgName: r.shgName,
      shgCode:r.shgCode,
      block: r.shgBlock,
      district: r.shgDistrict,
      product: r.productName,
      category: r.categoryName,
      subCategory: r.subCategoryName,
      warehouse: r.warehouseName,
      unit: r.unit,
      rate: r.itemRate,
      quantity: r.receiveQuantity,
      amount: r.itemAmount,
      sgst: r.sgstPercent,
      cgst: r.cgstPercent,
      hsn: r.hsnCode,
      members: Array.isArray(r.shgMembersName)
        ? r.shgMembersName.join(", ")
        : "",
    })
      .join(" ")
      .toLowerCase()
      .includes(s);
  });
}, [rows, search]);


  // ✅ Pagination
  const paginatedRows = useMemo(() => {
    const start = page * size;
    return filteredRows.slice(start, start + size);
  }, [filteredRows, page]);

  // ✅ Map table data
const tableData = useMemo(
  () =>
    paginatedRows.map((r, idx) => ({
      id: r.id, // make sure API returns id
      sno: page * size + idx + 1,
      receipt: r.receiptNo || "-",
      shgName: r.shgName || "-",
      shgCode:r.shgCode || "-",
      block: r.shgBlock || "-",
      district: r.shgDistrict || "-",
      product: r.productName || "-",
      rate: r.itemRate || 0,
      
      quantity: r.receiveQuantity || 0,
      amount: r.itemAmount || 0,
      totalAmount: r.totalAmount || 0,
      hsn: r.hsnCode || "-",
      sgst: r.sgstPercent || 0,
      cgst: r.cgstPercent || 0,
      members: Array.isArray(r.shgMembersName)
        ? r.shgMembersName.join(", ")
        : "-",

      action: (
        <Button
          size="sm"
          variant="primary"
          onClick={() => navigate(`/admin/receipt/ShowReceiptPdf/${r.receiptNo}`)}
        >
          View Receipt
        </Button>
      ),
    })),
  [paginatedRows, page, navigate]
);


  // ✅ Columns
const columns = useMemo(
  () => [
    { header: "Receipt.No", accessor: "receipt" },
    
    { header: "SHG Code", accessor: "shgCode" },
    { header: "SHG Name", accessor: "shgName" },
    { header: "District", accessor: "district" },
    { header: "Block", accessor: "block" },
    { header: "Product", accessor: "product" },
    { header: "Rate", accessor: "rate" },
    { header: "Quantity", accessor: "quantity" },
    { header: "ItemAmount", accessor: "amount" },
    { header: "TotalAmount", accessor: "totalAmount" },
    { header: "SGST", accessor: "sgst" },
    { header: "CGST", accessor: "cgst" },
    { header: "HSN", accessor: "hsn" },
    { header: "SHG Members", accessor: "members" },

    // ✅ NEW COLUMN
    { header: "Action", accessor: "action" },
  ],
  []
);


  return (
    <Container
      fluid
      className="p-4"
      style={{ backgroundColor: "#fff0f6", minHeight: "100vh" }}
    >
      <h3 className="mb-3" style={{ color: "#d63384", fontWeight: "bold" }}>
        View Receipts
      </h3>

      {/* Search */}
      <Row className="mb-3 align-items-end">
        <Col md={4}>
          <Form.Label>Search</Form.Label>
          <InputGroup>
            <Form.Control
              placeholder="Search SHG/Product/Warehouse..."
              value={search}
              onChange={(e) => {
                setSearch(e.target.value);
                setPage(0);
              }}
              style={{ borderColor: "#d63384" }}
            />
          </InputGroup>
        </Col>

        <Col md={2} className="mt-2">
          <Button
            variant="outline-danger"
            onClick={() => {
              setSearch("");
              setPage(0);
            }}
          >
            Clear
          </Button>
        </Col>
      </Row>

      {/* Table */}
      <DataTable
        config={{
          columns,
          data: tableData,
          loading,
          search,
          setSearch,
        //  hideSearch :true,
          pageSize: size,
          currentPage: page + 1,
          totalRecords: filteredRows.length,
          setCurrentPage: (p) => setPage(p - 1),
          disablePageSize: true,
        }}
      />
    </Container>
  );
}
