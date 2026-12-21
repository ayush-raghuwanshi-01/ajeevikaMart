import React, { useEffect, useState } from "react";
import { Modal, Button, Form, Spinner } from "react-bootstrap";

const ORDER_ITEM_STATUSES = [
  { id: 1, label: "Pending" },
  { id: 2, label: "Confirmed" },
  { id: 3, label: "Processing" },
  { id: 4, label: "Shipped" },
  { id: 5, label: "In Transit" },
  { id: 6, label: "Delivered" },
  { id: 7, label: "Failed" },
  { id: 8, label: "Returned" },
  { id: 9, label: "Cancelled" },
];

const UpdateOrderItemStatusModal = ({ show, onHide, rowData, onSave }) => {
  const [statusId, setStatusId] = useState(null);
  const [saving, setSaving] = useState(false);

  useEffect(() => {
    if (rowData) {
      setStatusId(Number(rowData.__raw.item.itemStatus.statusId));
    }
  }, [rowData]);

  const handleUpdate = async () => {
    if (saving) return;
    setSaving(true);
    try {
      await onSave({
        orderItemId: rowData.orderItemId,
        order: { orderId: rowData.orderId },
        itemStatus: { statusId: statusId },
      });
    } finally {
      setSaving(false);
    }
  };

  if (!rowData) return null;

  return (
    <Modal
      show={show}
      onHide={saving ? () => {} : onHide}
      centered
      backdrop="static"
    >
      <Modal.Header closeButton={!saving}>
        <Modal.Title>Update Order Item Status</Modal.Title>
      </Modal.Header>

      <Modal.Body>
        <Form>
          <Form.Group className="mb-2">
            <Form.Label>Order Item ID</Form.Label>
            <Form.Control value={rowData.orderItemId} disabled />
          </Form.Group>

          <Form.Group className="mb-2">
            <Form.Label>Order ID</Form.Label>
            <Form.Control value={rowData.orderId} disabled />
          </Form.Group>

          <Form.Group className="mb-2">
            <Form.Label>Product Name</Form.Label>
            <Form.Control value={rowData.productName} disabled />
          </Form.Group>

          <Form.Group className="mb-2">
            <Form.Label>Item Status</Form.Label>
            <Form.Select
              value={statusId ?? ""}
              onChange={(e) => setStatusId(Number(e.target.value))}
            >
              {statusId && (
                <option value={statusId}>
                  {ORDER_ITEM_STATUSES.find((s) => s.id === statusId)?.label}
                </option>
              )}
              <option value={6}>Delivered</option>
            </Form.Select>
          </Form.Group>
        </Form>
      </Modal.Body>

      <Modal.Footer>
        <Button variant="secondary" onClick={onHide} disabled={saving}>
          Cancel
        </Button>
        <Button
          variant="primary"
          onClick={handleUpdate}
          disabled={!statusId || saving}
        >
          {saving ? (
            <>
              <Spinner
                as="span"
                animation="border"
                size="sm"
                role="status"
                aria-hidden="true"
                className="me-2"
              />
              Updating...
            </>
          ) : (
            "Update"
          )}
        </Button>
      </Modal.Footer>
    </Modal>
  );
};

export default UpdateOrderItemStatusModal;
