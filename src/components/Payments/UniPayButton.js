// src/components/payments/UniPayButton.jsx
import React, { useState } from "react";
import { Button, Spinner } from "react-bootstrap";
import api from "../../services/api"; // axios wrapper
import { useSelector, useDispatch } from "react-redux";
import { toast } from "react-toastify";
import { useNavigate } from "react-router-dom";
import { setCurrentOrder } from "../../store/orderSlice";


export default function UniPayButton({selectedAddressId}){//{ orderId, disabled }) {
  const APP_URL = process.env.REACT_APP_API_URL;
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const [orderData, setOrderData] = useState(null);
  const [loading, setLoading] = useState(false);
  const { items: cartItems } = useSelector((state) => state.cart);

  const handlePayNow = async () => {
    // if (!orderId) {
    //   alert("Order ID missing. Please place order again.");
    //   return;
    // }
    var generatedOrderId = null;
    try {
      var isCOD = 0;

      let url = `${APP_URL}/mpmart/createOrderFromCart/${isCOD}`;

      if (selectedAddressId != null) {
        url += `?shippingAddressId=${selectedAddressId}`;
      }
      
      const orderRes = await api.post(url,
        {},
        { withCredentials: true }
      );
      console.log("order Res", orderRes.data);
      generatedOrderId = orderRes.data.data.orderId;
      console.log("Gen: " , generatedOrderId);

      // ✅ SUCCESS: order object is inside orderRes.data.data
      setOrderData(orderRes.data.data);
      dispatch(setCurrentOrder(orderRes.data.data));
    } catch (error) {
      // ✅ INSUFFICIENT_STOCK handling
      if (
        error.response &&
        error.response.data?.status === false &&
        error.response.data?.message === "Insufficient stock for some items"
      ) {
        const { inventoryId, availableQty } = error.response.data.data || {};

        // Clear previous highlights
        cartItems.forEach(item => {
          const rowEl = document.getElementById(`cart-row-${item.id}`);
          if (rowEl) rowEl.classList.remove("border-danger");
        });

        // Find the failed cart item by inventoryId
        const failedItem = cartItems.find(
          item => item.id === inventoryId || item.inventoryId === inventoryId
        );
        const productName = failedItem ? failedItem.name : "selected product";
        const message = `Quantity selected for "${productName}" exceeds available stock. Available quantity: ${availableQty}`;
        toast.error(message);

        // Highlight the cart row if found
        if (failedItem) {
          const rowEl = document.getElementById(`cart-row-${failedItem.id}`);
          if (rowEl) rowEl.classList.add("border-danger");
        }
        return;
      }

      // ✅ 401 Unauthorized
      if (error.response?.status === 401) {
        toast.error(error.response.data?.message || "Session expired. Please login again.");
        navigate("/login", { state: { from: "/cart" } });
        return;
      }

      // ✅ Other generic errors
      toast.error(
        error.response?.data?.message || "Unable to create order. Please try again later."
      );
    }
    ///////////////////create order ends //////////////////////////////


    if(!generatedOrderId){
      return;
    }
    try {
      setLoading(true);

      // ✅ Recommended: use query param (works with @RequestParam)
      // Your controller currently supports /initiate with orderId as request param.
      // const res = await api.post("/api/payments/unipay/initiate", null, { params: { orderId } });

      // ✅ If you have added a Path mapping /initiate/{orderId}, then use this:
      const res = await api.post("/api/payments/unipay/initiate", null, {
        params: { orderId : generatedOrderId }
      });
      console.log("res: " + res);
      const data = res?.data || {};
      console.log("data: " + data);
      const { actionUrl, encRequest, serviceKey } = data;

      if (!actionUrl || !encRequest || !serviceKey) {
        console.error("UniPay initiate invalid response", data);
        alert("Payment initiate failed (invalid response). Please try again.");
        return;
      }

      // Debug (masked)
      console.log("UNIPAY actionUrl=", actionUrl);
      console.log("UNIPAY serviceKey(last6)=", String(serviceKey).slice(-6));
      console.log("UNIPAY encRequest(len)=", String(encRequest).length);

      // Build and submit POST form to UniPay gateway
      const form = document.createElement("form");
      form.method = "POST";
      form.action = actionUrl;

      const encInput = document.createElement("input");
      encInput.type = "hidden";
      encInput.name = "EncRequest";
      encInput.value = encRequest;
      form.appendChild(encInput);

      const skInput = document.createElement("input");
      skInput.type = "hidden";
      skInput.name = "ServiceKey";
      skInput.value = serviceKey;
      form.appendChild(skInput);

      document.body.appendChild(form);
      form.submit();

      // Cleanup (optional)
      setTimeout(() => {
        try { document.body.removeChild(form); } catch (e) { }
      }, 2000);

    } catch (e) {
      console.error("UniPay initiate error", e);
      alert("Unable to redirect to payment gateway. Please try again.");
    } finally {
      setLoading(false);
    }
  };
console.log("orderid" , orderData);
  return (
    <Button
      variant="success"
      // disabled={Boolean(disabled) || loading || !orderId}
      //disabled={!orderData.orderId}
      onClick={handlePayNow}
    >
      {loading ? <Spinner size="sm" animation="border" /> : "Pay Now"}
    </Button>
  );
}
