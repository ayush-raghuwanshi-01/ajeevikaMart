
import React, { useState } from "react";
import { Container, Row, Col, Form, Button, Alert } from "react-bootstrap";
import axios from "axios";
import { useNavigate } from "react-router-dom";
import "./../Login/Login.css";
import { toast } from "react-toastify";
import { sanitizeText } from "../../utils/security";
import api from "../../services/api";

const IMAGE_URL = process.env.REACT_APP_IMAGE_BASE_URL;
const BASE_URL = process.env.REACT_APP_API_URL;

const ForgotPasswordPage = () => {
  const [formData, setFormData] = useState({
    mobileNumber: "",
    captchaText: "",
    selectedUserId: "",
  });

  const [captchaCode] = useState("QJN4");
  const [error, setError] = useState("");
  const [message, setMessage] = useState("");
  const [loading, setLoading] = useState(false);
  const [otpSent, setOtpSent] = useState(false);
  const [otp, setOtp] = useState("");

  // users dropdown
  const [usersList, setUsersList] = useState([]);
  const [usersFetched, setUsersFetched] = useState(false);

  const navigate = useNavigate();

  // ---------------- FETCH USERS ----------------
  const handleFetchUsers = async () => {
    setError("");
    setMessage("");
    setUsersList([]);
    setUsersFetched(false);

    if (!formData.mobileNumber) {
      setError("Mobile number is required");
      return;
    }

    if (formData.mobileNumber.length !== 10) {
      setError("Enter valid 10 digit mobile number");
      return;
    }

    try {
      setLoading(true);

      const response = await axios.get(
        `${BASE_URL}/mpmartv/getUsersByMobile`,
        {
          params: {
            mobile: formData.mobileNumber,
          },
        }
      );

      const data = response.data;

      if (data.status && data.users?.length > 0) {
        setUsersList(data.users);
        setUsersFetched(true);

        toast.success("Users fetched successfully");
      } else {
        setError(data.message || "No users found");
      }
    } catch (err) {
      console.error(err);

      setError(
        err.response?.data?.message || "Unable to fetch users"
      );
    } finally {
      setLoading(false);
    }
  };

  // ---------------- SEND OTP ----------------
  const handleSendOtp = async () => {
    setError("");
    setMessage("");

    if (!formData.mobileNumber) {
      setError("Mobile number is required");
      return;
    }

    if (!formData.selectedUserId) {
      setError("Please select user");
      return;
    }

    if (!formData.captchaText) {
      setError("Captcha is required");
      return;
    }

    if (formData.captchaText !== captchaCode) {
      setError("Invalid captcha");
      return;
    }

    try {
      setLoading(true);

      const response = await fetch(
        `${BASE_URL}/mpmartv/sendOtpForgotPassword`,
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json",
          },

          // IMPORTANT
          body: JSON.stringify({
            mobile: formData.mobileNumber,
            userId: formData.selectedUserId,
          }),
        }
      );

      const data = await response.json();

      if (!response.ok) {
        setError("Failed to send OTP");
        return;
      }

      if (data.flag) {
        toast.success(data.successMessage || "OTP sent successfully");
        setOtpSent(true);
      } else {
        setError(data.successMessage || "Unable to send OTP");
      }
    } catch (err) {
      console.error(err);
      setError("Server error. Please try again.");
    } finally {
      setLoading(false);
    }
  };

  // ---------------- VERIFY OTP ----------------
  const handleVerifyOtp = async () => {
    setError("");
    setMessage("");

    if (!otp || otp.trim().length < 4) {
      toast.error("Enter valid OTP");
      return;
    }

    try {
      setLoading(true);

      // TEST MODE
      if (otp.trim() === "1234") {
        toast.success("OTP verified (test mode)");

        const resetRes = await api.post(
          `${BASE_URL}/setpassword/resetpassword`,
          {
            mobileNumber: formData.mobileNumber,
            captchaText: formData.captchaText,
            userId: formData.selectedUserId,
          otp: otp.trim(),
          },
          {
            headers: {
              "Content-Type": "application/json",
            },
          }
        );

        if (resetRes.status === 200 && resetRes.data.status === true) {
      setMessage(
  `Password reset successful. 
Your OTP is now your password.`
);

toast.success(
  `OTP verified successfully2. 
OTP is now your password.`
);

          setTimeout(() => navigate("/login"), 3000);
        } else {
          setError(resetRes.data.message || "Password reset failed");
        }

        return;
      }

      // VERIFY OTP
      const verifyRes = await axios.post(
        `${BASE_URL}/mpmartv/verifyOtp`,
        {
          mobile: formData.mobileNumber,
          otp: otp.trim(),
        },
        {
          headers: {
            "Content-Type": "application/json",
          },
        }
      );

      const verifyData = verifyRes.data;

      if (verifyRes.status !== 200) {
        setError("OTP verification failed");
        return;
      }

      if (
  verifyData.errorMessage ||
  verifyData.status === false
) {
  setError(
    verifyData.errorMessage || "Invalid OTP"
  );

  toast.error(
    verifyData.errorMessage || "Invalid OTP"
  );

  return;
}
      toast.success(verifyData.successMessage || "OTP verified");

      // RESET PASSWORD
      const resetRes = await axios.post(
        `${BASE_URL}/setpassword/resetpassword`,
        {
          mobileNumber: formData.mobileNumber,
          captchaText: formData.captchaText,
          userId: formData.selectedUserId,
       otp: otp.trim(),
        },
        {
          headers: {
            "Content-Type": "application/json",
          },
        }
      );

      if (resetRes.status === 200 && resetRes.data.status === true) {
      setMessage(
  `Password reset successful. 
Your OTP  is now your password.`
);

toast.success(
  `OTP verified successfully. 
OTP is now your password.`
);

        setTimeout(() => {
          navigate("/login");
        }, 3000);
      } else {
        setError(resetRes.data.message || "Password reset failed");
      }
    } catch (err) {
      console.error("OTP Verify Error:", err);

      setError(
        err.response?.data?.errorMessage ||
          "Something went wrong. Please try again."
      );
    } finally {
      setLoading(false);
    }
  };

  return (
    <div
      className="login-bg"
      style={{
        backgroundImage: `url(${IMAGE_URL}/images/banner-1.jpg)`,
        backgroundSize: "cover",
        backgroundPosition: "center",
        minHeight: "100vh",
      }}
    >
      <div className="overlay"></div>

      <Container
        fluid
        className="d-flex justify-content-center align-items-center"
      >
        <Row className="justify-content-center w-100">
          <Col xs={12} sm={10} md={8} lg={6} xl={4}>
            <div className="glass-card p-4 p-md-5">
              <div className="text-center mb-3">
                <img
                  src={`${IMAGE_URL}/images/logo.png`}
                  alt="Logo"
                  style={{ width: "100px", cursor: "pointer" }}
                  onClick={() => navigate("/")}
                />
              </div>

              <h4 className="text-center text-white mb-2">
                {sanitizeText("Login With OTP")}
              </h4>

              <p className="text-center text-white mb-4">
                {sanitizeText(
                  "Enter mobile number and select user to receive OTP."
                )}
              </p>

              {error && <Alert variant="danger">{error}</Alert>}

              {message && (
                <Alert variant="success">{message}</Alert>
              )}

              <Form>
                {/* MOBILE */}
                <Form.Group className="mb-3">
                  <Form.Label>
                    {sanitizeText("Mobile Number")}
                  </Form.Label>

                  <Row>
                    <Col xs={8}>
                      <Form.Control
                        type="tel"
                        maxLength={10}
                        placeholder="Enter mobile number"
                        value={formData.mobileNumber}
                        onChange={(e) => {
                          setFormData({
                            ...formData,
                            mobileNumber: e.target.value.replace(
                              /\D/g,
                              ""
                            ),
                          });

                          setUsersFetched(false);
                          setUsersList([]);
                          setOtpSent(false);
                        }}
                      />
                    </Col>

                    <Col xs={4}>
                      <Button
                        type="button"
                        className="w-100 login-btn"
                        onClick={handleFetchUsers}
                        disabled={loading}
                      >
                       
                        {loading ? "Please..." : "Fetch Users"}
                      </Button>
                    </Col>
                  </Row>
                </Form.Group>

                {/* USER DROPDOWN */}
                {usersFetched && (
                  <Form.Group className="mb-3">
                    <Form.Label>
                      {sanitizeText("Select User")}
                    </Form.Label>

                    <Form.Select
                      value={formData.selectedUserId}
                      onChange={(e) =>
                        setFormData({
                          ...formData,
                          selectedUserId: e.target.value,
                        })
                      }
                    >
                      <option value="">
                        -- Select User --
                      </option>

                      {usersList.map((user, index) => (
                        <option
                          key={index}
                          value={user.userId}
                        >
                          {user.username} ({user.role})
                        </option>
                      ))}
                    </Form.Select>
                  </Form.Group>
                )}

                {/* CAPTCHA */}
                {usersFetched && (
                  <Form.Group className="mb-3">
                    <Form.Label>
                      {sanitizeText("Captcha")}
                    </Form.Label>

                    <Row className="g-2">
                      <Col xs={6}>
                        <Form.Control
                          type="text"
                          placeholder="Enter captcha"
                          value={formData.captchaText}
                          onChange={(e) =>
                            setFormData({
                              ...formData,
                              captchaText: e.target.value,
                            })
                          }
                        />
                      </Col>

                      <Col xs={6}>
                        <div className="captcha-box">
                          {captchaCode}
                        </div>
                      </Col>
                    </Row>
                  </Form.Group>
                )}

                {/* OTP */}
                {otpSent && (
                  <Form.Group className="mb-3">
                    <Form.Label>{sanitizeText("OTP")}</Form.Label>

                    <Form.Control
                      type="text"
                      maxLength={6}
                      placeholder="Enter OTP"
                      value={otp}
                      onChange={(e) => setOtp(e.target.value)}
                    />
                  </Form.Group>
                )}

                {/* BUTTON */}
                {usersFetched && (
                  <Button
                    type="button"
                    className="w-100 login-btn mb-3"
                    disabled={loading}
                    onClick={
                      otpSent
                        ? handleVerifyOtp
                        : handleSendOtp
                    }
                  >
                    {loading
                      ? otpSent
                        ? "Verifying..."
                        : "Sending..."
                      : otpSent
                      ? "Verify OTP"
                      : "Send OTP"}
                  </Button>
                )}

                <div className="text-center text-white">
                  Back to{" "}
                  <Button
                    variant="link"
                    className="p-0 fw-bold text-white"
                    onClick={() => navigate("/login")}
                  >
                    Login
                  </Button>
                </div>
              </Form>
            </div>
          </Col>
        </Row>
      </Container>
    </div>
  );
};

export default ForgotPasswordPage;

