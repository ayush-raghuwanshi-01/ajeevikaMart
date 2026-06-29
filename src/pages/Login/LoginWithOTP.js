import React, { useState, useContext, useEffect, useRef } from "react";
import {
  Container,
  Row,
  Col,
  Form,
  Button,
  InputGroup,
  Spinner,
  Alert,
  Modal,
} from "react-bootstrap";
import { toast, ToastContainer } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";
import { AuthContext } from "../../context/AuthContext";
import { useNavigate } from "react-router-dom";
import { login } from "../../services/authService";
import { FaMobileAlt, FaKey } from "react-icons/fa";
import api from "../../services/api";

const IMAGE_URL = process.env.REACT_APP_IMAGE_BASE_URL;

const LoginWithOTP = () => {
    const isValidationNeeded=false;
  const [mobile, setMobile] = useState("");
  const [otp, setOtp] = useState("");
  const [otpSent, setOtpSent] = useState(false);
  const [loading, setLoading] = useState(false);
  const [captchaInput, setCaptchaInput] = useState("");
  const [captcha, setCaptcha] = useState(generateCaptcha());
  const [error, setError] = useState("");
  const [message, setMessage] = useState("");
  const [showModal, setShowModal] = useState(false);
  const [userName, setUserName] = useState("");

  const { loginUser } = useContext(AuthContext);
  const navigate = useNavigate();
  const redirectTimeoutRef = useRef(null);


const [users, setUsers] = useState([]);
const [selectedUser, setSelectedUser] = useState(null);
const [userFetched, setUserFetched] = useState(false);
  // Generate simple captcha
  function generateCaptcha() {
    const chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
    return Array.from({ length: 5 }, () =>
      chars.charAt(Math.floor(Math.random() * chars.length))
    ).join("");
  }

  const validateMobile = (m) => /^\d{10}$/.test(m);

const fetchUsers = async () => {
  if (!validateMobile(mobile)) {
    toast.error("Enter valid mobile");
    return;
  }

  try {
    setLoading(true);

    const res = await api.get(
      `${process.env.REACT_APP_API_URL}/mpmartv/getUsersByMobile?mobile=${mobile}`
    );

    if (res.data.status) {
      setUsers(res.data.users);
      setUserFetched(true);
    } else {
      toast.error(res.data.message);
    }
  } catch (err) {
    toast.error("Error fetching users");
  } finally {
    setLoading(false);
  }
};
  // Send OTP
const handleSendOtp = async () => {
  if (!selectedUser) {
    toast.error("Please select user");
    return;
  }

  try {
    setLoading(true);

    const params = new URLSearchParams({
      userId: selectedUser.userId,
    }).toString();

    const response = await api.get(
      `${process.env.REACT_APP_API_URL}/mpmartv/generateOtpForLogin?${params}`
    );

    const result = response.data;

    if (result.status) {
      setUserName(result.userName);
      setMessage("OTP sent successfully!");
      setOtpSent(true);
    } else {
      setError(result.message || "Error sending OTP");
    }
  } catch (err) {
    setError("Error sending OTP");
  } finally {
    setLoading(false);
  }
};

  
  // Verify OTP
  const handleVerifyOtp = async (e) => {
    e.preventDefault();
    setError("");
    setMessage("");

    if (!otp || otp.length < 4) {
      toast.error("Enter a valid OTP.");
      return;
    }

    try {
      setLoading(true);
      //const res = await login(mobile.trim(), otp.trim());
const res = await login(selectedUser.username, otp)

      if (res?.status === "SUCCESS") {
        loginUser(res);
        setShowModal(true); // show success modal

        //  Redirect after 2 seconds
        redirectTimeoutRef.current = setTimeout(() => {
          setShowModal(false);
          //navigate("/");
        //  const role = (res.role || "").toUpperCase();
        
        //         //  CHANGE — navigation kept same, after cart fetch
        //         if (
        //           role.includes("DEPARTMENT") ||
        //           role.includes("ADMIN") ||
        //           role.includes("WAREHOUSE") ||
        //           role.includes("RURALMART") ||
        //           role.includes("SHG")
        //         ) {
        //           navigate("/admin");
        //         } else {
        //           navigate("/");
        //         }
        navigate("/change-password-otp");
              
        }, 2000);
      } else {
        setError("OTP is invalid or login failed.");
      }
    } catch (err) {
      console.error("OTP Verify Error:", err);
      const msg =
        err.message === "Bad credentials" || err.message.toLowerCase().includes("401")
          ? "Incorrect OTP."
          : err.message.toLowerCase().includes("403")
          ? "Access denied. Please contact administrator."
          : "Server error. Try again later.";
      setError(msg);
    } finally {
      setLoading(false);
    }
  };

  // Cleanup redirect timeout if component unmounts or modal closes manually



  return (
    <div
      className="login-bg"
      style={{
       backgroundImage: `url(${IMAGE_URL}/images/banner-1.jpg)`,
       backgroundSize: "cover",
       backgroundPosition: "center",
     }}

    >
      <div className="overlay"></div>
      <Container className="vh-100 d-flex justify-content-center align-items-center">
        <Row className="w-100">
          <Col md={{ span: 6, offset: 3 }} lg={{ span: 6, offset: 3 }}>
            <div className="glass-card p-5">
              <div className="logo-container mb-3 text-center">
                <img
                    src={`${IMAGE_URL}/images/aajeevika_logo_blue.png`}
                    alt="Logo"
                    className="logo-img"
                    onClick={() => navigate("/")}
                 />

              </div>

              <h4 className="text-center mb-2">आजीविका मार्ट</h4>
              <h6 className="text-center mb-4">मध्यप्रदेश शासन</h6>

              {error && <Alert variant="danger">{error}</Alert>}
              {message && <Alert variant="success">{message}</Alert>}

              <Form onSubmit={handleVerifyOtp}>
                {/* Mobile Number */}
                <Form.Group className="mb-3">
                  <Form.Label>Mobile Number</Form.Label>
                  <InputGroup>
                    <InputGroup.Text>
                      <FaMobileAlt />
                    </InputGroup.Text>
                    <Form.Control
                      type="text"
                      maxLength={10}
                      placeholder="Enter 10-digit mobile"
                      value={mobile}
                      onChange={(e) => setMobile(e.target.value.replace(/[^0-9]/g, ""))}
                      disabled={otpSent}
                      required
                    />
                  </InputGroup>
                </Form.Group>

<Button  variant="primary" className="w-100 login-btn mb-3" onClick={handleSendOtp} disabled={loading}
 
  onClick={fetchUsers}

>
  Fetch Users
</Button>
                {/* OTP Field */}
                {otpSent && (
                  <Form.Group className="mb-3">
                    <Form.Label>OTP</Form.Label>
                    <InputGroup>
                      <InputGroup.Text>
                        <FaKey />
                      </InputGroup.Text>
                      <Form.Control
                        type="text"
                        maxLength={6}
                        placeholder="Enter OTP"
                        value={otp}
                        onChange={(e) => setOtp(e.target.value.replace(/[^0-9]/g, ""))}
                        required
                      />
                    </InputGroup>
                  </Form.Group>
                )}

{userFetched && !otpSent && (
  <Form.Group className="mb-3">
    <Form.Label>Select User</Form.Label>

    <Form.Select
      value={selectedUser?.userId || ""}
      onChange={(e) => {
        const selected = users.find(
          (u) => String(u.userId) === e.target.value
        );

        setSelectedUser(selected);
      }}
    >
      <option value="">-- Select User --</option>

      {users.map((u) => (
        <option key={u.userId} value={u.userId}>
          {u.username} ({u.role})
        </option>
      ))}
    </Form.Select>
  </Form.Group>
)}

                {/* Captcha (before OTP sent) */}
                {!otpSent && (
                  <Form.Group className="mb-4">
                    <Form.Label>Captcha</Form.Label>
                    <Row className="g-2">
                      <Col md={6}>
                        <Form.Control
                          type="text"
                          placeholder="Enter captcha"
                          value={captchaInput}
                          onChange={(e) => setCaptchaInput(e.target.value.toUpperCase())}
                          required
                        />
                      </Col>
                      <Col md={4}>
                        <div
                          className="captcha-box d-flex align-items-center justify-content-center"
                          style={{
                            background: "#eee",
                            borderRadius: 6,
                            height: 38,
                            fontWeight: 600,
                            letterSpacing: 2,
                            userSelect: "none",
                          }}
                        >
                          {captcha}
                        </div>
                      </Col>
                      <Col md={2} className="p-0">
                        <Button variant="outline-secondary" onClick={() => setCaptcha(generateCaptcha())}>
                          ↻
                        </Button>
                      </Col>
                    </Row>
                  </Form.Group>
                )}

                {/* Buttons */}
                {!otpSent ? (
                  <Button variant="primary" className="w-100 login-btn mb-3" onClick={handleSendOtp} disabled={loading}>
                    {loading ? "Sending OTP..." : "Send OTP"}
                  </Button>
                ) : (
                  <Button type="submit" className="w-100 login-btn mb-3" disabled={loading}>
                    {loading ? "Verifying..." : "Verify OTP"}
                  </Button>
                )}

                <div className="text-center mt-3">
                  <Button variant="link" className="p-0" style={{ color: "#fff" }} onClick={() => navigate("/login")}>
                    Go to Login Page
                  </Button>
                </div>
              </Form>
            </div>
          </Col>
        </Row>
      </Container>

      {/*  Success Modal */}
      <Modal show={showModal} onHide={() => setShowModal(false)} centered backdrop="static">
        <Modal.Body className="text-center">
          <h5> OTP Verified Successfully!</h5>
          <p>Redirecting to AajeevikaMart home page...</p>
          <Spinner animation="border" variant="success" size="sm" />
        </Modal.Body>
      </Modal>

      <ToastContainer position="top-right" autoClose={3000} />
    </div>
  );
};

export default LoginWithOTP;