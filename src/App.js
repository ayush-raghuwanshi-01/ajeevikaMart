// App.js
import React, { useEffect } from "react";
import { Routes, Route } from "react-router-dom";
import Layout from "./layout/Layout";
import Home from "./pages/Home";
import ProductList from "./pages/ProductList";
import ProductDetails from "./pages/ProductDetails";
import Checkout from "./pages/Checkout";
import Cart from "./pages/Cart";
import UserTypeSelection from "./pages/UserTypeSelection";
import Signup from "./pages/Signup";
import Login from "./pages/Login/Login";
import LoginWithOTP from "./pages/Login/LoginWithOTP";
import RegistrationForm from "./components/RegistrationForm/RegistrationForm";
import { AuthProvider } from "./context/AuthContext";
import ProtectedRoute from "./components/ProtectedRoute"; // create this component
import "./App.css";
import { ToastContainer } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";
import AdminLayout from "./layout/AdminLayout";
import Dashboard from "./pages/Dashboard";
import Shginformation from "./pages/Admin/SHG/Shginformation";
import OrderHistory from "./pages/OrderHistory";
import BuyersList from "./pages/Admin/Buyers/BuyersList";
import PurchaseRequest from "./pages/Admin/PurchaseRequest/PurchaseRequest";
import SHGProductMappingApproval from "./pages/Admin/SHG/SHGProductMappingApproval";
import SHGProductMappingListSHG from "./pages/Admin/SHG/SHGProductMappingListSHG";

import OfficerInformation from "./pages/Admin/OfficersInfo/OfficerInformation";
import CreateOfficer from "./pages/Admin/OfficersInfo/CreateOfficer";
import ForgotPasswordPage from "./pages/ForgotPassword/ForgotPasswordPage";
import ChangePassword from "./pages/ForgotPassword/ChangePassword";
import AddInventoryForm from "./pages/Inventory/AddInventoryForm";
import AddInventoryList from "./pages/Inventory/AddInventoryList";
import ViewInventory from "./pages/Inventory/ViewInventory";
import FaqManagement from "./pages/Admin/FaqManagement";
import AddProduct from "./pages/Admin/Product/AddProduct";
import ManageProduct from "./pages/Admin/Product/ManageProduct";
import AddProductCategory from "./pages/Admin/Category/AddProductCategory"
import AddActivity from "./pages/Admin/Activity/AddActivity";
import ManageActivity from "./pages/Admin/Activity/ManageActivity";
import ManageActivityCategory from "./pages/Admin/Activity/ManageActivityCategory";
import AddActivityCategory from "./pages/Admin/Activity/AddActivityCategory";
import ActivityList from "./pages/Admin/Activity/ActivityList";
import MpMartMis1Report from "./pages/Admin/Report/MpMartMis1Report";
import ManageCategory from "./pages/Admin/Category/ManageCategory";
import ShgProductMapping from "./pages/Admin/SHG/ShgProductMapping";
import { useDispatch } from "react-redux";
import PaymentInfo from "./pages/PaymentInfo";
import CheckoutDetails from "./pages/CheckoutDetails";

import EditProfile from "./pages/EditProfile/EditProfile";
import "./i18n";
import "leaflet/dist/leaflet.css";
import MPOdopMap from "./components/MPOdopMap";
import OdopDistrictForm from "./components/OdopDistrictForm";
import OdopDemography from "./pages/OdopDemography";
import OdopDemographyDetail from "./pages/OdopDemographyDetail";
import AboutUs from "./pages/AboutUs";
import TermsConditions from "./pages/TermsConditions";
import PrivacyPolicy from "./pages/PrivacyPolicy";
import ContactUs from "./pages/ContactUs";
import PaymentResult from "./pages/Payments/PaymentResult";
import EditProductPage from "./pages/Admin/SHG/EditProductPage ";
import EditInventory from "./pages/Inventory/EditInventory";

import AddWarehousePage from "./pages/Admin/AddWarehouse/AddWarehousePage";
import ViewWarehousesPage from "./pages/Admin/AddWarehouse/ViewWarehousesPage";
import ShgRegistrationReport from "./pages/Admin/Report/ShgRegistrationReport";
import ProductPublishedReport from "./pages/Admin/Report/ProductPublishedReport";
import InventorySummaryReport from "./pages/Admin/Report/InventorySummaryReport";
import OrderSummaryReport from "./pages/Admin/Report/OrderSummaryReport";
import PaymentPolicy from "./pages/PaymentPolicy/PaymentPolicy";
import TrendingProductsPage from "./pages/TrendingProductsPage";
import ViewReceipt from "./pages/Admin/Receipt/ViewReceipt";
import ReceiptPrintView from "./pages/Admin/Receipt/ReceiptPrintView";

import ViewInventorySHG from "./pages/Admin/SHG/ViewInventorySHG";
import ShgPaymentDetails from "./pages/Admin/ShgPaymentDetails/ShgPaymentDetails";
import ViewSanctionOrders from "./pages/Admin/SanctionOrder/ViewSanctionOrders";
function App() {

  return (
    <>

      <AuthProvider>
        <Routes>
          {/* Home Page */}
          <Route
            path="/"
            element={
              <Layout>
                <Home />
              </Layout>
            }
          />

          {/* Odop Page */}
          <Route
            path="/odop"
            element={
              <Layout>
                <OdopDemography />
              </Layout>
            }
          />

          <Route path="/odop-detail/:districtName"
            element={<OdopDemographyDetail />} />


          {/* Categories */}
          <Route
            path="/productlist/:categoryId"
            element={
              <Layout>
                <ProductList />
              </Layout>
            }
          />
          <Route
            path="/productlist/:categoryId/:subCategoryId"
            element={
              <Layout>
                <ProductList />
              </Layout>
            }
          />
          <Route
            path="/productlist/:categoryId/:subCategoryId/:productIds"
            element={
              <Layout>
                <ProductList />
              </Layout>
            }
          />

          {/* Product Details */}
          <Route
            path="/productdetails/:productId"
            element={
              <Layout>
                <ProductDetails />
              </Layout>
            }
          />
          {/* Cart (Protected) */}
          <Route
            path="/cart"
            element={
              <Layout>
                {/* <ProtectedRoute> */}
                <Cart />
                {/* </ProtectedRoute> */}
              </Layout>
            }
          />
          <Route
            path="/paymentpolicy"
            element={
              <Layout>
                {/* <ProtectedRoute> */}
                <PaymentPolicy />
                {/* </ProtectedRoute> */}
              </Layout>
            }
          />
          {/* Checkout (Protected) */}
          <Route
            path="/checkout"
            element={
              <Layout>
                {/* <ProtectedRoute> */}
                <Checkout />
                {/* </ProtectedRoute> */}
              </Layout>
            }
          />
          {/* Checkout Details (Protected) */}
          <Route
            path="/checkoutDetails"
            element={
              <Layout>
                {/* <ProtectedRoute> */}
                <CheckoutDetails />
                {/* </ProtectedRoute> */}
              </Layout>
            }
          />
          <Route
            path="/orderhistory"
            element={
              <Layout>
                {/* <ProtectedRoute> */}
                <OrderHistory />
                {/* </ProtectedRoute> */}
              </Layout>
            }
          />

          <Route
            path="/paymentinfo"
            element={
              <Layout>
                {/* <ProtectedRoute> */}
                <PaymentInfo />
                {/* </ProtectedRoute> */}
              </Layout>
            }
          />
          {/* User Type Selection */}
          <Route
            path="/usertypeselection"
            element={
              <Layout>
                <UserTypeSelection />
              </Layout>
            }
          />

          {/* Signup */}
          <Route
            path="/signup"
            element={
              <Layout>
                <Signup />
              </Layout>
            }
          />
          <Route
            path="/payment/result"
            element={
              <PaymentResult />
            }
          />


          {/* Login (minimal UI, no Layout) */}
          <Route path="/login" element={<Login />} />

          {/*  Login With OTP (No Layout) */}
          <Route path="/loginwithotp" element={<LoginWithOTP />} />

          <Route path="/forgotpassword" element={<ForgotPasswordPage />} />

          <Route
            path="/change-password-otp"
            element={
              <ProtectedRoute>
                <ChangePassword />
              </ProtectedRoute>
            }
          />

          <Route
            path="/changepassword"
            element={
              <ProtectedRoute>
                <Layout>
                  <ChangePassword />
                </Layout>
              </ProtectedRoute>
            }
          />


          <Route path="/aboutus" element={<Layout><AboutUs /></Layout>} />


          <Route path="/termandcondition" element={<Layout><TermsConditions /></Layout>} />
          <Route path="/privacypolicy" element={<Layout><PrivacyPolicy /></Layout>} />
          <Route path="/contactus" element={<Layout><ContactUs /></Layout>} />
          <Route path="/trendingproductpage" element={<Layout><TrendingProductsPage /></Layout>} />
          {/* ADD EDIT PROFILE FOR CUSTOMER */}
          <Route
            path="/edit-profile"
            element={
              <ProtectedRoute>
                <Layout>
                  <EditProfile />
                </Layout>
              </ProtectedRoute>
            }
          /><Route
            path="/faqsmanage"
            element={
              <ProtectedRoute>
                <Layout>
                  <FaqManagement />
                </Layout>
              </ProtectedRoute>
            }
          />

          {/* SHG Registration (Protected) */}
          <Route
            path="/shgregister"
            element={
              <Layout>
                <RegistrationForm />

              </Layout>
            }
          />
          {/* Admin Routing (Protected) */}
          <Route
            path="/admin"
            element={
              <ProtectedRoute>
                <AdminLayout />
              </ProtectedRoute>
            }
          >
            {/* Default route for /dashboard */}
            <Route index element={<Dashboard />} />
            <Route path="dashboard" element={<Dashboard />} />
            {/* Sub-route: /dashboard/viewSHG */}
            <Route path="viewSHG" element={<Shginformation />} />

            {/* Admin UI pages  - all separate pages */}
            <Route path="buyersList" element={<BuyersList />} />
            <Route path="requirementListUser" element={<PurchaseRequest />} />
            <Route path="shgProductMapping" element={<ShgProductMapping />} />
            <Route path="shgProductMappingApproval" element={<SHGProductMappingApproval />} />
            <Route path="shgProductMappingList" element={<SHGProductMappingApproval />} />

            <Route path="shgProductMappingList/edit/:id" element={<EditProductPage />} />

            <Route path="shgProductMappingListSHG" element={<SHGProductMappingListSHG />} />
            <Route path="viewInventorySHG" element={<ViewInventorySHG />} />

            <Route path="viewMyDepartmentUser" element={<OfficerInformation />} />
            <Route path="addDepartmentUser" element={<CreateOfficer />} />
            <Route path="manageProduct" element={<ManageProduct />} />
            <Route path="addProduct" element={<AddProduct />} />
            <Route path="manageCategory" element={<ManageCategory />} />
            <Route path="addProductCategory" element={<AddProductCategory />} />
            <Route path="memberActivityList" element={<ActivityList />} />
            <Route path="manageActivity" element={< ManageActivity />} />
            <Route path="addActivity" element={< AddActivity />} />
            <Route path="activityCategory" element={<ManageActivityCategory />} />
            <Route path="addCategory" element={< AddActivityCategory />} />
            <Route path="MpMartMis1" element={< MpMartMis1Report />} />
            <Route path="changepasswordadmin" element={<ChangePassword />} />

            <Route path="addinventory" element={<AddInventoryList />} />
            <Route path="addinventoryform" element={<AddInventoryForm />} />
            <Route path="viewinventory" element={<ViewInventory />} />
            <Route path="faqsmanage" element={<FaqManagement />} />
            <Route path="edit-inventory" element={<EditInventory />} />
            <Route path="odopDistrictForm" element={<OdopDistrictForm />} />
            <Route path="addWarehouse" element={<AddWarehousePage />} />
            <Route path="viewWarehouse" element={<ViewWarehousesPage />} />
            <Route path="viewAllReceipt" element={<ViewReceipt />} />
            <Route path="shgPaymentDetails" element={<ShgPaymentDetails />} />
            <Route path="sanctionOrders" element={<ViewSanctionOrders />} />



            {/* ADD EDIT PROFILE FOR DEPARTMENT/SHG */}
            <Route path="edit-profile" element={<EditProfile />} />

            {/* MIS Reports */}
            <Route path="shgRegistrationReport" element={<ShgRegistrationReport />} />
            <Route path="productPublishedReport" element={<ProductPublishedReport />} />
            <Route path="inventorySummaryReport" element={<InventorySummaryReport />} />
            <Route path="orderSummaryReport" element={<OrderSummaryReport />} />

            <Route
              path="receipt/ShowReceiptPdf/:receiptNo"
              element={<ReceiptPrintView />}
            />
          </Route>
        </Routes>



      </AuthProvider>
      <ToastContainer
        position="top-right"
        autoClose={3000}
        theme="colored"
        pauseOnHover
        newestOnTop
        closeOnClick
      />
      {/* <DistrictOdopEdit/> */}


    </>
  );
}

export default App;
