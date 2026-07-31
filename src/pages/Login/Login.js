import React, { useState, useContext,useEffect } from "react";
import {
  Container,
  Row,
  Col,
  Form,
  Button,
  InputGroup,
} from "react-bootstrap";
import { AuthContext } from "../../context/AuthContext";
import { FaUser, FaLock, FaHome } from "react-icons/fa";
import { useNavigate, useLocation } from "react-router-dom";
import { login } from "../../services/authService";
import "bootstrap/dist/css/bootstrap.min.css";
import "./Login.css";
import { toast, ToastContainer } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";
import { useDispatch, useSelector } from "react-redux";


// ⭐ CHANGE — import clearCart and fetchCart
import { fetchCartFromBackend } from "../../store/cartSlice";
import api from "../../services/api";

const IMAGE_URL = process.env.REACT_APP_IMAGE_BASE_URL;
const API_BASE_URL = process.env.REACT_APP_API_URL;


const LoginPage = () => {
  const isValidationNeeded=true;
  const location = useLocation();
  const orderFlag = location.state?.order || false;
  const redirectTo = location.state?.from || "/";
  const [formData, setFormData] = useState({
    username: "",
    password: undefined,
    captcha: "",
  });
  const [showPassword, setShowPassword] = useState(false);
  const [captcha, setCaptcha] = useState(generateCaptcha());
  const navigate = useNavigate();
  const { loginUser } = useContext(AuthContext);

  const { items: cartItems } = useSelector((state) => state.cart);
  const dispatch = useDispatch();

  function generateCaptcha() {
    const chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
    return Array.from({ length: 5 }, () =>
      chars.charAt(Math.floor(Math.random() * chars.length))
    ).join("");
  }
  useEffect(() => {
    if (location.state?.reason === "inactivity") {
      toast.warning("Session expired due to inactivity. Please login again.");
    }
  }, [location]);
  const handleLogin = async (e) => {
    e.preventDefault();   

    // VALIDATIONS…
    if (!formData.username.trim()) {
      toast.error("Please enter username.");
      return;
    }
    if (!formData.password.trim()) {
      toast.error("Please enter password.");
      return;
    }
    if (!formData.captcha.trim() && isValidationNeeded) {
      toast.error("Please enter captcha.");
      return;
    }
    if (formData.captcha.trim().toUpperCase() !== captcha && isValidationNeeded) {
      toast.error("Invalid captcha. Please try again.");
      setCaptcha(generateCaptcha());
      setFormData({ ...formData, captcha: "" });
      return;
    }

    try {
      const res = await login(formData.username.trim(), formData.password);
      //console.log("response:::: " + res);
      //dispatch(clearCurrentOrder());

      if (res?.status === "SUCCESS") {
        if (res.token) {
          sessionStorage.setItem("authToken", res.token);
        }
        loginUser(res);

        
        /**
         * Check store, if item present in store then add to cart.
         * step1 - check store
         * step2 - pick item from store and call addtocart
         * step3 - dispatch
         * step4 - get items from backend and merge it with items fetched in step3
         * 
         **/
       
            /////////////////MERGE CART LOGIC STARTS/////////////////////////////
           //if (location.state?.from === "/cart" || location.state?.from === "/") {
            const guestCart = JSON.parse(localStorage.getItem("cart"));

            if (guestCart?.items?.length > 0) {

              console.log("coming from cart");
              const guestCart = JSON.parse(localStorage.getItem("cart"));
              if (!guestCart || !guestCart.items || guestCart.items.length === 0) return;
              const guestCartDto = {
                // inventoryId: null,//send items only in case of guest cart
                // quantity: null,//send items only in case of guest cart
                items: guestCart.items.map(item => ({
                  inventoryId: item.id,
                  quantity: item.quantity
                }))

            };
            console.log("payload: " , guestCartDto);
            try {
         
                const response = await api.post(`${API_BASE_URL}/mpmart/mergeCart`, guestCartDto, 
                  // { withCredentials: true }
                );
                console.log("addtocart response ", response.data);
                if (response.data.status) {
                  console.log("Cart synced successfully");
                  // 4. Sync hone ke baad local storage saaf kar dein
                  localStorage.removeItem("cart");
              }
            } catch (error) {
              console.error("Error syncing cart:", error);
            }

           }
          
          /////////////////MERGE CART LOGIC ENDS/////////////////////////////
          

          dispatch(fetchCartFromBackend());

        console.log("cart items: " + cartItems);
        const role = (res.role || "").toUpperCase();


        //SP CHANGES -for testing
        // if (role.includes("SERVICE_PROVIDER")) {
        //        toast.error("You are not authorized to login.");
        //      return;
        // } 

        
        
//SP CHANGES -for testing
if (role.includes("SERVICE_PROVIDER")) {
    toast.success("Login Successful!");
    navigate("/sp/dashboard");
    return;
}

        // ⭐ CHANGE — navigation kept same, after cart fetch
        if (
          role.includes("DEPARTMENT") ||
          role.includes("ADMIN") ||
          role.includes("WAREHOUSE") ||
          role.includes("RURALMART") ||
          role.includes("SHG")
        ) {
          navigate("/admin");
        } else {
          navigate(location.state?.from || "/");
        }
      } else {
        toast.error(res?.message || "Login failed.");
        setCaptcha(generateCaptcha());
        setFormData({ ...formData, captcha: "" });
      }
    } catch (err) {
      toast.error(err.response?.data?.message || "Login failed.");
      setCaptcha(generateCaptcha());
      setFormData({ ...formData, captcha: "" });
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
        position: "relative",
        overflowY: "auto",
      }}
    >
      <div className="overlay"></div>

      <Container
        fluid
        className="d-flex justify-content-center align-items-center"
        style={{ minHeight: "100vh", padding: "30px 15px" }}
      >
        <Row className="justify-content-center w-100">
          <Col xs={12} sm={10} md={8} lg={6} xl={4} className="p-0">
            <div className="glass-card p-4 p-md-5 mt-4 mb-4">
          <div className="logo-container mb-3 text-center">
  <div className="">
    <img
      src={`${IMAGE_URL}/images/aajeevika_logo_blue.png`}
      alt="Logo"
      className="logo-img"
      onClick={() => navigate("/")}
    />
  </div>
</div>

              <h4 className="text-center mb-2">Aajeevika Mart</h4>
            

              <Form onSubmit={handleLogin}>
                {/* USERNAME */}
                <Form.Group className="mb-3">
                  <Form.Label>Username</Form.Label>
                  <InputGroup>
                    <InputGroup.Text>
                      <FaUser />
                    </InputGroup.Text>
                    <Form.Control
                      type="text"
                      placeholder="Enter username"
                      value={formData.username}
                      onChange={(e) =>
                        setFormData({ ...formData, username: e.target.value })
                      }
                    />
                  </InputGroup>
                </Form.Group>

                {/* PASSWORD */}
                <Form.Group className="mb-3">
                  <Form.Label>Password</Form.Label>
                  <InputGroup>
                    <InputGroup.Text>
                      <FaLock />
                    </InputGroup.Text>
                    <Form.Control
                      type={showPassword ? "text" : "password"}
                      placeholder="Enter password"
                      value={formData.password}
                      onChange={(e) =>
                        setFormData({ ...formData, password: e.target.value })
                      }
                    />
                    <Button
                      type="button"
                      variant="secondary"
                      onClick={() => setShowPassword(!showPassword)}
                    >
                      {showPassword ? "Hide" : "View"}
                    </Button>
                  </InputGroup>
                </Form.Group>

                {/* CAPTCHA */}
                <Form.Group className="mb-4">
                  <Form.Label>Captcha</Form.Label>
                  <Row className="g-2 align-items-center">
                    <Col xs={6}>
                      <Form.Control
                        type="text"
                        placeholder="Enter captcha"
                        value={formData.captcha}
                        onChange={(e) =>
                          setFormData({
                            ...formData,
                            captcha: e.target.value.toUpperCase(),
                          })
                        }
                      />
                    </Col>
                    <Col xs={4}>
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
                    <Col xs={2} className="p-0">
                      <Button
                        variant="outline-secondary"
                        onClick={() => {
                          setCaptcha(generateCaptcha());
                          setFormData({ ...formData, captcha: "" });
                        }}
                      >
                        ↻
                      </Button>
                    </Col>
                  </Row>
                </Form.Group>

                <Button type="submit" className="w-100 login-btn mb-3">
                  Login
                </Button>
                 <Button
                  type="button"
                  className="w-100 mb-3 d-flex align-items-center justify-content-center"
                   variant="outline-light"
                  onClick={() => navigate("/")}
                  >
                  <FaHome style={{ marginRight: 8 }} /> Home
                 </Button>

                <div className="d-flex justify-content-between mb-2 flex-wrap">
                  <Button
                    variant="link"
                    className="p-0 text-white"
                    style={{ fontSize: "0.9rem" }}
                    onClick={() => navigate("/loginwithotp")}
                  >
                    Login with OTP
                  </Button>

                  <Button
                    variant="link"
                    className="p-0 text-white"
                    style={{ fontSize: "0.9rem" }}
                    onClick={() => navigate("/forgotpassword")}
                  >
                    Forgot Password?
                  </Button>
                   {/*<Button
                    variant="link"
                    className="p-0 text-white"
                    style={{ fontSize: "0.9rem" }}
                    onClick={() => navigate("/changepassword")}
                  >
                    Change Password
                  </Button> */}
                </div>

                <div className="text-center mt-3 text-white">
                  Don't have an account?{" "}
                  <Button
                    variant="link"
                    className="p-0 fw-bold text-white"
                    onClick={() => navigate("/usertypeselection")}
                  >
                    Sign up
                  </Button>
                </div>
              </Form>
            </div>
          </Col>
        </Row>
      </Container>

      <ToastContainer position="top-right" />
    </div>
  );
};

export default LoginPage;

// import React, { useState, useContext } from "react";
// import {
//   Container,
//   Row,
//   Col,
//   Form,
//   Button,
//   InputGroup,
// } from "react-bootstrap";
// import { AuthContext } from "../../context/AuthContext";
// import { FaUser, FaLock } from "react-icons/fa";
// import { useNavigate, useLocation } from "react-router-dom";
// import { login } from "../../services/authService";
// import "bootstrap/dist/css/bootstrap.min.css";
// import "./Login.css";
// import { toast, ToastContainer } from "react-toastify";
// import "react-toastify/dist/ReactToastify.css";
// import { useDispatch } from "react-redux";
// import { fetchCartFromBackend } from '../../store/cartSlice';

// const IMAGE_URL = process.env.REACT_APP_IMAGE_BASE_URL;

// const LoginPage = () => {
//   const location = useLocation();
//   const orderFlag = location.state?.order || false;
//   const redirectTo = location.state?.from || "/";
//   const [formData, setFormData] = useState({
//     username: "",
//     password: "",
//     captcha: "",
//   });
//   const [showPassword, setShowPassword] = useState(false);
//   const [captcha, setCaptcha] = useState(generateCaptcha());
//   const navigate = useNavigate();
//   const { loginUser } = useContext(AuthContext);
//   const dispatch = useDispatch();

//   function generateCaptcha() {
//     const chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
//     return Array.from({ length: 5 }, () =>
//       chars.charAt(Math.floor(Math.random() * chars.length))
//     ).join("");
//   }

//   const handleLogin = async (e) => {
//     e.preventDefault();

//     // Username validation
//     if (!formData.username.trim()) {
//       toast.dismiss();
//       toast.error("Please enter username.", { autoClose: 3000 });
//       return;
//     }

//     // Password validation
//     if (!formData.password.trim()) {
//       toast.dismiss();
//       toast.error("Please enter password.", { autoClose: 3000 });
//       return;
//     }

//     // Captcha validation
//     if (!formData.captcha.trim()) {
//       toast.dismiss();
//       toast.error("Please enter captcha.", { autoClose: 3000 });
//       return;
//     }

//     if (formData.captcha.trim().toUpperCase() !== captcha) {
//       toast.dismiss();
//       toast.error("Invalid captcha. Please try again.", { autoClose: 3000 });
//       setCaptcha(generateCaptcha());
//       setFormData({ ...formData, captcha: "" });
//       return;
//     }

//     // Login API call
//     try {
//       const res = await login(formData.username.trim(), formData.password);
//       if (res?.status === "SUCCESS") {
//         loginUser(res);

//         // Wait a moment for cookie to save
//         setTimeout(() => {
//           dispatch(fetchCartFromBackend());
//         }, 2000);

//         const role = (res.role || "").toUpperCase();
//         if (role.includes("DEPARTMENT") || role.includes("ADMIN") || role.includes("WAREHOUSE") || role.includes("SHG")) {
//           navigate("/admin");
//         } else {
//           // else navigate(orderFlag ? "/orderhistory" : "/");
         
//           navigate(location.state?.from || "/");
//         }



//       } else {
//         toast.dismiss();
//         toast.error(res?.message || "Login failed.", { autoClose: 3000 });
//         setCaptcha(generateCaptcha());
//         setFormData({ ...formData, captcha: "" });
//       }
//     } catch (err) {
//       toast.dismiss();
//       toast.error(err.message || "Login failed.", { autoClose: 3000 });
//       setCaptcha(generateCaptcha());
//       setFormData({ ...formData, captcha: "" });
//     }
//   };

//   return (
//     <div
//       className="login-bg"
//       style={{
//         backgroundImage: `url(${IMAGE_URL}/images/banner-1.jpg)`,
//         backgroundSize: "cover",
//         backgroundPosition: "center",
//         minHeight: "100vh",
//         position: "relative",
//         overflowY: "auto",
//       }}
//     >
//       <div className="overlay"></div>

//       <Container
//         fluid
//         className="d-flex justify-content-center align-items-center"
//         style={{ minHeight: "100vh", padding: "30px 15px" }}
//       >
//         <Row className="justify-content-center w-100">
//           <Col xs={12} sm={10} md={8} lg={6} xl={4} className="p-0">
//             <div className="glass-card p-4 p-md-5 mt-4 mb-4">
//               <div className="logo-container mb-3 text-center">
//                 <img
//                   src={`${IMAGE_URL}/images/logo.png`}
//                   alt="Logo"
//                   className="logo-img"
//                   onClick={() => navigate("/")}
//                   style={{ width: "100px", cursor: "pointer" }}
//                 />
//               </div>

//               <h4 className="text-center mb-2">आजीविका मार्ट</h4>
//               <h6 className="text-center mb-4">मध्यप्रदेश शासन</h6>

//               <Form onSubmit={handleLogin}>
//                 {/* Username */}
//                 <Form.Group className="mb-3">
//                   <Form.Label>Username</Form.Label>
//                   <InputGroup>
//                     <InputGroup.Text>
//                       <FaUser />
//                     </InputGroup.Text>
//                     <Form.Control
//                       type="text"
//                       placeholder="Enter username"
//                       value={formData.username}
//                       onChange={(e) =>
//                         setFormData({ ...formData, username: e.target.value })
//                       }
//                     />
//                   </InputGroup>
//                 </Form.Group>

//                 {/* Password */}
//                 <Form.Group className="mb-3">
//                   <Form.Label>Password</Form.Label>
//                   <InputGroup>
//                     <InputGroup.Text>
//                       <FaLock />
//                     </InputGroup.Text>
//                     <Form.Control
//                       type={showPassword ? "text" : "password"}
//                       placeholder="Enter password"
//                       value={formData.password}
//                       onChange={(e) =>
//                         setFormData({ ...formData, password: e.target.value })
//                       }
//                     />
//                     <Button
//                       type="button"
//                       variant="secondary"
//                       onClick={() => setShowPassword(!showPassword)}
//                     >
//                       {showPassword ? "Hide" : "View"}
//                     </Button>
//                   </InputGroup>
//                 </Form.Group>

//                 {/* Captcha */}
//                 <Form.Group className="mb-4">
//                   <Form.Label>Captcha</Form.Label>
//                   <Row className="g-2 align-items-center">
//                     <Col xs={6}>
//                       <Form.Control
//                         type="text"
//                         placeholder="Enter captcha"
//                         value={formData.captcha}
//                         onChange={(e) =>
//                           setFormData({
//                             ...formData,
//                             captcha: e.target.value.toUpperCase(),
//                           })
//                         }
//                       />
//                     </Col>
//                     <Col xs={4}>
//                       <div
//                         className="captcha-box d-flex align-items-center justify-content-center"
//                         style={{
//                           background: "#eee",
//                           borderRadius: 6,
//                           height: 38,
//                           fontWeight: 600,
//                           letterSpacing: 2,
//                           userSelect: "none",
//                         }}
//                       >
//                         {captcha}
//                       </div>
//                     </Col>
//                     <Col xs={2} className="p-0">
//                       <Button
//                         variant="outline-secondary"
//                         onClick={() => {
//                           setCaptcha(generateCaptcha());
//                           setFormData({ ...formData, captcha: "" });
//                         }}
//                       >
//                         ↻
//                       </Button>
//                     </Col>
//                   </Row>
//                 </Form.Group>

//                 <Button type="submit" className="w-100 login-btn mb-3">
//                   Login
//                 </Button>

//                 <div className="d-flex justify-content-between mb-2 flex-wrap">
//                   <Button
//                     variant="link"
//                     className="p-0 text-white"
//                     style={{ fontSize: "0.9rem" }}
//                     onClick={() => navigate("/loginwithotp")}
//                   >
//                     Login with OTP
//                   </Button>

//                   <Button
//                     variant="link"
//                     className="p-0 text-white"
//                     style={{ fontSize: "0.9rem" }}
//                     onClick={() => navigate("/forgotpassword")}
//                   >
//                     Forgot Password?
//                   </Button>
//                 </div>

//                 <div className="text-center mt-3 text-white">
//                   Don't have an account?{" "}
//                   <Button
//                     variant="link"
//                     className="p-0 fw-bold text-white"
//                     onClick={() => navigate("/usertypeselection")}
//                   >
//                     Sign up
//                   </Button>
//                 </div>
//               </Form>
//             </div>
//           </Col>
//         </Row>
//       </Container>

//       <ToastContainer position="top-right" />
//     </div>
//   );
// };

// export default LoginPage;
