/**
 * Staff roles already leave the customer site after login.
 * Keep this list aligned with completeLoginSession.
 */
export function getStaffHomePath(role) {
  const value = String(role || "").toUpperCase();
  if (!value) return null;
  if (value.includes("SERVICE_PROVIDER")) return "/sp/dashboard";
  if (
    value.includes("DEPARTMENT") ||
    value.includes("ADMIN") ||
    value.includes("WAREHOUSE") ||
    value.includes("RURALMART") ||
    value.includes("SHG")
  ) {
    return "/admin";
  }
  return null;
}

const CUSTOMER_EXACT_PATHS = new Set([
  "/",
  "/login",
  "/loginwithotp",
  "/forgotpassword",
  "/signup",
  "/usertypeselection",
  "/cart",
  "/checkout",
  "/checkoutDetails",
  "/wishlist",
  "/orderhistory",
  "/edit-profile",
  "/changepassword",
  "/odop",
]);

export function isCustomerSurface(pathname) {
  const path = String(pathname || "").replace(/\/+$/, "") || "/";
  if (CUSTOMER_EXACT_PATHS.has(path)) return true;
  return (
    path.startsWith("/productlist/") ||
    path.startsWith("/productdetails/") ||
    path.startsWith("/odop-detail/")
  );
}
