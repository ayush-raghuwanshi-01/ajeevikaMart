import React from "react";
import "bootstrap/dist/css/bootstrap.min.css";
import { useNavigate } from "react-router-dom";
  const IMAGE_URL = process.env.REACT_APP_IMAGE_BASE_URL;
const UserTypeSelection = ({ onSelect }) => {
  const navigate = useNavigate();

  const handleSelect = (type) => {
    if (type === "buyer") {
      navigate("/signup");
    } else if (type === "seller") {
      navigate("/shgregister");
    }
    if (onSelect) onSelect(type);
  };

  return (
    <div
      className="user-type-container d-flex justify-content-center align-items-center"
      style={{
        background: `url(${IMAGE_URL}/images/product-1.jpg) center/cover no-repeat`,
        height: "70vh",
        position: "relative",
      }}
    >
      {/* Dark overlay */}
      <div
        className="overlay position-absolute top-0 start-0 w-100 h-100"
        style={{
          backgroundColor: "rgba(0, 0, 0, 0.5)",
          zIndex: 1,
        }}
      ></div>

      <div
        className="text-center content text-white position-relative"
        style={{ zIndex: 2 }}
      >
        <h4 className="mb-5 fw-bold display-5 text-shadow">Select User Type</h4>

        <div className="d-flex justify-content-center flex-wrap gap-4">
          {/* Buyer Card */}
          <div
            className="user-card card text-center p-3 shadow-lg"
            onClick={() => handleSelect("buyer")}
            style={{
              width: "200px",
              cursor: "pointer",
              border: "none",
              borderRadius: "15px",
              transition: "transform 0.3s ease",
            }}
            onMouseEnter={(e) => (e.currentTarget.style.transform = "scale(1.05)")}
            onMouseLeave={(e) => (e.currentTarget.style.transform = "scale(1)")}
          >
            <div className="card-body">
              <div className="icon mb-3 fs-1">🛍️</div>
              <h5 className="fw-bold mb-2">Buyer</h5>
              <p className="text-muted small mb-0">
                Signup as a customer to explore and shop.
              </p>
            </div>
          </div>

          {/* Seller Card */}
          <div
            className="user-card card text-center p-3 shadow-lg"
            onClick={() => handleSelect("seller")}
            style={{
              width: "200px",
              cursor: "pointer",
              border: "none",
              borderRadius: "15px",
              transition: "transform 0.3s ease",
            }}
            onMouseEnter={(e) => (e.currentTarget.style.transform = "scale(1.05)")}
            onMouseLeave={(e) => (e.currentTarget.style.transform = "scale(1)")}
          >
            <div className="card-body">
              <div className="icon mb-3 fs-1">💼</div>
              <h5 className="fw-bold mb-2">Seller</h5>
              <p className="text-muted small mb-0">
                Signup as a seller to manage your store.
              </p>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default UserTypeSelection;
