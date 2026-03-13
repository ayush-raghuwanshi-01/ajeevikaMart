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
    number:""
  });

  const [captchaCode] = useState("QJN4"); // demo captcha
  const [error, setError] = useState("");
  const [message, setMessage] = useState("");
  const [loading, setLoading] = useState(false);
  const [otpSent, setOtpSent] = useState(false);
  const [otp, setOtp] = useState("");

  const navigate = useNavigate();

  // ---------------- Send OTP ----------------
  const handleSendOtp = async () => {
    setError("");
    setMessage("");

    if (!formData.mobileNumber) {
      setError("Mobile number is required");
      return;
    }

    try {
      setLoading(true);

      const response = await fetch(
        `${BASE_URL}/mpmartv/sendOtpForgotPassword`,
        {
          method: "POST",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify({
            mobile: formData.mobileNumber,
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

  // ---------------- Verify OTP + Reset Password ----------------
  const handleVerifyOtp = async () => {
    setError("");
    setMessage("");

    if (!otp || otp.trim().length < 4) {
      toast.error("Enter a valid OTP");
      return;
    }

    try {
      setLoading(true);

          //  TESTING OTP BYPASS
    if (otp.trim() === "1234") {
      toast.success("OTP verified (test mode)");

      const resetRes = await api.post(
        `${BASE_URL}/setpassword/resetpassword`,
        {
          mobileNumber: formData.mobileNumber,
          captchaText: formData.captchaText,
          number: otp.trim(), 
        },
        { headers: { "Content-Type": "application/json" } }
      );

      //if (resetRes.status === 200 && resetRes.data.status === "SUCCESS") {
      if (resetRes.status === 200 && resetRes.data.status === true) {
        setMessage(resetRes.data.message || "Password reset successful");
        toast.success("Password reset successful");

        setTimeout(() => navigate("/login"), 3000);
      } else {
        setError(resetRes.data.message || "Password reset failed");
      }

      return; //  stop further execution
    }


      //  Verify OTP
      const verifyRes = await axios.post(
        `${BASE_URL}/mpmartv/verifyOtp`,
        {
          mobile: formData.mobileNumber,
          otp: otp.trim(),
        },
        { headers: { "Content-Type": "application/json" } }
      );

      const verifyData = verifyRes.data;

      if (verifyRes.status !== 200) {
        setError("OTP verification failed");
        return;
      }

      if (verifyData.errorMessage) {
        toast.error(verifyData.errorMessage);
        return;
      }

      toast.success(verifyData.successMessage || "OTP verified");

      //  Reset Password
      const resetRes = await axios.post(
        `${BASE_URL}/setpassword/resetpassword`,
        {
          mobileNumber: formData.mobileNumber,
          captchaText: formData.captchaText,
          number: otp.trim()
        },
        { headers: { "Content-Type": "application/json" } }
      );

      if (resetRes.status === 200 && resetRes.data.status === "SUCCESS") {
        setMessage(resetRes.data.message || "Password reset successful");
        toast.success("Password reset successful");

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

      <Container fluid className="d-flex justify-content-center align-items-center">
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

              <h4 className="text-center text-white mb-2">{sanitizeText("Forgot Password")}</h4>
              <p className="text-center text-white mb-4">
                {sanitizeText("Enter your registered mobile number to receive an OTP.")}
              </p>

              {error && <Alert variant="danger">{error}</Alert>}
              {message && <Alert variant="success">{message}</Alert>}

              <Form>
                {/* Mobile */}
                <Form.Group className="mb-3">
                  <Form.Label>{sanitizeText("Mobile Number")}</Form.Label>
                  <Form.Control
                    type="tel"
                    maxLength={10}
                    placeholder="Enter registered mobile number"
                    value={formData.mobileNumber}
                    onChange={(e) =>
                      setFormData({
                        ...formData,
                        mobileNumber: e.target.value,
                      })
                    }
                  />
                </Form.Group>

                {/* Captcha */}
                <Form.Group className="mb-3">
                  <Form.Label>{sanitizeText("Captcha")}</Form.Label>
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
                      <div className="captcha-box">{captchaCode}</div>
                    </Col>
                  </Row>
                </Form.Group>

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

                {/* Button */}
                <Button
                  type="button"
                  className="w-100 login-btn mb-3"
                  disabled={loading}
                  onClick={otpSent ? handleVerifyOtp : handleSendOtp}
                >
                  {loading
                    ? otpSent
                      ? "Verifying..."
                      : "Sending..."
                    : otpSent
                    ? "Verify OTP"
                    : "Send OTP"}
                </Button>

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
