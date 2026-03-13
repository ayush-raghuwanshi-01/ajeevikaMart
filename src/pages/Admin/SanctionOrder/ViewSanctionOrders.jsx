import React, { useEffect, useMemo, useState } from "react";
import { Modal, Table, Spinner } from "react-bootstrap";

import { Container, Row, Col, Form, InputGroup, Button } from "react-bootstrap";
import DataTable from "../../../components/Shared/AdminStyles/DataTable";
import { fetchSanctionOrders, getSanctionOrderMemberDetailBySONumber } from "../../../services/sanctionOrderService";
import { useNavigate } from "react-router-dom";

export default function ViewSanctionOrders() {

    const [search, setSearch] = useState("");
    const [page, setPage] = useState(0);
    const size = 10;
    const navigate = useNavigate();

    const [loading, setLoading] = useState(true);
    const [rows, setRows] = useState([]);

    const [showModal, setShowModal] = useState(false);
    const [memberLoading, setMemberLoading] = useState(false);
    const [members, setMembers] = useState([]);
    const [selectedSONumber, setSelectedSONumber] = useState(null); // SO-> sanction order

    // fetch list
    const fetchList = async () => {
        setLoading(true);
        try {
            const resp = await fetchSanctionOrders();
            const list = Array.isArray(resp?.data) ? resp.data : [];
            setRows(list);
        } catch (err) {
            console.error(err);
            setRows([]);
        } finally {
            setLoading(false);
        }
    };

    const fetchMembers = async (sanctionOrderNumber) => {
        setSelectedSONumber(sanctionOrderNumber);
        setShowModal(true);
        setMemberLoading(true);

        try {
            const resp = await getSanctionOrderMemberDetailBySONumber(sanctionOrderNumber);
            setMembers(Array.isArray(resp?.data) ? resp.data : []);
        } catch (err) {
            console.error(err);
            setMembers([]);
        } finally {
            setMemberLoading(false);
        }
    };

    useEffect(() => {
        fetchList();
    }, []);

    // search filter
    const filteredRows = useMemo(() => {
        if (!search.trim()) return rows;
        const s = search.toLowerCase();

        return rows.filter(r =>
            Object.values({
                sanctionNo: r.sanctionOrderNumber,
                members: r.totalMembers,
                amount: r.totalAmount
            })
                .join(" ")
                .toLowerCase()
                .includes(s)
        );
    }, [rows, search]);

    // pagination
    const paginatedRows = useMemo(() => {
        const start = page * size;
        return filteredRows.slice(start, start + size);
    }, [filteredRows, page]);

    // table data
    const tableData = useMemo(() =>
        paginatedRows.map((r, idx) => ({
            sno: page * size + idx + 1,

            sanctionNo: r.sanctionOrderNumber || "-",

            members: r.totalMembers || 0,

            amount: Number(r.totalAmount || 0).toLocaleString("en-IN"),

            date: r.dateCreated
                ? new Date(r.dateCreated).toLocaleDateString("en-GB")
                : "-",

            viewMembers: (
                <Button
                    size="sm"
                    style={{ backgroundColor: "#d63384", borderColor: "#d63384" }}
                    onClick={() => fetchMembers(r.sanctionOrderNumber)}
                >
                    View Members
                </Button>
            ),

            action: (
                <Button
                    size="sm"
                    variant="success"
                >
                    Send for PO
                </Button>
            ),
        })),
        [paginatedRows, page]
    );

    // columns
    const columns = useMemo(() => [
        { header: "S.No", accessor: "sno" },
        { header: "Sanction Order No", accessor: "sanctionNo" },
        { header: "Total Members", accessor: "members" },
        { header: "Total Amount", accessor: "amount" },
        { header: "Date Created", accessor: "date" },
        { header: "View Members", accessor: "viewMembers" },
        { header: "Action", accessor: "action" },
    ], []);

    return (
        <Container
            fluid
            className="p-4"
            style={{ backgroundColor: "#fff0f6", minHeight: "100vh" }}
        >
            <h3 className="mb-3" style={{ color: "#d63384", fontWeight: "bold" }}>
                View Sanction Orders
            </h3>

            {/* Search */}
            <Row className="mb-3 align-items-end">
                <Col md={4}>
                    <Form.Label>Search</Form.Label>
                    <InputGroup>
                        <Form.Control
                            placeholder="Search Sanction / SHG / Product..."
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
                    pageSize: size,
                    currentPage: page + 1,
                    totalRecords: filteredRows.length,
                    setCurrentPage: (p) => setPage(p - 1),
                    disablePageSize: true,
                    disableSearch: true,
                }}
            />
            {/* <Row className="mt-3">
                <Col className="text-end">
                    <Button
                        style={{
                            backgroundColor: "#d63384",
                            borderColor: "#d63384",
                            fontWeight: "600",
                            padding: "8px 24px"
                        }}
                    >
                        Send For Payment
                    </Button>
                </Col>
            </Row> */}
            <Modal
                show={showModal}
                onHide={() => setShowModal(false)}
                size="xl"
                centered
                dialogClassName="modal-95w"
                contentClassName="pink-modal"
            >

                <Modal.Header closeButton className="pink-header">
                    <Modal.Title className="pink-title">
                        Sanction Order Member Details
                    </Modal.Title>
                </Modal.Header>

                <Modal.Body className="pink-body">

                    {memberLoading ? (
                        <div className="text-center py-4">
                            <Spinner animation="border" style={{ color: "#d63384" }} />
                        </div>
                    ) : members.length ? (
                        <Table bordered hover responsive className="pink-table">
                            <thead>
                                <tr>
                                    <th>Sno</th>
                                    <th>Member Code</th>
                                    <th>Name</th>
                                    <th>Gender</th>
                                    <th>Category</th>
                                    <th>Account No</th>
                                    <th>Bank</th>
                                    <th>Branch</th>
                                    <th>IFSC</th>
                                    <th>Member Amount</th>
                                </tr>
                            </thead>

                            <tbody>
                                {members.map((m, i) => (
                                    <tr key={i}>
                                        <td>{i + 1}</td>
                                        <td>{m.shgMemberCode}</td>
                                        <td>{m.shgMemberName}</td>
                                        <td>{m.gender}</td>
                                        <td>{m.socialCategory}</td>
                                        <td>{m.accountNumber}</td>
                                        <td>{m.bankName}</td>
                                        <td>{m.branchName}</td>
                                        <td>{m.ifscCode}</td>
                                        <td>
                                            {Number(m.individualAmount || 0).toLocaleString("en-IN")}
                                        </td>
                                    </tr>
                                ))}
                            </tbody>
                        </Table>
                    ) : (
                        <div className="text-center text-pink fw-semibold py-4">
                            No member details found
                        </div>
                    )}

                </Modal.Body>

                <Modal.Footer className="pink-footer">
                    <Button className="btn-pink px-4" onClick={() => setShowModal(false)}>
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
  transition: all .2s ease;
}

.selected-row:hover {
  background-color: #ffd6e7 !important;
}
`}
            </style>

        </Container>
    );
}