import React, { useEffect, useMemo, useState } from "react";
import { Container, Row, Col, Form, InputGroup, Button, Modal, Table } from "react-bootstrap";
import DataTable from "../../../components/Shared/AdminStyles/DataTable";
import { fetchShgPaymentDetails, createSanctionOrder } from "../../../services/shgPaymentService";
import { FaEye } from "react-icons/fa";
import Swal from "sweetalert2";
import { useNavigate } from "react-router-dom";

export default function ShgPaymentDetails() {

  const [search, setSearch] = useState("");
  const [page, setPage] = useState(0);
  const size = 10;

  const [loading, setLoading] = useState(true);
  const [sanctionLoading, setSanctionLoading] = useState(false);
  const [rows, setRows] = useState([]);

  const [selectedRow, setSelectedRow] = useState(null); // single source of truth

  const [selectedIds, setSelectedIds] = useState([]);

  const navigate = useNavigate();

  /*------------Checkbox Toggle Handler---------------*/
  const handleSelect = (id) => {
    setSelectedIds(prev => {
      if (prev.includes(id)) {
        return prev.filter(x => x !== id); // remove
      }
      return [...prev, id]; // add
    });
  };



  /* ---------------- FETCH DATA ---------------- */
  const fetchList = async () => {
    setLoading(true);
    try {
      const resp = await fetchShgPaymentDetails();
      setRows(Array.isArray(resp?.data) ? resp.data : []);
    } catch (err) {
      console.error("Fetch Failed:", err);
      setRows([]);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchList();
  }, []);

  /* ---------------- SEARCH FILTER ---------------- */
  const filteredRows = useMemo(() => {
    if (!search.trim()) return rows;

    const s = search.toLowerCase();

    return rows.filter((r) =>
      Object.values({
        orderNumber: r.orderNumber,
        paymentStatus: r.paymentStatus,
        product: r.productName,
        shgCode: r.shgGroupCode,
        shgName: r.shgGroupName,
        mobile: r.shgMobile,
        category: r.socialCategory,
        gender: r.gender,
        quantity: r.quantity,
        amount: r.totalAmount,
      })
        .join(" ")
        .toLowerCase()
        .includes(s)
    );
  }, [rows, search]);

  /* ---------------- PAGINATION ---------------- */
  const paginatedRows = useMemo(() => {
    const start = page * size;
    return filteredRows.slice(start, start + size);
  }, [filteredRows, page]);

  /* ---------------- TABLE DATA ---------------- */
  const tableData = useMemo(
    () =>
      paginatedRows.map((r, idx) => ({
        sno: page * size + idx + 1,
        orderItemId: r.orderItemId || 0,
        orderId: r.orderId || 0,
        orderNo: r.orderNumber || 0,
        date: r.orderDate || "-",
        status: r.paymentStatus || "-",
        shgCode: r.shgGroupCode || "-",
        shgName: r.shgGroupName || "-",
        mobile: r.shgMobile || "-",
        product: r.productName || "-",
        qty: r.quantity || 0,
        price: r.unitPrice || 0,
        mrp: r.priceMrp || 0,
        totalPrice: r.priceMrp * r.quantity,
        isSelected: selectedIds.includes(r.orderItemId),
        sanctioned: r.sanctioned || false,
        original: r
      })),
    [paginatedRows, page, selectedIds]
  );

  /* ---------------- COLUMNS ---------------- */
  const columns = useMemo(
    () => [

      {
        header: "Select Items",
        accessor: "select",
        render: (row) => {

          if (row.sanctioned === true) {
            return (
              <span
                style={{
                  color: "#d63384",
                  fontWeight: "bold",
                  fontSize: 18
                }}
                title="Already Sanctioned"
              >
                ✓
              </span>
            );
          }

          return (
            <input
              type="checkbox"
              checked={selectedIds.includes(row.orderItemId)}
              onChange={() => handleSelect(row.orderItemId)}
              style={{
                width: 18,
                height: 18,
                accentColor: "#d63384",
                cursor: "pointer"
              }}
            />
          );
        }
      },



      { header: "S.No", accessor: "sno" },
      { header: "Item Id", accessor: "orderItemId" },
      { header: "Order Id", accessor: "orderId" },
      { header: "Order No", accessor: "orderNo" },
      { header: "Date", accessor: "date" },
      { header: "Payment Status", accessor: "status" },
      { header: "SHG Code", accessor: "shgCode" },
      { header: "SHG Name", accessor: "shgName" },
      { header: "Mobile", accessor: "mobile" },
      { header: "Product", accessor: "product" },
      { header: "Qty", accessor: "qty" },
      // { header: "Unit Price", accessor: "price" },
      { header: "Price", accessor: "mrp" },
      { header: "TotalAmount", accessor: "totalPrice" },


      {
        header: "View",
        accessor: "view",
        render: (row) => (
          <FaEye
            style={{ cursor: "pointer", color: "#d63384", fontSize: 18 }}
            title="View Bank Details"
            onClick={() => setSelectedRow(row.original)}
          />
        ),
      },
    ],
    [selectedIds, paginatedRows]
  );

  const memberBankList = selectedRow?.memberBankDetailsDtoList || [];

  /* ---------------- UI ---------------- */
  return (
    <Container fluid className="p-4" style={{ background: "#fff0f6", minHeight: "100vh" }}>

      {sanctionLoading && (
        <div className="screen-loader">
          <div className="loader-content">
            <div className="spinner-border text-light" role="status"></div>
            <div className="mt-3 fw-semibold">Creating Sanction Order...</div>
          </div>
        </div>
      )}

      <h3 className="mb-3" style={{ color: "#d63384", fontWeight: "bold" }}>
        SHG Payment Details
      </h3>

      {/* SEARCH */}
      <Row className="mb-3 align-items-end">
        <Col md={4}>
          <Form.Label>Search</Form.Label>
          <InputGroup>
            <Form.Control
              placeholder="Search Order/Product/SHG..."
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

      {/* TABLE */}
      <DataTable
        config={{
          columns,
          data: tableData,
          loading,
          search,
          setSearch,
          pageSize: size,
          currentPage: page + 1,
          totalRecords: filteredRows.length,
          setCurrentPage: (p) => setPage(p - 1),
          disablePageSize: true,
          rowClassName: (row) =>
            row.isSelected ? "selected-row" : ""
        }}
      />

      <Row className="mt-3 align-items-center">
        <Col className="text-start fw-semibold" style={{ color: "#d63384" }}>
          Selected: {selectedIds.length}
        </Col>
        <Col className="text-end">
          <Button
            style={{
              background: "#d63384",
              border: "none",
              padding: "8px 25px",
              fontWeight: 600
            }}
            disabled={!selectedIds.length || sanctionLoading}
            onClick={async () => {

              const result = await Swal.fire({
                title: "Create Sanction Order?",
                text: `You selected ${selectedIds.length} item(s)`,
                icon: "question",
                showCancelButton: true,
                confirmButtonColor: "#d63384",
                cancelButtonColor: "#6c757d",
                confirmButtonText: "Yes, Create",
                cancelButtonText: "Cancel"
              });

              if (!result.isConfirmed) return;

              try {

                setSanctionLoading(true);

                const resp = await createSanctionOrder(selectedIds);

                setSanctionLoading(false);

                if (resp?.data?.success) {

                  await Swal.fire({
                    icon: "success",
                    title: "Success",
                    text: resp.data.message,
                    confirmButtonColor: "#d63384"
                  });

                  setSelectedIds([]);
                  fetchList();
                  navigate("/admin/sanctionOrders");

                } else {

                   setSanctionLoading(false);

                  await Swal.fire({
                    icon: "error",
                    title: "Failed",
                    text: "Failed to create sanction order",
                    confirmButtonColor: "#d63384"
                  });

                }

              } catch (err) {

                 setSanctionLoading(false);

                Swal.fire({
                  icon: "error",
                  title: "Error",
                  text: "Server error occurred",
                  confirmButtonColor: "#d63384"
                });

              } 

            }}
          >
            {sanctionLoading ? "Creating..." : "Create Sanction"}
          </Button>
        </Col>
      </Row>


      {/* MODAL */}
      <Modal
        show={!!selectedRow}
        onHide={() => setSelectedRow(null)}
        size="xl"
        centered
        dialogClassName="modal-95w"
        contentClassName="pink-modal"
      >

        <Modal.Header closeButton className="pink-header">
          <Modal.Title className="pink-title">
            SHG Member Bank Details
          </Modal.Title>
        </Modal.Header>

        <Modal.Body className="pink-body">

          {memberBankList.length ? (
            <Table bordered hover responsive className="pink-table">

              <thead>
                <tr>
                  <th>Member Code</th>
                  <th>Name</th>
                  <th>Gender</th>
                  <th>Category</th>
                  <th>Account No</th>
                  <th>Bank</th>
                  <th>Branch</th>
                  <th>IFSC</th>
                </tr>
              </thead>

              <tbody>
                {memberBankList.map((m, i) => (
                  <tr key={i}>
                    <td>{m.shgMemberCode}</td>
                    <td>{m.memberName}</td>
                    <td>{m.gender}</td>
                    <td>{m.socialCategory}</td>
                    <td>{m.accountNumber}</td>
                    <td>{m.bankName}</td>
                    <td>{m.branchName}</td>
                    <td>{m.ifscCode}</td>
                  </tr>
                ))}
              </tbody>

            </Table>
          ) : (
            <div className="text-center text-pink fw-semibold py-4">
              No bank details found
            </div>
          )}

        </Modal.Body>

        <Modal.Footer className="pink-footer">
          <Button className="btn-pink px-4" onClick={() => setSelectedRow(null)}>
            Close
          </Button>
        </Modal.Footer>

      </Modal>
      <style>
        {`
.modal-95w {
  max-width: 95% !important;
  width: 95% !important;
}

.selected-row {
  background-color: #ffe3ef !important;
  border-left: 4px solid #d63384;
}

.screen-loader {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(133, 119, 119, 0.5);
  z-index: 9999;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
}

.loader-content {
  text-align: center;
  font-size: 18px;
}
`}
      </style>



    </Container>
  );
}
