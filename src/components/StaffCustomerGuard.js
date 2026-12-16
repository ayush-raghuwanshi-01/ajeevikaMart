import React from "react";
import { Navigate, useLocation } from "react-router-dom";
import { useAuth } from "../context/AuthContext";
import { getStaffHomePath, isCustomerSurface } from "../utils/staffSession";

/**
 * A logged-in staff session must not stay on customer login, home, or cart.
 * Browser back is navigation only, so the session stays and the user returns
 * to the staff landing page.
 */
const StaffCustomerGuard = ({ children }) => {
  const { user, loading } = useAuth();
  const { pathname } = useLocation();

  if (loading) {
    return <div>Loading...</div>;
  }

  const staffHome = getStaffHomePath(user?.role);
  if (user && staffHome && isCustomerSurface(pathname)) {
    return <Navigate to={staffHome} replace />;
  }

  return children;
};

export default StaffCustomerGuard;
