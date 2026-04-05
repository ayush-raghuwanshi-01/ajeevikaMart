import React, { useState, useEffect } from "react";
import {
  Container,
  Row,
  Col,
  Card,
  Button,
  Table,
  Form,
  Breadcrumb,
  Alert,
  Modal,
} from "react-bootstrap";
import { useNavigate,useLocation  } from "react-router-dom";
import { useSelector, useDispatch } from "react-redux";
import { updateQuantity, removeFromCart, clearCart } from "../store/cartSlice";
import { useAuth } from "../context/AuthContext";
// import axios from "axios";
import { toast } from "react-toastify";
import { setCurrentOrder } from "../store/orderSlice";
// import axios from "axios";
import api from "../services/api";
import Swal from "sweetalert2";
import axios from "axios";

const IMAGE_URL = process.env.REACT_APP_IMAGE_BASE_URL;
const APP_URL = process.env.REACT_APP_API_URL;
const DEFAULT_IMG = `${process.env.REACT_APP_IMAGE_BASE_URL}/images/no-image-available.png`;
function Cart() {
  const navigate = useNavigate();
  const dispatch = useDispatch();
  const location = useLocation();
//const buyNowItem = location.state?.buyNowItem;
const [buyNowItem, setBuyNowItem] = useState(location.state?.buyNowItem || null);
  // const cartItems = useSelector((state) => state.cart.items);
  // const { items: cartItems } = useSelector((state) => state.cart);
  const { items: cartItems } = useSelector((state) => state.cart);
  const [orderData, setOrderData] = useState(null);
  const { user } = useAuth();
  const [paymentMode, setPaymentMode] = useState("ONLINE"); // ONLINE | COD

  const [coupon, setCoupon] = useState("");
  const [message, setMessage] = useState("");
  const [discount, setDiscount] = useState(0); //  holds discount percent

  const [addresses, setAddresses] = useState([]);
  const [selectedAddressId, setSelectedAddressId] = useState(null);
  const [loadingAddress, setLoadingAddress] = useState(false);

  const [showAddressModal, setShowAddressModal] = useState(false);
  const [isSavingAddress, setIsSavingAddress] = useState(false);

  const [isPermanentPinLoading, setIsPermanentPinLoading] = useState(false);

  const [dynamicDistricts, setDynamicDistricts] = useState([]);
  const [isDistrictLoading, setIsDistrictLoading] = useState(false);

  const [fetchAddressFlag, setFetchAddressFlag] = useState(false);
  const searchParams = new URLSearchParams(location.search);
  const isBuyNow = searchParams.get("buyNow") === "true";

  const [formData, setFormData] = useState({
    fullName: "",
    mobile: "",
    presentPinCode: "",
    presentPostOfficeName: "",
    presentStateName: "",
    districtId: "",
    stateId: "",
    presentDistrictName: "",
    presentDistrict: "",
    presentFullAddress: "",
  });

  const resetPresentAddressDerived = () => {
    setPresentPostOffices([]);
    setFormData((p) => ({
      ...p,
      presentStateName: "",
      presentDistrictName: "",
      presentDistrict: "",
      presentState: "",
      presentPostOfficeName: "",
      districtId: "",
      stateId: "",
      presentPinCode: "",
    }));
  };

  const [presentPostOffices, setPresentPostOffices] = useState([]);
  const [isPresentPinLoading, setIsPresentPinLoading] = useState(false);

  useEffect(() => {
    const fetchAddresses = async () => {
      if (!user) return;

      try {
        setLoadingAddress(true);

        const userAddressResponse = await api.get(
          `${APP_URL}/mpmartv/getCustomerDetailsForEditPage?userId=${user.userId}`,
        );

        const presentAddress = userAddressResponse?.data?.data?.address?.present
          ? [
              {
                ...userAddressResponse.data.data.address.present,
                id: null,
              },
            ]
          : [];

        const res = await api.get(
          `${APP_URL}/api/customerAddress/getCustomerAddresses?userId=${user.userId}`,
          { withCredentials: true },
        );

        console.log("res ::", res);
        const savedAddresses = res.data || [];

        const mergedAddresses = [...presentAddress, ...savedAddresses];

        setAddresses(mergedAddresses);

        console.log("mergedAdd ::", mergedAddresses);
        if (mergedAddresses.length > 0) {
          setSelectedAddressId(mergedAddresses[0].id);
          console.log("addressId ::", mergedAddresses);
        }
      } catch (err) {
        toast.error("Unable to fetch addresses");
      } finally {
        setLoadingAddress(false);
      }
    };

    fetchAddresses();
  }, [user, fetchAddressFlag]);
const displayItems = buyNowItem ? [buyNowItem] : cartItems;
  // District list (for name -> id mapping)
  useEffect(() => {
    const fetchDistrict = async () => {
      setIsDistrictLoading(true);
      try {
        const endpoint = "department/fetchDistrictDemography";
        const fullURL = `${process.env.REACT_APP_API_URL}/${endpoint}`;
        const response = await axios.get(fullURL);

        if (response.data?.aaData) setDynamicDistricts(response.data.aaData);
      } catch (error) {
        console.error("Error fetching districts:", error);
      } finally {
        setIsDistrictLoading(false);
      }
    };
    fetchDistrict();
  }, []);
  const fetchPincodeDetails = async (pin, type) => {
    if (!/^\d{6}$/.test(pin)) return;

    try {
      setIsPresentPinLoading(true);

      const url = `${process.env.REACT_APP_API_URL}/department/pincode/${pin}`;
      const res = await axios.get(url);
      const data = res.data;

      if (!data || String(data.status).toLowerCase() !== "success") {
        toast.error(data?.message || "Invalid pincode");
        resetPresentAddressDerived();

        return;
      }

      const districtId = findDistrictIdByName(data.district);

      const stateName = data.state || "";
      const districtName = data.district || "";
      const postOffices = Array.isArray(data.postOffices)
        ? data.postOffices
        : [];

      setPresentPostOffices(postOffices);

      setFormData((p) => ({
        ...p,
        presentStateName: stateName,
        presentDistrictName: districtName,
        presentDistrict: districtId || "",
        presentState:
          stateName === "Madhya Pradesh" ? "Madhya Pradesh" : stateName,
        presentPostOfficeName: "",
        districtId: districtId,
      }));
    } catch (e) {
      console.error("Pincode lookup failed:", e);
      toast.error("Pincode lookup failed!");
      resetPresentAddressDerived();
    } finally {
      setIsPresentPinLoading(false);
    }
  };
  // helper: district name -> id (best effort)
  const findDistrictIdByName = (districtName) => {
    if (!districtName) return "";
    const dn = String(districtName).trim().toLowerCase();

    const match = dynamicDistricts.find((d) => {
      const name = String(d.demoGraphyNameEnglish || "")
        .trim()
        .toLowerCase();
      return name === dn;
    });

    return match ? match.demoGraphyId : "";
  };

  const handleSaveNewAddress = async () => {
    if (
      !formData.presentPinCode ||
      !formData.presentPostOfficeName ||
      !formData.presentFullAddress
    ) {
      toast.error("Please fill all required fields");
      return;
    }

    try {
      setIsSavingAddress(true);
      console.log("districtId ::", formData.districtId);
      const payload = {
        userId: user.userId,
        pinCode: formData.presentPinCode,
        postofficeName: formData.presentPostOfficeName,
        stateName: formData.presentStateName,
        districtName: formData.presentDistrictName,
        fullAddress: formData.presentFullAddress,
        districtId: formData.districtId,
      };

      const res = await api.post(
        `${APP_URL}/api/customerAddress/addCustomerAddress`,
        payload,
        { withCredentials: true },
      );

      toast.success("Address added successfully");
      console.log("res ::", res);
      const addedAddress = res.data;

      setAddresses((prev) => [...prev, addedAddress]);
      //setSelectedAddressId(addedAddress.id);
      setFetchAddressFlag((prev) => !prev);
      setShowAddressModal(false);
    } catch (err) {
      toast.error("Unable to save address");
    } finally {
      setIsSavingAddress(false);
      setFormData({
        fullName: "",
        mobile: "",
        presentPinCode: "",
        presentPostOfficeName: "",
        presentStateName: "",
        districtId: "",
        stateId: "",
        presentDistrictName: "",
        presentDistrict: "",
        presentFullAddress: "",
      });
    }
  };
  const parsePrice = (v) => {
    if (typeof v === "number") return v;
    if (!v) return 0;
    const cleaned = String(v).replace(/[^0-9.-]+/g, "");
    const num = Number(cleaned);
    return Number.isFinite(num) ? num : 0;
  };

  //  Update quantity globally in redux only
  // const handleQtyChange = (id, qty) => {
  //   if (!Number.isFinite(qty) || qty < 1) qty = 1;
  //   dispatch(updateQuantity({ id, quantity: Number(qty) }));
  // };

  //Update quantity in redux and in backend
  const handleQtyChange = async (
    cartId,
    newQty,
    unitPrice,
    inventoryId,
    availableQty,
  ) => {
    if (!Number.isFinite(newQty) || newQty < 1) newQty = 1;

    // Find current cart item
    const currentItem = displayItems.find((item) => item.id === inventoryId);
    const prevQty = currentItem ? currentItem.quantity : 0;

    /*//  Allow decreasing quantity freely
    if (newQty < prevQty) {
      dispatch(updateQuantity({ id: inventoryId, quantity: newQty }));
      return;
    }*/
if (buyNowItem) {
  //buyNowItem.quantity = newQty;
  setBuyNowItem(prev => ({ ...prev, quantity: newQty }));
  return;
}
    // ✅ Check available quantity only when increasing
    if (newQty > availableQty) {
      toast.error(
        `Cannot increase "${currentItem.name}" above available stock (${availableQty})`,
      );
      return;
    }

    // Update Redux immediately
    dispatch(updateQuantity({ id: inventoryId, quantity: newQty }));

    if (!user) return; // guest user stop here

    try {
      const totalPrice = newQty * parsePrice(unitPrice);

      const res = await api.put(
        `${APP_URL}/mpmart/updateCartQuantityAndPrice/${cartId}/${inventoryId}`,
        { quantity: newQty, totalPrice },
      );

      if (res.data.status === true) {
        const updatedCart = res.data.data;
        dispatch(
          updateQuantity({
            id: cartId,
            quantity: updatedCart.quantity,
            totalPrice: updatedCart.totalPrice,
          }),
        );
      } else {
        // API rejects quantity → rollback Redux
        dispatch(updateQuantity({ id: inventoryId, quantity: prevQty }));
        toast.error(res.data.message);
      }
    } catch (error) {
      dispatch(updateQuantity({ id: inventoryId, quantity: prevQty }));
      //toast.error("Unable to update cart quantity");
      toast.error(
        error.response.data?.message || "Unable to update cart quantity",
      );
    }
  };

  //  Remove item
  const handleRemove = async (inventoryId) => {
    //for guest user
     if (buyNowItem) {
    navigate("/");
    return;
  }
    if (!user) {
      dispatch(removeFromCart(inventoryId));
      toast.success("Item removed from cart");
      return;
    }

    //for logged in user
    // try {
    //   const res = await api.post(
    //     `${APP_URL}/mpmart/removeFromCart`,
    //     { inventoryId },
    //     { withCredentials: true }
    //   );
    //   if (res.data.successMessage) {
    //     dispatch(removeFromCart(inventoryId));
    //     toast.success(res.data.successMessage);
    //   } else {
    //     toast.error(res.data.errorMessage || "Unable to remove item.");
    //   }
    // } catch (err) {
    //   toast.error("Unable to remove item.");
    // }
    try {
      const res = await api.post(
        `${APP_URL}/mpmart/removeFromCart`,
        { inventoryId },
        { withCredentials: true },
      );

      if (res.data.status === true) {
        dispatch(removeFromCart(inventoryId));
        toast.success(res.data.message);
      } else {
        toast.error(res.data.message);
      }
    } catch (err) {
      toast.error("Unable to remove item.");
    }
  };

  const handleDeleteAddress = async (addressId) => {
    try {
      const result = await Swal.fire({
        title: "Delete Address?",
        text: "Are you sure you want to delete this address?",
        icon: "warning",
        showCancelButton: true,
        confirmButtonText: "Yes, delete it",
        confirmButtonColor: "#d33",
      });

      if (!result.isConfirmed) return;

      await api.put(
        `${APP_URL}/api/customerAddress/deleteCustomerAddress/${addressId}`,
        { withCredentials: true },
      );

      setAddresses((prev) => prev.filter((a) => a.id !== addressId));

      if (selectedAddressId === addressId) {
        setSelectedAddressId(null);
      }

      toast.success("Address deleted successfully");
    } catch (error) {
      toast.error("Unable to delete address");
    }
  };

  //  Calculate subtotal and total dynamically
  const subtotal = displayItems.reduce(
    (acc, item) => acc + parsePrice(item.price) * (Number(item.quantity) || 1),
    0,
  );
  const shipping = subtotal > 500 ? 0 : 0;
  const gstRate = 0.05;

  //  Apply discount if coupon is active
  const discountAmount = (subtotal * discount) / 100;

  const gstAmount = (subtotal - discountAmount) * gstRate;
  const cgst = gstAmount / 2;
  const sgst = gstAmount / 2;
  const total = subtotal - discountAmount + gstAmount + shipping;
  //  Apply Coupon logic
  const applyCoupon = () => {
    const code = coupon.trim().toLowerCase();
    if (code === "aajeevika10") {
      setDiscount(10);
      setMessage(" Coupon applied successfully! 10% discount added.");
    } else {
      setDiscount(0);
      setMessage("Invalid coupon code.");
    }
    setTimeout(() => setMessage(""), 3000);
  };

  //  Automatically recalc if cart changes
  useEffect(() => {
    if (displayItems.length === 0) setDiscount(0);
  }, [displayItems]);
  console.log("displayItems::", displayItems);

  const createOrderOnCOD = async () => {
    try {
      // STEP 2 → Create order
      var isCOD = 1;

      let url = `${APP_URL}/mpmart/createOrderFromCart/${isCOD}`;

      if (selectedAddressId != null) {
        url += `?shippingAddressId=${selectedAddressId}`;
      }
      const orderRes = await api.post(url, {}, { withCredentials: true });
      console.log("order Res", orderRes.data);
      setOrderData(orderRes.data);
      dispatch(setCurrentOrder(orderRes.data));

      if (paymentMode === "COD") {
        // COD → Direct Invoice
        Swal.fire({
          title: "Success",
          text: "Order placed successfully with Cash on Delivery",
          icon: "success",
          confirmButtonText: "OK",
          confirmButtonColor: "#ff4081",
        }).then((result) => {
          if (result.isConfirmed) {
            //TODO update order and order item status & update inventory quantiyt

            dispatch(clearCart());
            navigate("/orderhistory");
          }
          dispatch(clearCart());
        });
        // toast.success("Order placed successfully with Cash on Delivery");
        // navigate("/orderhistory");
      } else {
        navigate("/paymentInfo");
      }
    } catch (error) {
      if (
        error.response &&
        error.response.data?.errorCode === "INSUFFICIENT_STOCK"
      ) {
        const { inventoryId, availableQty } = error.response.data;
        // Clear previous highlights
        displayItems.forEach((item) => {
          const rowEl = document.getElementById(`cart-row-${item.id}`);
          if (rowEl) rowEl.classList.remove("border-danger");
        });
        // Find the failed cart item by inventoryId
        const failedItem = displayItems.find(
          (item) => item.id === inventoryId || item.inventoryId === inventoryId,
        );
        const productName = failedItem ? failedItem.name : "selected product";
        const message = `Quantity selected for "${productName}" exceeds available stock. Available quantity: ${availableQty}`;
        toast.error(message);
        //setMessage(message);
        // Highlight the cart row if found
        if (failedItem) {
          const rowEl = document.getElementById(`cart-row-${failedItem.id}`);
          if (rowEl) rowEl.classList.add("border-danger");
        }
        return;
      }
      if (error.response?.status === 401) {
        toast.error("Session expired. Please login again.");
        navigate("/login", { state: { from: "/cart" } });
        return;
      } else {
        toast.error("Unable to create order. Please try again later.");
        //setMessage("Unable to create order. Please try again later.");
      }
    }
  };
const createOrderForBuyNow = async () => {
  try {
    const payload = {
      inventoryId: buyNowItem.id,
      quantity: buyNowItem.quantity,
      paymentMode: 1,               // COD only
      shippingAddressId: selectedAddressId
    };

    const res = await api.post(
      `${APP_URL}/mpmart/buyNow/createOrder`,
      payload,
      { withCredentials: true }
    );

    dispatch(setCurrentOrder(res.data.data));

    // ✅ Same as createOrderOnCOD success handling
    Swal.fire({
      title: "Success",
      text: "Order placed successfully with Cash on Delivery",
      icon: "success",
      confirmButtonText: "OK",
      confirmButtonColor: "#ff4081",
    }).then((result) => {
      if (result.isConfirmed) {
        dispatch(clearCart());
        navigate("/orderhistory");
      }
      dispatch(clearCart());
    });

  } catch (error) {
    toast.error(
      error.response?.data?.message || "Unable to place order"
    );
  }
};
  const handleProceedToCheckout = async () => {
    console.log("buyNowItem state:", buyNowItem);
    console.log("location.state:", location.state);
  if (!user) {
    Swal.fire({
      title: "Login Required",
      text: "Please login to proceed with checkout.",
      icon: "warning",
      showCancelButton: true,
      confirmButtonText: "Login",
      cancelButtonText: "Cancel",
      confirmButtonColor: "#ff4081",
    }).then((result) => {
      if (result.isConfirmed) {
        navigate("/login", { state: { from: "/cart" } });
      }
    });
    return;
  }

  // ✅ Buy Now flow
  if (isBuyNow) {
    if (paymentMode === "COD") {
        // Same as createOrderOnCOD but calls buyNow API
        createOrderForBuyNow();
    } else {
        // Same as cart online - validate first, then navigate
        try {
            const payload = {
                inventoryId: buyNowItem.id,
                quantity: buyNowItem.quantity,
                paymentMode: 0
            };
            const response = await api.post(
                `${APP_URL}/mpmart/buyNow/validateInventory`,
                payload,
                { withCredentials: true }
            );
            if (response.data.status === true) {
                // ✅ Same as cart - just navigate, order created in UniPayButton
                navigate("/paymentinfo", {
                    state: {
                        selectedAddressId,
                        buyNowItem,    // ✅ pass so UniPayButton can use it
                        isBuyNow: true
                    }
                });
            }
        } catch (error) {
            Swal.fire({
                icon: "error",
                title: "Stock Issue",
                text: error?.response?.data?.message || "Item is out of stock",
            });
        }
    }
    return;
}

  // ✅ Regular cart flow (unchanged)
  if (displayItems.length <= 0) {
    alert("Please add items in cart to continue.");
    return;
  }

  if (paymentMode === "COD") {
    createOrderOnCOD();
  } else {
    try {
      const response = await api.post(
        `${APP_URL}/mpmart/validateInventory`,
        {},
        { withCredentials: true }
      );

      if (response.data.status === true) {
        navigate("/paymentinfo", {
          state: { selectedAddressId }
        });
      }
    } catch (error) {
      Swal.fire({
        icon: "error",
        title: "Stock Issue",
        text: error?.response?.data?.message || "Some items are out of stock",
      });
    }
  }
};

  const gstSummary = displayItems.reduce(
    (acc, item) => {
      acc.cgst += (item.gstCgstAmount || 0) * item.quantity;
      acc.sgst += (item.gstSgstAmount || 0) * item.quantity;
      acc.igst += (item.gstIgstAmount || 0) * item.quantity;
      acc.total += (item.gstTotalAmount || 0) * item.quantity;
      return acc;
    },
    { cgst: 0, sgst: 0, igst: 0, total: 0 },
  );

  return (
    <div style={{ backgroundColor: "#fff5f8", minHeight: "100vh" }}>
      {/* Header / Breadcrumb */}
      <div
        style={{ backgroundColor: "#ff4081", padding: "20px", color: "white" }}
      >
        <Container>
          <Breadcrumb className="mb-0">
            <Breadcrumb.Item href="/" style={{ color: "white" }}>
              Home
            </Breadcrumb.Item>
            <Breadcrumb.Item active style={{ color: "white" }}>
              Cart
            </Breadcrumb.Item>
          </Breadcrumb>
        </Container>
      </div>

      <Container className="my-5">
        {message && (
          <Alert
            variant={message.includes("✅") ? "success" : "danger"}
            className="text-center"
          >
            {message}
          </Alert>
        )}

        <Row>
          {/* Left: Cart Table.. */}
          <Col lg={8}>
            <Card className="p-4 border-0 shadow-sm">
              <h5 className="fw-bold mb-3">Your Shopping Cart</h5>

              {displayItems.length === 0 ? (
                <p className="text-center text-muted py-3">
                  Your cart is empty.
                </p>
              ) : (
                <Table responsive borderless hover className="align-middle">
                  <thead className="border-bottom fw-bold text-muted">
                    <tr>
                      <th>Product</th>
                      <th>Price</th>
                      <th style={{ width: "120px" }}>Qty</th>
                      <th>Total</th>
                      <th></th>
                    </tr>
                  </thead>
                  <tbody>
                    {displayItems.map((item) => (
                      <tr
                         key={item.id}
                        className="border-bottom"
                      >
                        <td className="d-flex align-items-center">
                          <img
                            src={`${item.image}`}
                            alt={item.name}
                            width={60}
                            height={60}
                            className="rounded me-3 border"
                            style={{ objectFit: "cover" }}
                            //                              onError={(e) => {
                            //   e.target.onerror = null; // prevent infinite loop
                            //   e.target.src =DEFAULT_IMG;
                            // }}
                          />
                          <span>{item.name}</span>
                        </td>

                        <td>₹{parsePrice(item.price).toFixed(2)}</td>

                        <td>
                          <Form.Control
                            type="number"
                            min={1}
                            value={item.quantity}
                            // onChange={(e) =>
                            //   handleQtyChange(item.id, Number(e.target.value))
                            // }
                            onChange={(e) =>
                              handleQtyChange(
                                item.cartId,
                                Number(e.target.value),
                                item.price,
                                item.id,
                                item.availableQty,
                              )
                            }
                          />
                        </td>

                        <td>
                          ₹
                          {(
                            parsePrice(item.price) *
                            (Number(item.quantity) || 1)
                          ).toFixed(2)}
                        </td>
                        {/* <td>
        <small className="text-muted">
          CGST: ₹{item.gstCgstAmount} <br />
          SGST: ₹{item.gstSgstAmount}
        
        </small>
      </td> */}
                        <td>
                          <Button
                            variant="outline-danger"
                            size="sm"
                            onClick={() => handleRemove(item.id)}
                          >
                            🗑️
                          </Button>
                        </td>
                      </tr>
                    ))}
                  </tbody>
                </Table>
              )}

              <div className="mt-3 d-flex justify-content-between">
                <Button
                  variant="link"
                  className="text-decoration-none text-dark"
                  onClick={() => navigate("/")}
                >
                  ← Continue Shopping
                </Button>
              </div>
            </Card>
            <Card className="p-4 border-0 shadow-sm">
              <hr />
              <h6 className="fw-bold mb-3">Delivery Address</h6>

              {loadingAddress ? (
                <p>Loading addresses...</p>
              ) : addresses.length === 0 ? (
                <Alert variant="warning">
                  No address found. Please add a new address.
                </Alert>
              ) : (
                addresses.map((addr) => (
                  <Card
                    key={addr.id}
                    className={`mb-2 p-2 border ${
                      selectedAddressId === addr.id ? "border-danger" : ""
                    }`}
                    style={{ cursor: "pointer", position: "relative" }}
                    onClick={() => setSelectedAddressId(addr.id)}
                  >
                    <Form.Check
                      type="radio"
                      name="deliveryAddress"
                      checked={selectedAddressId === addr.id}
                      onChange={() => {
                        setSelectedAddressId(addr.id);
                      }}
                      label={
                        <>
                          <strong>{addr.fullAddress}</strong> <br></br>
                          {addr.postOfficeName}, {addr.districtName},{" "}
                          {addr.stateName}
                          {addr.city},{addr.pinCode} <br />
                        </>
                      }
                    />
                    {addr.id !== undefined && addr.id !== null && (
                      <Button
                        variant="outline-danger"
                        size="sm"
                        style={{
                          position: "absolute",
                          top: "8px",
                          right: "8px",
                        }}
                        onClick={(e) => {
                          e.stopPropagation(); // prevents selecting radio
                          handleDeleteAddress(addr.id);
                        }}
                      >
                        🗑️
                      </Button>
                    )}
                  </Card>
                ))
              )}

              <Button
                variant="outline-primary"
                size="sm"
                className="mt-2 w-100"
                onClick={() => setShowAddressModal(true)}
              >
                + Add New Address
              </Button>
            </Card>

            {/* Coupon Section */}
            {/* <Card className="p-4 mt-4 border-0 shadow-sm">
                <h6 className="fw-bold mb-3">Coupon Apply</h6>
                <div className="d-flex">
                  <Form.Control
                    type="text"
                    placeholder="Enter coupon code here..."
                    value={coupon}
                    onChange={(e) => setCoupon(e.target.value)}
                  />
                  <Button
                    className="ms-2"
                    style={{ backgroundColor: "#ff4081", border: "none" }}
                    onClick={applyCoupon}
                  >
                    Apply
                  </Button>
                </div>
              </Card> */}
          </Col>

          {/* Right: Cart Totals */}
          <Col lg={4}>
            <Card
              className="p-4 shadow-sm border-0 sticky-top"
              style={{ top: "100px" }}
            >
              <h5 className="fw-bold mb-3">Cart Totals</h5>

              <div className="d-flex justify-content-between mb-2">
                <span>Subtotal</span>
                <strong>₹{subtotal.toFixed(2)}</strong>
              </div>

              {discount > 0 && (
                <div className="d-flex justify-content-between mb-2 text-success">
                  <span>Discount ({discount}%)</span>
                  <strong>-₹{discountAmount.toFixed(2)}</strong>
                </div>
              )}

              <div className="d-flex justify-content-between mb-2">
                <span>Shipping</span>
                <strong>
                  {shipping === 0 ? "Free Shipping" : `₹${shipping.toFixed(2)}`}
                </strong>
              </div>

              {/* <div className="d-flex justify-content-between mb-2">
                  <span>GST</span>
                </div>

                <div className="d-flex justify-content-between">
    <span>CGST</span>
    <strong>₹{gstSummary.cgst.toFixed(2)}</strong>
  </div>
  <div className="d-flex justify-content-between">
    <span>SGST</span>
    <strong>₹{gstSummary.sgst.toFixed(2)}</strong>
  </div> */}

              <div className="border-top mt-3 pt-3 d-flex justify-content-between">
                <strong>Total</strong>
                {/* <strong className="text-danger fs-5">₹{total.toFixed(2)}</strong> */}
                <strong className="text-danger fs-5">
                  ₹{subtotal.toFixed(2)}
                </strong>
              </div>
              <hr />

              <h6 className="fw-bold mb-2">Payment Method</h6>

              <Form>
                <Form.Check
                  type="radio"
                  id="pay-online"
                  name="paymentMode"
                  label="Pay Online"
                  value="ONLINE"
                  checked={paymentMode === "ONLINE"}
                  onChange={(e) => setPaymentMode(e.target.value)}
                  className="mb-2"
                />

                <Form.Check
                  type="radio"
                  id="cod"
                  name="paymentMode"
                  label="Cash on Delivery (COD)"
                  value="COD"
                  checked={paymentMode === "COD"}
                  onChange={(e) => setPaymentMode(e.target.value)}
                  // onChange={(e) => {
                  //     const value = e.target.value;
                  //     setPaymentMode(value);   // existing call (unchanged)
                  //     createOrderOnCOD(value);     // new method
                  // }}
                />
              </Form>

              <Button
                className="mt-4 w-100 py-2 fw-bold"
                style={{
                  backgroundColor: "#ff4081",
                  border: "none",
                  borderRadius: "30px",
                }}
                onClick={handleProceedToCheckout}
              >
                {paymentMode === "COD"
                  ? "Place Order (COD)"
                  : `Proceed To Checkout`}
              </Button>
            </Card>
          </Col>
        </Row>
      </Container>
      <Modal
        show={showAddressModal}
        onHide={() => setShowAddressModal(false)}
        centered
        size="lg"
      >
        <Modal.Header closeButton>
          <Modal.Title className="fw-bold mb-3 text-primary">
            🏠 Add new Address
          </Modal.Title>
        </Modal.Header>

        <Modal.Body>
          <Row>
            {/* <Col md={6}>
                <Form.Group className="mb-3">
                  <Form.Label>Full Name *</Form.Label>
                  <Form.Control
                    value={formData.fullName}
                    onChange={(e) =>
                      setFormData({ ...formData, fullName: e.target.value })
                    }
                  />
                </Form.Group>
              </Col> */}

            {/* <Col md={6}>
                <Form.Group className="mb-3">
                  <Form.Label>Mobile *</Form.Label>
                  <Form.Control
                    maxLength={10}
                    value={formData.mobile}
                    onChange={(e) =>
                      setFormData({ ...formData, mobile: e.target.value })
                    }
                  />
                </Form.Group>
              </Col> */}
          </Row>

          <Row>
            <Col md={6}>
              <Form.Group className="mb-3">
                <Form.Label>Pin Code *</Form.Label>
                <Form.Control
                  maxLength={6}
                  value={formData.presentPinCode}
                  onChange={(e) => {
                    const value = e.target.value;
                    if (/^\d{0,6}$/.test(value)) {
                      setFormData((p) => ({
                        ...p,
                        presentPinCode: value,
                        presentPostOfficeName: "",
                      }));
                      if (value.length === 6)
                        fetchPincodeDetails(value, "present");
                    }
                  }}
                />
                {isPresentPinLoading && (
                  <div className="small text-muted mt-1">
                    Fetching details...
                  </div>
                )}
              </Form.Group>
            </Col>

            <Col md={6}>
              <Form.Group className="mb-3">
                <Form.Label>Post Office *</Form.Label>
                <Form.Select
                  value={formData.presentPostOfficeName}
                  onChange={(e) =>
                    setFormData({
                      ...formData,
                      presentPostOfficeName: e.target.value,
                    })
                  }
                >
                  <option value="">Select Post Office</option>
                  {presentPostOffices.map((po) => (
                    <option key={po.name} value={po.name}>
                      {po.name}
                    </option>
                  ))}
                </Form.Select>
              </Form.Group>
            </Col>
          </Row>

          <Form.Group className="mb-3">
            <Form.Label>State</Form.Label>
            <Form.Control value={formData.presentStateName} disabled />
          </Form.Group>

          <Form.Group className="mb-3">
            <Form.Label>District</Form.Label>
            <Form.Control value={formData.presentDistrictName} disabled />
          </Form.Group>

          <Form.Group className="mb-3">
            <Form.Label>Full Address *</Form.Label>
            <Form.Control
              as="textarea"
              rows={2}
              value={formData.presentFullAddress}
              onChange={(e) =>
                setFormData({
                  ...formData,
                  presentFullAddress: e.target.value,
                })
              }
            />
          </Form.Group>
        </Modal.Body>

        <Modal.Footer>
          <Button
            variant="secondary"
            onClick={() => setShowAddressModal(false)}
          >
            Cancel
          </Button>

          <Button
            style={{ backgroundColor: "#ff4081", border: "none" }}
            onClick={handleSaveNewAddress}
            disabled={isSavingAddress}
          >
            {isSavingAddress ? "Saving..." : "Save Address"}
          </Button>
        </Modal.Footer>
      </Modal>
    </div>

    /*Address Modal */
  );
}

export default Cart;
