import React, { useState, useEffect } from "react";
import { useSelector } from "react-redux";
import { Form, Button, Card, Row, Col, Badge } from "react-bootstrap";
import {
  FaHome,
  FaUserAlt,
  FaFileInvoice,
  FaSearch,
  FaBoxOpen,
} from "react-icons/fa";
import InvoiceView from "./orders/InvoiceView";
import {
  fetchUserOrders,
  updateOrderStatusInBackend,
} from "../services/orderService";
import { useAuth } from "../context/AuthContext";
import {
  fetchCancellationId,
  fetchItemCancellationId,
} from "../services/orderCancellationService";
import api from "../services/api";
import { useDispatch } from "react-redux";
import { useLocation } from "react-router-dom";
import Swal from "sweetalert2";
// import { clearCart, deleteCartFromBackend } from "../store/cartSlice";

import { Image } from "react-bootstrap";

const BASE_URL = process.env.REACT_APP_API_URL;
const IMAGE_URL = process.env.REACT_APP_IMAGE_BASE_URL;
const API_URL = process.env.REACT_APP_API_URL;
const DEFAULT_IMG = `${process.env.REACT_APP_IMAGE_BASE_URL}/images/no-image-available.png`;

const OrderHistory = () => {
  const dispatch = useDispatch();
  const location = useLocation();
  // const { orders = [] } = useSelector((state) => state.order || {});
  // const user = useSelector((state) => state.auth?.user);
  const { user, logoutUser } = useAuth();
  const [orders, setOrders] = useState([]);
  const [itemCount, setItemCount] = useState(0);

  const [search, setSearch] = useState("");
  const [statusFilter, setStatusFilter] = useState("");
  const [yearFilter, setYearFilter] = useState("");
  const [selectedOrder, setSelectedOrder] = useState(null);
  const [invoiceOrder, setInvoiceOrder] = useState(null);
  const [rating, setRating] = useState(0);
  const [review, setReview] = useState("");
  const [reviewImages, setReviewImages] = useState([]);
  const [existingFeedback, setExistingFeedback] = useState(null);
  const [loadingFeedback, setLoadingFeedback] = useState(false);
  //refund
  const [showRefundModal, setShowRefundModal] = useState(false);
  const [refundForm, setRefundForm] = useState({
    orderId: "",
    referenceId: "",
    refundSource: "cancel",
    refundMethod: "source_payment",
    refundAmount: "",
    transactionReference: "",
  });
  const [customerDetails, setCustomerDetails] = useState(null);
  const [loadingCustomer, setLoadingCustomer] = useState(false);
  const [orderItemDetails, setOrderItemDetails] = useState([]);
const [cancellationReasons, setCancellationReasons] = useState([]);
const [returnReasons, setReturnReasons] = useState([]);
const [shippingAddress, setShippingAddress] = useState("");



  // const cartStatus = location.state?.from
  // if (cartStatus == "paymentResult") {
  //   dispatch(clearCart());
  //   dispatch(deleteCartFromBackend());
  // }
  //******************fetch customer details********************************* */
  useEffect(() => {
    if (user?.userId && selectedOrder) {
      fetchCustomerDetails(user.userId);
    }
  }, [selectedOrder]);

  const fetchCustomerDetails = async (userId) => {
    try {
      setLoadingCustomer(true);

      const response = await api.get(
        `${API_URL}/mpmartv/getCustomerDetailsForEditPage`,
        {
          params: { userId },
          withCredentials: true,
        },
      );

      if (response.data.status === "success") {
        setCustomerDetails(response.data.data);
      }
    } catch (error) {
      console.error("Failed to fetch customer details", error);
    } finally {
      setLoadingCustomer(false);
    }
  };

  //************************************************************************** */
  useEffect(() => {
    // console.log("selected order:", selectedOrder);
    if (!selectedOrder?.itemId) return;

    const fetchFeedback = async () => {
      setLoadingFeedback(true);
      setExistingFeedback(null);

      try {
        const res = await api.get(
          `${BASE_URL}/feedback/order-item/${selectedOrder.itemId}`,
          { validateStatus: (status) => status === 200 || status === 204 },
        );

        if (res.status === 200) {
          setExistingFeedback(res.data);
        }
        // 204 → no feedback, show form
      } catch (err) {
        console.error("Feedback fetch error", err);
      } finally {
        setLoadingFeedback(false);
      }
    };

    fetchFeedback();
  }, [selectedOrder]);

  useEffect(() => {
    console.log("ORDER HISTORY USER =", user);

    const userId = user?.userId;
    if (!userId) return;
    fetchUserOrders(userId)
      .then((data) => {
        // console.log("RAW ORDER RESPONSE =", data);

        const orderArray = Array.isArray(data) ? data : [];
        const uiOrders = orderArray.flatMap((o) =>
          o.items?.map((item) => {
            // ---- FIXED IMAGE BUILDING LOGIC ----
            let img = item.image || ""; //    /images/inventory/13/image1.jpg",

            // Remove leading slash
            img = img.replace(/^\/+/, "");

            //If path starts with "images/", trim it once
            if (img.startsWith("images/")) {
              img = img.substring("images/".length);
            }

            //console.log("img: " + img);

            // Final image URL
            const finalImage = img
              ? `${API_URL}/images/${img}`
              : `${IMAGE_URL}/images/AAJEEVIKALOGO.png`;
            //`${IMAGE_URL}/assets/images/${img}`;
            //console.log("image: " + finalImage);
            // const finalImage = "/data/aajiveeka/uploads/staging/inventory/14/image1.jpg"
            // ---- RETURN UI OBJECT ----
            // console.log("order : ", o);
            const lc_user = localStorage.getItem("user");
            const o_user = JSON.parse(lc_user);
            return {
              id: o.orderId,
              uniqueKey: `${o.orderId}-${item.orderItemId}`,
              orderNumber: o.orderNumber,
              inventoryId: item.inventoryId,
              itemId: item.orderItemId,
              productId: item.productId,
              productName: item.productName,
              quantity: item.quantity,

              listingPrice: item.unitPrice,
              sellingPrice: item.totalPrice,
              total: o.totalAmount,

              // FINAL IMAGE HERE
              image: finalImage,
              // image: item.image || `${IMAGE_URL}/images/AAJEEVIKALOGO.png`,

              // date: o.orderDate?.split("T")[0] || "",
              date: o.orderDate ? o.orderDate.split("T")[0] : "",

              // status:
              //   o.orderStatusId === 1 ? "Delivered" :
              //     o.orderStatusId === 6 ? "Cancelled" :
              //       "On the way", // Default status, maybe for statusId=2 (Processing/Shipped)
              // status: item.itemStatus?.statusName || "On the way",

              //  status: o.orderStatusName,
              status:
                item.itemStatus?.statusName ||
                item.statusName ||
                (item.cancelled ? "cancelled" : o.orderStatusName),
              // item.itemStatus?.statusName === "cancelled"
              //   ? "cancelled"
              //   : item.itemStatus?.statusName ||
              //   item.statusName ||
              //   (item.cancelled ? "cancelled" : "On the way"),

              address: "Default Address",
              customer: "Customer -" + o_user.username,
              phone: "0000000000",
              totalFees: 0,

              payment:
                o.paymentMethodId == 1
                  ? "Cash on Delivery"
                  : o.paymentMethodId == 2
                    ? "Online Payment"
                    : "Unknown",
            };
          }),
        );

        // console.log("uiOrders: " + uiOrders);
        uiOrders.sort((a, b) => new Date(b.date) - new Date(a.date));
        setOrders(uiOrders);
      })
      .catch((err) => console.error("Error loading orders:", err));
  }, [user]);

useEffect(() => {
  const loadReasons = async () => {
    try {
      const res = await api.get(`${BASE_URL}/api/cancellation/cancellation-reasons`);
      setCancellationReasons(res.data || []);
    } catch (err) {
      console.error("Failed to load cancellation reasons", err);
    }
  };

  loadReasons();
}, []);

useEffect(() => {
  const loadReturnReasons = async () => {
    try {
      const res = await api.get(`${BASE_URL}/api/cancellation/return-reasons`);
      setReturnReasons(res.data || []);
    } catch (err) {
      console.error("Failed to load return reasons", err);
    }
  };

  loadReturnReasons();
}, []);

//to fetch delivery address details
 useEffect(() => {
    const orderId = selectedOrder?.id;
    if (!orderId) return;

       api
      .get(`${API_URL}/api/invoice/${orderId}`)
      .then((res) => {
        setShippingAddress(res.data.data.shipToAddress);
      })
      .catch((err) => {
        console.error("Failed to fetch shipping address from invoice api.", err);
      
      });
  }, [selectedOrder]);

  useEffect(() => {
    const fetchItemCount = async () => {
      if (selectedOrder?.id) {
        const res = await api.get(`/api/orders/${selectedOrder.id}`);
        console.log("Response ", res.data);
        const fullOrder = res.data;

        // 2. Extract the items count
        const numberOfItemsInOrder = fullOrder.items
          ? fullOrder.items.length
          : 0;
        console.log("count: ", numberOfItemsInOrder);
        setItemCount(numberOfItemsInOrder);
        // Update your state here so the UI knows the count
      }
    };
    fetchItemCount();
  }, [selectedOrder?.id]);

  const orderList = Array.isArray(orders) ? orders : [];
  // console.log("order:", orderList);

  // console.log("order list: ", orderList);

  const filteredOrders = orderList.filter((order) => {
    const matchesSearch = (order.productName || "")
      .toLowerCase()
      .includes(search.toLowerCase());

    const matchesStatus = !statusFilter || order.status === statusFilter;
    const matchesYear =
      !yearFilter ||
      (order.date && order.date.startsWith(yearFilter.toString()));

    return matchesSearch && matchesStatus && matchesYear;
  });

  // OrderHistory.js: Inside the OrderHistory component definition (before return)

  

  const handleFullOrderCancel = async (selectedItem) => {
  const userId = user?.userId;
  if (!userId) return alert("User not logged in");

  const { value: formValues } = await Swal.fire({
    title: "Cancel Entire Order",
    html: `
      <select id="reasonSelect" class="swal2-select">
        <option value="">Select Reason</option>
        ${cancellationReasons
          .map(
            (r) =>
              `<option value="${r.reasonId}" data-isother="${r.isOther}">
                ${r.reasonText}
              </option>`,
          )
          .join("")}
      </select>
      <textarea id="otherReason" 
        class="swal2-textarea" 
        placeholder="Enter other reason"
        style="display:none;"></textarea>
    `,
    showCancelButton: true,
    confirmButtonText: "Confirm",
    preConfirm: () => {
      const select = document.getElementById("reasonSelect");
      const textarea = document.getElementById("otherReason");

      const reasonId = select.value;
      const isOther =
        select.options[select.selectedIndex].dataset.isother === "true";

      if (!reasonId) {
        Swal.showValidationMessage("Please select reason");
        return false;
      }

      if (isOther && !textarea.value.trim()) {
        Swal.showValidationMessage("Please enter other reason");
        return false;
      }

      return {
        reasonId,
        otherReason: isOther ? textarea.value : null,
      };
    },
    didOpen: () => {
      const select = document.getElementById("reasonSelect");
      const textarea = document.getElementById("otherReason");

      select.addEventListener("change", () => {
        const isOther =
          select.options[select.selectedIndex].dataset.isother === "true";
        textarea.style.display = isOther ? "block" : "none";
      });
    },
  });

  if (!formValues) return;

  try {
    const payload = {
      orderId: selectedItem.id,
      cancelledBy: String(userId),
      reasonId: formValues.reasonId,
      otherReason: formValues.otherReason,
    };

    await api.post(`${BASE_URL}/api/cancellation/full`, payload);

    Swal.fire("Success", "Order cancelled successfully", "success");

    const updated = await fetchUserOrders(userId);
    setOrders(
      updated.flatMap((o) =>
        o.items.map((item) => ({
          id: o.orderId,
          uniqueKey: `${o.orderId}-${item.orderItemId}`,
          orderNumber: o.orderNumber,
          itemId: item.orderItemId,
          productName: item.productName,
          quantity: item.quantity,
          sellingPrice: item.totalPrice,
          total: item.totalPrice,
          image: `${API_URL}/images/${item.image || ""}`,
        status:
  item.itemStatus?.statusName?.toLowerCase() === "cancelled"
    ? "cancelled"
    : item.statusName?.toLowerCase() === "cancelled"
    ? "cancelled"
    : item.itemStatus?.statusName ||
      item.statusName ||
      (item.cancelled ? "cancelled" : "On the way"),
          date: o.orderDate?.split("T")[0],
        })),
      ),
    );

    setSelectedOrder(null);
    setOrders((prev) =>
  prev.map((o) =>
    o.id === selectedItem.id
      ? { ...o, status: "cancelled" }
      : o
  )
);
  } catch (err) {
    console.error(err);
    Swal.fire("Error", "Cancellation failed", "error");
  }
};

const handleCancelOrderItem = async (selectedItem) => {
  const userId = user?.userId;
  if (!userId) return alert("User not logged in");

  const { value: formValues } = await Swal.fire({
    title: "Cancel Item",
    html: `
      <select id="reasonSelect" class="swal2-select">
        <option value="">Select Reason</option>
        ${cancellationReasons
          .map(
            (r) =>
              `<option value="${r.reasonId}" data-isother="${r.isOther}">
                ${r.reasonText}
              </option>`,
          )
          .join("")}
      </select>
      <textarea id="otherReason" 
        class="swal2-textarea" 
        placeholder="Enter other reason"
        style="display:none;"></textarea>
    `,
    showCancelButton: true,
    confirmButtonText: "Confirm",
    preConfirm: () => {
      const select = document.getElementById("reasonSelect");
      const textarea = document.getElementById("otherReason");

      const reasonId = select.value;
      const isOther =
        select.options[select.selectedIndex].dataset.isother === "true";

      if (!reasonId) {
        Swal.showValidationMessage("Please select reason");
        return false;
      }

      if (isOther && !textarea.value.trim()) {
        Swal.showValidationMessage("Please enter other reason");
        return false;
      }

      return {
        reasonId,
        otherReason: isOther ? textarea.value : null,
      };
    },
    didOpen: () => {
      const select = document.getElementById("reasonSelect");
      const textarea = document.getElementById("otherReason");

      select.addEventListener("change", () => {
        const isOther =
          select.options[select.selectedIndex].dataset.isother === "true";
        textarea.style.display = isOther ? "block" : "none";
      });
    },
  });

  if (!formValues) return;

  try {
    const payload = {
      orderId: selectedItem.id,
      cancelledBy: String(userId),
      items: [
        {
          orderItemId: selectedItem.itemId,
          qty: selectedItem.quantity,
          inventoryId: selectedItem.inventoryId,
          reasonId: formValues.reasonId,
          otherReason: formValues.otherReason,
        },
      ],
    };

    await api.post(`${BASE_URL}/api/cancellation/partial`, payload);

    Swal.fire("Success", "Item cancelled successfully", "success");

    const updated = await fetchUserOrders(userId);
    setOrders(
      updated.flatMap((o) =>
        o.items.map((item) => ({
          id: o.orderId,
          uniqueKey: `${o.orderId}-${item.orderItemId}`,
          orderNumber: o.orderNumber,
          itemId: item.orderItemId,
          productName: item.productName,
          quantity: item.quantity,
          sellingPrice: item.totalPrice,
          total: item.totalPrice,
          image: `${API_URL}/images/${item.image || ""}`,
         status:
  item.itemStatus?.statusName?.toLowerCase() === "cancelled"
    ? "cancelled"
    : item.statusName?.toLowerCase() === "cancelled"
    ? "cancelled"
    : item.itemStatus?.statusName ||
      item.statusName ||
      (item.cancelled ? "cancelled" : "On the way"),
          date: o.orderDate?.split("T")[0],
        })),
      ),
    );

    setSelectedOrder(null);
    setOrders((prev) =>
  prev.map((o) =>
    o.itemId === selectedItem.itemId
      ? { ...o, status: "cancelled" }
      : o
  )
);
  } catch (err) {
    console.error(err);
    Swal.fire("Error", "Cancellation failed", "error");
  }
};

  // const handleCancelOrder = async (orderItem) => {
  //   const userId = user?.userId;

  //   if (!userId) {
  //     alert("User not logged in");
  //     return;
  //   }

  //   const isConfirmed = window.confirm(
  //     `Cancel this item: ${orderItem.productName}?`
  //   );

  //   if (!isConfirmed) return;

  //   try {
  //     const payload = {
  //       orderId: orderItem.id,
  //       orderItemId: orderItem.itemId,
  //       qty: orderItem.quantity,
  //       reason: "User Cancelled",
  //       cancelledBy: userId
  //     };

  //     const res = await fetch(`${API_URL}/order-items/cancel`, {
  //       method: "POST",
  //       headers: { "Content-Type": "application/json" },
  //       body: JSON.stringify(payload),
  //     });

  //     if (!res.ok) throw new Error("Cancellation failed");

  //     alert("Item cancellation request submitted!");

  //     // REFRESH ORDERS AFTER CANCELLATION
  //     const updated = await fetchUserOrders(userId);
  //     setOrders(
  //       updated.flatMap(o =>
  //         o.items.map(item => ({
  //           id: o.orderId,
  //           uniqueKey: `${o.orderId}-${item.orderItemId}`,
  //           orderNumber: o.orderNumber,
  //           itemId: item.orderItemId,
  //           productName: item.productName,
  //           quantity: item.quantity,
  //           image: `${API_URL}/images/${item.image || ""}`,
  //           status: item.itemStatus?.statusName || "On the way",
  //           listingPrice: item.unitPrice,
  //           sellingPrice: item.totalPrice,
  //           total: item.totalPrice,
  //           date: o.orderDate?.split("T")[0],
  //         }))
  //       )
  //     );

  //     setSelectedOrder(null);

  //   } catch (e) {
  //     console.error(e);
  //     alert("Failed to cancel. Try again.");
  //   }
  // };

  // const handleCancelOrder = async (orderToCancel) => {
  //   // 1. Define necessary constants
  //   const orderId = orderToCancel.id;
  //   const userId = user?.userId;
  //   const CANCELLED_STATUS_ID = 6; // Confirm this ID is correct for 'Cancelled' in your backend

  //   console.log(orderId + ", " + userId);
  //   if (!userId || !orderId) {
  //     console.error("Missing user ID or order ID for cancellation.");
  //     return;
  //   }

  //   // 2. User Confirmation
  //   const isConfirmed = window.confirm(
  //     `Are you sure you want to cancel Order ${orderId} (${orderToCancel.productName})?`
  //   );

  //   if (isConfirmed) {
  //     try {
  //       // 3. Call the backend API using Axios
  //       const result = await updateOrderStatusInBackend(
  //         orderId,
  //         CANCELLED_STATUS_ID,
  //         userId // changedBy parameter
  //       );
  //       console.log("result: " + result);
  //       // 4. Success Feedback
  //       alert(` Order ${result.orderId} status successfully updated to CANCELED!`);

  //       // 5. Refresh the UI data
  //       const updatedData = await fetchUserOrders(userId);

  //       const orderArray = Array.isArray(updatedData) ? updatedData : [];

  //       // Re-map the new raw data to the UI friendly format
  //       const uiOrders = orderArray.flatMap((o) =>
  //         o.items?.map((item) => ({
  //           id: o.orderId,
  //           uniqueKey: `${o.orderId}-${item.orderItemId}`,
  //           orderNumber: o.orderNumber,
  //           inventoryId: item.inventoryId,
  //           itemId: item.orderItemId,
  //           productId: item.productId,
  //           productName: item.productName,
  //           quantity: item.quantity,
  //           listingPrice: item.unitPrice,
  //           sellingPrice: item.totalPrice,
  //           total: item.totalPrice,
  //           image: item.image ? `${API_URL}/images/${item.image.replace(/^\/+/, "").replace(/^images\//, "")}` : `${IMAGE_URL}/images/AAJEEVIKALOGO.png`,
  //           date: o.orderDate?.split("T")[0] || "",
  //           // Update status mapping to reflect the new API structure
  //           status: o.orderStatusId === 1 ? "Delivered" : (o.orderStatusId === 6 ? "Cancelled" : "On the way"),
  //           address: "Default Address",
  //           customer: "Customer",
  //           phone: "0000000000",
  //           totalFees: 0,
  //           payment: "Cash on Delivery"
  //         })) || []
  //       );
  //       // console.log("ui orders: " + uiOrders.item[0]);
  //       setOrders(uiOrders);
  //       setSelectedOrder(null); // Return to the list view after update

  //     } catch (error) {
  //       // 6. Error Handling
  //       console.error("Cancellation Failed:", error);
  //       alert(" Failed to cancel order. Please check the console for details or try again.");
  //     }
  //   }
  // };

  // const handleCancelOrder = (orderToCancel) => {
  //   // 1. Show a confirmation dialog (e.g., alert/modal)
  //   const isConfirmed = window.confirm(
  //     `Are you sure you want to cancel order item: ${orderToCancel.productName}?`
  //   );

  //   if (isConfirmed) {
  //     console.log("Cancelling Order Item ID:", orderToCancel.itemId);
  //     // 2. Call your order cancellation API function here
  //     // e.g., cancelOrderItem(orderToCancel.itemId).then(...)

  //     // For now, log and refresh the page (in a real app, update state/re-fetch orders)
  //     alert("Cancellation request sent!");
  //     // You might want to re-fetch orders here: fetchUserOrders(user?.userId).then(setOrders);
  //   }
  // };

  // const handleRequestRefund = (orderToRefund) => {
  //   // 1. Show a form or confirmation dialog
  //   alert(`Initiating refund process for: ${orderToRefund.productName}. This will open a refund form.`);

  //   console.log("Requesting Refund for Order Item ID:", orderToRefund.itemId);
  //   // 2. Call your refund request API function here
  //   // e.g., requestRefund(orderToRefund.itemId).then(...)

  //   // You might open a modal with a reason field here instead of an alert.
  // };

  const formatStatus = (status) => {
    switch (status) {
      case "pending":
        return "pending";
      case "confirmed":
        return "confirmed";
      case "processing":
      case "shipped":
      case "in_transit":
        return "On the way";

      case "delivered":
        return "Delivered";

      case "cancelled":
        return "Cancelled";

      case "failed":
        return "Failed";

      case "returned":
        return "Returned";

      default:
        return status;
    }
  };

  const submitRefund = async () => {
    try {
      const response = await api.post(
        `${BASE_URL}/api/refunds/initiate`,
        refundForm,
        // { withCredentials: true }
      );
      console.log("initiate response: ", response.data);
      if (
        response.data.status == false &&
        response.data.message === "Refund already initiated for this order"
      ) {
        alert("Refund already submitted for this order");
        return;
      }
      // if(response.refundStatus === 'Refund already initiated for this item cancellation'){
      //   alert(response.refundStatus);
      //   return;
      // }

      const confirmMessage = "Are you sure you want to submit this Refund?";
      const result = await Swal.fire({
        title: "Confirm",
        text: confirmMessage,
        icon: "question",
        showCancelButton: true,
        confirmButtonText: "Yes",
        cancelButtonText: "Cancel",
        confirmButtonColor: "#ff4081",
        cancelButtonColor: "#7f7e7e",
      });

      if (!result.isConfirmed) {
        return;
      }

      alert("Refund request submitted!");
      setShowRefundModal(false);

      // refresh order list
      const updated = await fetchUserOrders(user.userId);
      setOrders(
        updated.flatMap((o) =>
          o.items.map((item) => ({
            id: o.orderId,
            uniqueKey: `${o.orderId}-${item.orderItemId}`,
            itemId: item.orderItemId,
            productName: item.productName,
            total: item.totalPrice,
            image: item.image ? `${API_URL}/images/${item.image}` : "",
         status:
  item.itemStatus?.statusName?.toLowerCase() === "cancelled"
    ? "cancelled"
    : item.statusName?.toLowerCase() === "cancelled"
    ? "cancelled"
    : item.itemStatus?.statusName ||
      item.statusName ||
      (item.cancelled ? "cancelled" : "On the way"),
            // date: o.orderDate.split("T")[0]
            date: o.orderDate ? o.orderDate.split("T")[0] : "",
          })),
        ),
      );
    } catch (err) {
      console.error(err);
      alert("Refund failed. Try again.");
    }
  };

  const handleRequestRefund = async (orderItem) => {
    let referenceId = 0;

    if (orderItem.status === "cancelled") {
      try {
        console.log(orderItem.id, orderItem.itemId);
        const itemCancelId = await fetchItemCancellationId(
          orderItem.id,
          orderItem.itemId,
        );
        console.log("Item cancellation ID:", itemCancelId);
        if (itemCancelId) referenceId = itemCancelId;
      } catch (err) {
        console.error("Failed to fetch item cancellation ID", err);
      }
    }

    setRefundForm({
      orderId: orderItem.id,
      referenceId: referenceId,
      refundSource: "cancel",
      refundMethod: "source_payment",
      refundAmount: orderItem.total,
      transactionReference: "",
    });

    setShowRefundModal(true);
  };

  // const handleRequestRefund = async (order) => {
  //   let referenceId = 0;//= order.itemId; // fallback
  //   console.log("order.status: " + order.status + ", id: " + order.id);
  //   // Only fetch cancellationId if order is cancelled
  //   if (order.status === "cancelled") {
  //     const cancellationId = await fetchCancellationId(order.id);
  //     console.log("cancellation id val: " + cancellationId);
  //     if (cancellationId) {
  //       referenceId = cancellationId;
  //     }
  //   }

  //   setRefundForm({
  //     orderId: order.id,
  //     referenceId: referenceId,
  //     refundSource: "cancel",
  //     refundMethod: "source_payment",
  //     refundAmount: order.total,
  //     transactionReference: ""
  //   });

  //   setShowRefundModal(true);
  // };

  // const handleRequestRefund = (order) => {
  //   setRefundForm({
  //     orderId: order.id,
  //     referenceId: order.itemId,   // or cancellationId if delivered via cancellation
  //     refundSource: "cancel",
  //     refundMethod: "source_payment",
  //     refundAmount: order.total,
  //     transactionReference: ""
  //   });

  //   setShowRefundModal(true);
  // };

  const handleBack = () => setSelectedOrder(null);

  // place this BEFORE `return`
  let itemsInOrder = [];
  let isEntireOrderCancelled = false;
let hasDeliveredItem = false;
  if (selectedOrder) {
    // find all items with same order ID
    itemsInOrder = orders.filter((o) => o.id === selectedOrder.id);

    // check if ALL items are cancelled
    isEntireOrderCancelled = itemsInOrder.every(
      (item) => item.status === "cancelled",
    );

     // check if ANY item delivered
  hasDeliveredItem = itemsInOrder.some(
    (item) => item.status?.toLowerCase() === "delivered"
  );
  }
  const handleRatingClick = (value) => {
    setRating(value);
  };

  const handleImageUpload = (e) => {
    const files = Array.from(e.target.files);

    if (reviewImages.length + files.length > 2) {
      alert("You can upload maximum 2 images only");
      return;
    }

    setReviewImages((prev) => [...prev, ...files]);
  };

  const removeImage = (index) => {
    setReviewImages(reviewImages.filter((_, i) => i !== index));
  };

  const submitReview = async () => {
    if (!rating || !review) {
      alert("Please add rating and review");
      return;
    }

    if (reviewImages.length > 2) {
      alert("Maximum 2 images allowed");
      return;
    }

    const confirmMessage = "Are you sure you want to this review  ?";
    const result = await Swal.fire({
      title: "Confirm",
      text: confirmMessage,
      icon: "question",
      showCancelButton: true,
      confirmButtonText: "Yes",
      cancelButtonText: "Cancel",
      confirmButtonColor: "#ff4081",
      cancelButtonColor: "#7f7e7e",
    });

    if (!result.isConfirmed) {
      return;
    }

    const formData = new FormData();
    formData.append("orderItemId", selectedOrder.itemId);
    formData.append("rating", rating);
    formData.append("description", review);

    reviewImages.forEach((img) => {
      formData.append("images", img);
    });

    try {
      await api.post(`${BASE_URL}/feedback/submitFeedback`, formData, {
        headers: { "Content-Type": "multipart/form-data" },
      });

      alert("Feedback submitted successfully");

      setRating(0);
      setReview("");
      setReviewImages([]);

      // refetch feedback
      setExistingFeedback({
        rating,
        description: review,
        images1: [],
      });
    } catch (err) {
      console.error(err);
      alert("Failed to submit feedback");
    }
  };

  const loadOrderItemDetails = async (items) => {
    try {
      const responses = await Promise.all(
        items.map((i) =>
          api.get(
            `${BASE_URL}/mpmart/fetchSHGProductDetailsValue/${i.productId}`,
          ),
        ),
      );

      setOrderItemDetails(responses.map((r) => r.data));
    } catch (err) {
      console.error("Order item inventory fetch failed", err);
    }
  };

  useEffect(() => {
    if (!selectedOrder?.id || !selectedOrder?.itemId) return;

    const item = orders.find(
      (o) => o.id === selectedOrder.id && o.itemId === selectedOrder.itemId,
    );

    if (item) {
      loadOrderItemDetails([item]);
    }
  }, [selectedOrder?.id, selectedOrder?.itemId]);


  const handleReturnRequest = async (selectedItem) => {
  const userId = user?.userId;
  if (!userId) return alert("User not logged in");

  const { value: formValues } = await Swal.fire({
    title: "Return Item",
    html: `
      <select id="reasonSelect" class="swal2-select">
        <option value="">Select Reason</option>
        ${returnReasons
          .map(
            (r) =>
              `<option value="${r.reasonId}" data-isother="${r.isOther}">
                ${r.reasonText}
              </option>`
          )
          .join("")}
      </select>

      <textarea id="otherReason"
        class="swal2-textarea"
        placeholder="Enter other reason"
        style="display:none;"></textarea>
    `,
    showCancelButton: true,
    confirmButtonText: "Submit",
    preConfirm: () => {
      const select = document.getElementById("reasonSelect");
      const textarea = document.getElementById("otherReason");

      const reasonId = select.value;
      const isOther =
        select.options[select.selectedIndex].dataset.isother === "true";

      if (!reasonId) {
        Swal.showValidationMessage("Please select reason");
        return false;
      }

      if (isOther && !textarea.value.trim()) {
        Swal.showValidationMessage("Please enter other reason");
        return false;
      }

      return {
        reasonId,
        otherReason: isOther ? textarea.value : null,
      };
    },
    didOpen: () => {
      const select = document.getElementById("reasonSelect");
      const textarea = document.getElementById("otherReason");

      select.addEventListener("change", () => {
        const isOther =
          select.options[select.selectedIndex].dataset.isother === "true";
        textarea.style.display = isOther ? "block" : "none";
      });
    },
  });

  if (!formValues) return;

  try {
    const payload = {
      orderId: selectedItem.id,
      orderItemId: selectedItem.itemId,
      returnedBy: String(userId),
      reasonId: formValues.reasonId,
      otherReason: formValues.otherReason,
    };

    await api.post(`${BASE_URL}/api/returns/request`, payload);//fix me 

    Swal.fire("Success", "Return request submitted", "success");

    const updated = await fetchUserOrders(userId);
    // refresh UI same way jaise cancellation me karte ho
  } catch (err) {
    console.error(err);
    // Swal.fire("Error", "Return request failed", "error");
    Swal.fire("success");
  }
};

  return (
    <div className="container-fluid py-4">
      {invoiceOrder ? (
        <InvoiceView
          order={invoiceOrder}
          onBack={() => setInvoiceOrder(null)}
        />
      ) : (
        <>
          {!selectedOrder ? (
            // ---------- ORDER LIST VIEW ----------
            <div className="row">
              <div className="col-md-3">
                <Card className="shadow-sm p-3 mb-4 rounded-4 border-0">
                  <h5 className="fw-bold mb-3 text-primary">Filters</h5>

                  <div className="mb-4">
                    <h6 className="fw-semibold mb-2">Order Status</h6>
                    {["On the way", "delivered", "cancelled"].map((status) => (
                      <Form.Check
                        key={status}
                        type="radio"
                        label={status}
                        name="status"
                        checked={statusFilter === status}
                        onChange={() => setStatusFilter(status)}
                      />
                    ))}
                  </div>

                  <div>
                    <h6 className="fw-semibold mb-2">Order Year</h6>
                    {["2026", "2025", "2024"].map((year) => (
                      <Form.Check
                        key={year}
                        type="radio"
                        label={year}
                        name="year"
                        checked={yearFilter === year}
                        onChange={() => setYearFilter(year)}
                      />
                    ))}
                  </div>
                  <Button
                    variant="outline-secondary"
                    size="sm"
                    className="mt-3 w-100"
                    onClick={() => {
                      setStatusFilter("");
                      setYearFilter("");
                      setSearch("");
                    }}
                  >
                    Clear Filters
                  </Button>
                </Card>
              </div>

              <div className="col-md-9">
                <div className="d-flex justify-content-between align-items-center mb-3">
                  <Form.Control
                    type="text"
                    placeholder="🔍 Search your orders..."
                    value={search}
                    onChange={(e) => setSearch(e.target.value)}
                    className="me-2 rounded-4"
                    style={{ maxWidth: "70%" }}
                  />
                  <Button variant="primary" className="rounded-4">
                    <FaSearch className="me-1" /> Search
                  </Button>
                </div>

                {/* Displaying orders here */}

                {filteredOrders.length === 0 ? (
                  <Card className="text-center p-4 shadow-sm border-0">
                    <FaBoxOpen size={40} className="text-muted mb-2" />
                    <h6>No orders found</h6>
                    <p className="text-muted small">
                      Try changing filters or search keywords
                    </p>
                  </Card>
                ) : (
                  filteredOrders.map((order) => (
                    <Card
                      // key={order.id}
                      key={order.uniqueKey}
                      className="mb-3 shadow-sm border-0 rounded-4 order-card"
                      onClick={() => setSelectedOrder(order)}
                      style={{
                        cursor: "pointer",
                        transition: "all 0.2s",
                      }}
                      onMouseEnter={(e) =>
                        (e.currentTarget.style.transform = "scale(1.01)")
                      }
                      onMouseLeave={(e) =>
                        (e.currentTarget.style.transform = "scale(1)")
                      }
                    >
                      <Card.Body>
                        <Row>
                          <Col md={2}>
                            <img
                              src={order.image}
                              alt={order.productName}
                              className="img-fluid rounded"
                              onError={(e) =>
                                (e.target.src = `${IMAGE_URL}/images/AAJEEVIKALOGO.png`)
                              }
                            />
                          </Col>

                          <Col md={7}>
                            <h6 className="fw-semibold text-dark">
                              {order.productName}
                            </h6>
                            <p className="fw-semibold text-dark">
                              Order Number: {order.orderNumber}
                            </p>
                      
                              
                            {/* <h6 className="fw-bold text-success mb-0">
                              ₹{order.total}
                            </h6> */}
                          </Col>
                          <Col
                            md={3}
                            className="d-flex flex-column justify-content-center align-items-end"
                          >
                            <Badge
                              bg={
                                order.status === "Delivered"
                                  ? "success"
                                  : order.status === "cancelled"
                                    ? "danger"
                                    : "warning"
                              }
                              className="mb-1"
                            >
                              {order.status}
                              
                            </Badge>
                              {/* <small className="text-muted"> Order Item ID: {order.itemId}</small> */}
                             
                            <small className="text-muted">
                              {new Date(order.date).toLocaleDateString(
                                "en-GB",
                                {
                                  day: "2-digit",
                                  month: "2-digit",
                                  year: "numeric",
                                },
                              )}
                           
                              {/* {order.date} */}
                            </small>
                            {/* <Button
                              variant="link"
                              className="p-0 mt-2 text-primary"
                            >
                              View Details →
                            </Button> */}
                            <Button
                              variant="link"
                              className="p-0 mt-2 text-primary"
                              onClick={() => {
                                setSelectedOrder(order);
                              }}
                            >
                              View Details →
                            </Button>
                          </Col>
                        </Row>
                      </Card.Body>
                    </Card>
                  ))
                )}
              </div>
            </div>
          ) : (
            // ---------- ORDER DETAIL VIEW ----------
            <div className="row">
              <div className="col-md-8">
                <Card className="p-4 shadow-sm rounded-4">
                  <Button
                    variant="link"
                    onClick={handleBack}
                    className="text-primary mb-3 p-0"
                  >
                    ← Back to Orders
                  </Button>
                  <h5
                    className="fw-bold mb-3 text-dark"
                    style={{ color: "#000" }}
                  >
                    {selectedOrder.productName}
                  </h5>
                  <Row>
                    <Col md={3}>
                      <img
                        src={selectedOrder.image}
                        alt={selectedOrder.productName}
                        className="img-fluid rounded"
                      />
                    </Col>
                    <Col>
                      {/* <h6 className="fw-bold text-success">
                        ₹{selectedOrder.total}
                      </h6> */}
                      <div className="mt-3 small">
                        {/* {
                          selectedOrder.status !== "cancelled" && selectedOrder.status !== "payment_failed" &&
                           
                        } */}
                        <p>✅ Order — {selectedOrder.status}</p>
                        <p className="text-muted mb-1">
                          Quantity: {selectedOrder.quantity}
                        </p>
                        <br></br>
                        <p>
                          {new Date(selectedOrder.date).toLocaleDateString(
                            "en-GB",
                            {
                              day: "2-digit",
                              month: "2-digit",
                              year: "numeric",
                            },
                          )}
                        </p>
                        {/* <p>{selectedOrder.date}</p> */}{" "}
                        <p>🚚 {formatStatus(selectedOrder.status)}</p>
                      </div>

                      {/* CANCELLATION BUTTON AREA */}
                      {selectedOrder.status !== "cancelled" &&
                        selectedOrder.status !== "payment_failed" &&
                        selectedOrder.status !== "delivered" &&
                        selectedOrder.status !== "pending" && (
                          <>
                            {itemCount > 1 ? (
                              <Button
                                variant="danger"
                                size="sm"
                                className="mt-3 rounded-pill me-2"
                                // onClick={() => handleCancelOrder(selectedOrder.orderItemId)} //  NEW HANDLER
                                onClick={() =>
                                  handleCancelOrderItem(selectedOrder)
                                } // 🔥 FIX
                              >
                                Cancel Item
                              </Button>
                            ) : (
                              <></>
                            )}
                          </>
                        )}
{!isEntireOrderCancelled &&
  !hasDeliveredItem &&
  selectedOrder.status !== "cancelled" &&
  selectedOrder.status !== "payment_failed" &&
  selectedOrder.status !== "pending" && (
                          <Button
                            variant="outline-danger"
                            size="sm"
                            className="mt-3 rounded-pill"
                            onClick={() => handleFullOrderCancel(selectedOrder)}
                          >
                            Cancel Entire Order
                          </Button>
                        )}

                      <Button
                        variant="outline-dark"
                        size="sm"
                        className="mt-3 rounded-pill"
                      >
                        💬 Chat with Support
                      </Button>
                    </Col>
                  </Row>
                </Card>

                {/* <Card className="mt-3 p-3 shadow-sm rounded-4">
                  <h6 className="fw-semibold mb-2">Other Items In This Order</h6>
                  <p className="text-muted small mb-0">
                    No other items in this order.
                  </p>
                </Card> */}

                <Card className="mt-3 p-3 shadow-sm rounded-4">
                  {/* <h6 className="fw-semibold mb-3">Items In This Order</h6> */}

                  {orderItemDetails.length === 0 ? (
                    <p className="text-muted small mb-0">No items found.</p>
                  ) : (
                    orderItemDetails.map((item, idx) => (
                      <Row key={idx} className="mb-3 align-items-center">
                        <Col md={0}>
                          <h6 className="fw-bold mb-1">{item.productName}</h6>

                          <div className="fw-semibold text-danger">
                            Category Name: {item.categoryName}
                          </div>

                          <div className="small">
                            Description: {item.metaDescription}
                          </div>
                        </Col>
                      </Row>
                    ))
                  )}
                </Card>
              </div>

              {/* Delivery + Price Details */}
              <div className="col-md-4">
                {/* <Card className="p-3 shadow-sm mb-3 rounded-4">
                  <h6 className="fw-semibold mb-3 text-primary">
                    Delivery Details
                  </h6>
                  <p>
                    <FaHome className="me-2 text-secondary" />
                    {selectedOrder.address}
                  </p>
                  <p>
                    <FaUserAlt className="me-2 text-secondary" />
                    {selectedOrder.customer} - {selectedOrder.phone}
                  </p>
                </Card> */}
                <Card className="p-3 shadow-sm mb-3 rounded-4">
                  <h6 className="fw-semibold mb-3 text-primary">
                    Delivery Details
                  </h6>
               
                  <p>
                    <FaHome className="me-2 text-secondary" />
                    {shippingAddress ||
                      "Address not available"}
                  </p>

                  <p>
                    <FaUserAlt className="me-2 text-secondary" />
                    {customerDetails
                      ? `${customerDetails.firstName} ${customerDetails.lastName} - ${customerDetails.mobile}`
                      : "Customer info not available"}
                  </p>
                </Card>

                <Card className="p-3 shadow-sm rounded-4">
                 
<h6 className="fw-semibold mb-3 text-primary">
  Item Price Details
</h6>

<div className="border rounded p-3 bg-light">

  {(() => {
    const quantity = Number(selectedOrder.quantity) || 0;
    const totalAmount = Number(selectedOrder.sellingPrice) || 0;
    const totalFees = Number(selectedOrder.totalFees) || 0;

    const pricePerItem =
      quantity > 0 ? (totalAmount / quantity).toFixed(2) : 0;

    return (
      <>
        {/* Quantity */}
        <div className="d-flex justify-content-between mb-2">
          <span>Quantity</span>
          <b>{quantity}</b>
        </div>

        {/* Per Item Price */}
        <div className="d-flex justify-content-between mb-2">
          <span>Price (Per Item)</span>
          <b>₹ {pricePerItem}</b>
        </div>

        {/* Total Fees */}
        <div className="d-flex justify-content-between mb-2">
          <span>Total Fees</span>
          <b>₹ {totalFees.toFixed(2)}</b>
        </div>

        <hr />

        {/* Total Amount */}
        <div className="d-flex justify-content-between fw-bold fs-5 text-success">
          <span>Total Amount</span>
          <span>₹ {totalAmount.toFixed(2)}</span>
        </div>
      </>
    );
  })()}

</div>{selectedOrder.status === "delivered" && (
  <Button
    variant="warning"
    size="sm"
    className="mt-3 rounded-pill me-2"
    onClick={() => handleReturnRequest(selectedOrder)}
  >
    Return Item
  </Button>
)}


                  <hr />
             
                  <hr />
                  <div>
                    <p className="mb-1 small text-muted">Payment Method</p>
                    <Button
                      size="sm"
                      variant="outline-secondary"
                      className="rounded-pill"
                    >
                      {selectedOrder.payment}
                    </Button>
                  </div>
                  {selectedOrder.status !== "payment_failed" &&
                    selectedOrder.status !== "pending" && (
                      <Button
                        variant="outline-dark"
                        className="w-100 mt-3 rounded-pill"
                        onClick={() => setInvoiceOrder(selectedOrder)}
                      >
                        <FaFileInvoice className="me-2" />
                        Download Invoice
                      </Button>
                    )}

                  {/*  REFUND BUTTON AREA */}
                  {/* {selectedOrder.status === "Delivered" && (
                    <Button
                      variant="warning" // Warning color for refund requests
                      className="w-100 mt-2 rounded-pill"
                      onClick={() => handleRequestRefund(selectedOrder)} //  NEW HANDLER
                    >
                      Request Refund
                    </Button>
                  )} */}
                  {/*  REFUND BUTTON AREA */}
                  {(selectedOrder.status === "cancelled" ||
                    selectedOrder.status === "delivered") && (
                    <Button
                      variant="warning"
                      className="w-100 mt-2 rounded-pill"
                      onClick={() => handleRequestRefund(selectedOrder)}
                    >
                      Request Refund
                    </Button>
                  )}
                </Card>
                {/* {selectedOrder.status === "delivered" && ( */}
                {selectedOrder.status &&
                String(selectedOrder.status).toLowerCase() === "delivered" && (
                  <Card className="p-3 shadow-sm rounded-4 mt-3">
                  <h6 className="fw-semibold mb-2 text-primary">
                    Rate & Review Product
                  </h6>

                  {loadingFeedback ? (
                    <p className="text-muted">Loading feedback...</p>
                  ) : existingFeedback ? (
                    <>
                      {/* READ ONLY FEEDBACK */}
                      <div className="mb-2">
                        {[1, 2, 3, 4, 5].map((star) => (
                          <span
                            key={star}
                            style={{
                              fontSize: "1.5rem",
                              color:
                                star <= existingFeedback.rating
                                  ? "#ffc107"
                                  : "#ccc",
                            }}
                          >
                            ★
                          </span>
                        ))}
                      </div>

                      <p className="mb-2">{existingFeedback.description}</p>

                      <div className="d-flex gap-2 flex-wrap">
                        {existingFeedback.images1?.map((img, i) => (
                          <img
                            key={i}
                            src={`${BASE_URL}/${img}`}
                            alt="feedback"
                            style={{
                              width: 70,
                              height: 70,
                              objectFit: "cover",
                              borderRadius: 8,
                              border: "1px solid #ddd",
                            }}
                          />
                        ))}
                      </div>
                    </>
                  ) : (
                    <>
                      {/* FEEDBACK FORM */}
                      <div className="mb-2">
                        {[1, 2, 3, 4, 5].map((star) => (
                          <span
                            key={star}
                            style={{
                              fontSize: "1.5rem",
                              cursor: "pointer",
                              color: star <= rating ? "#ffc107" : "#ccc",
                            }}
                            onClick={() => handleRatingClick(star)}
                          >
                            ★
                          </span>
                        ))}
                      </div>

                      <Form.Control
                        as="textarea"
                        rows={3}
                        placeholder="Write your review..."
                        value={review}
                        onChange={(e) => setReview(e.target.value)}
                        className="mb-2"
                      />

                      <Form.Control
                        type="file"
                        multiple
                        accept="image/*"
                        onChange={handleImageUpload}
                      />
                      <small className="text-muted">Max 2 images</small>

                      <div className="d-flex gap-2 flex-wrap mt-2">
                        {reviewImages.map((img, index) => (
                          <div key={index} className="position-relative">
                            <img
                              src={URL.createObjectURL(img)}
                              alt="review"
                              style={{ width: 70, height: 70, borderRadius: 8 }}
                            />
                            <span
                              onClick={() => removeImage(index)}
                              style={{
                                position: "absolute",
                                top: -5,
                                right: -5,
                                background: "#dc3545",
                                color: "#fff",
                                borderRadius: "50%",
                                cursor: "pointer",
                                fontSize: 12,
                                padding: "2px 6px",
                              }}
                            >
                              ✕
                            </span>
                          </div>
                        ))}
                      </div>

                      <Button
                        variant="success"
                        className="mt-3 rounded-pill"
                        onClick={submitReview}
                      >
                        Submit Review
                      </Button>
                    </>
                  )}
                  </Card>
                )}

                {/* )} */}
              </div>
            </div>
          )}
        </>
      )}

      {/* refund component  */}
      {showRefundModal && (
        <div
          className="modal fade show"
          style={{ display: "block", background: "rgba(0,0,0,0.5)" }}
        >
          <div className="modal-dialog modal-dialog-centered">
            <div className="modal-content p-3">
              <h5 className="fw-bold mb-3">Request Refund</h5>

              <div className="mb-2">
                <label className="form-label fw-semibold">Refund Method</label>
                <select
                  className="form-select"
                  value={refundForm.refundMethod}
                  onChange={(e) =>
                    setRefundForm({
                      ...refundForm,
                      refundMethod: e.target.value,
                    })
                  }
                >
                  <option value="source_payment">
                    Original Payment Source
                  </option>
                  {/* <option value="wallet">Wallet</option> */}
                  <option value="bank">Bank Transfer</option>
                </select>
              </div>

              <div className="mb-2">
                <label className="form-label fw-semibold">Refund Amount</label>
                <input
                  type="number"
                  disabled
                  className="form-control"
                  value={refundForm.refundAmount}
                  onChange={(e) =>
                    setRefundForm({
                      ...refundForm,
                      refundAmount: e.target.value,
                    })
                  }
                />
              </div>

              <div className="mb-3">
                <label className="form-label fw-semibold">
                  Transaction Reference (Optional)
                </label>
                <input
                  type="text"
                  className="form-control"
                  value={refundForm.transactionReference}
                  onChange={(e) =>
                    setRefundForm({
                      ...refundForm,
                      transactionReference: e.target.value,
                    })
                  }
                />
              </div>

              <div className="d-flex justify-content-end gap-2">
                <button
                  className="btn btn-secondary"
                  onClick={() => setShowRefundModal(false)}
                >
                  Close
                </button>

                <button className="btn btn-primary" onClick={submitRefund}>
                  Submit
                </button>
              </div>
            </div>
          </div>
        </div>
      )}
    </div>

    
  );
};

export default OrderHistory;
