import React, { useState, useEffect } from "react";
import {useDispatch }  from "react-redux";
import {
  Navbar,
  Nav,
  Container,
  NavDropdown,
  Button,
  Form,
  Badge,
  OverlayTrigger, Tooltip,
} from "react-bootstrap";
import { FaSearch, FaShoppingCart, FaTimes, FaClipboardList } from "react-icons/fa";
import { getCategories } from "../services/categoryService";
import { useAuth } from "../context/AuthContext";
import { LogoutModal } from "./Modal/LogoutModal";
import { useSelector } from "react-redux";
import { useTranslation } from "react-i18next";
import { clearCart ,deleteCartFromBackend} from "../store/cartSlice";
import { useLocation } from "react-router-dom";

function NavBar() {
  const dispatch=useDispatch();
  const { user, logoutUser } = useAuth();
  const [showSearch, setShowSearch] = useState(false);
  const [categories, setCategories] = useState([]);
  const [showLogoutModal, setShowLogoutModal] = useState(false);
  const location=useLocation();
// const cartStatus=location.state?.from
  const IMAGE_URL = process.env.REACT_APP_IMAGE_BASE_URL;

  const cartCount = useSelector((state) => {
    const uniqueIds = new Set(state.cart.items.map(item => item.id));
    return uniqueIds.size;
  });

  const { t, i18n } = useTranslation();
  const lang = i18n.language;

  useEffect(() => {
    const fetchCategories = async () => {
      try {
        const data = await getCategories();
        setCategories(data);
      } catch (err) {
        console.error("Error fetching categories:", err);
      }
    };
    fetchCategories();
  }, []);

  //dynamic name ----palak
  const getName = (item) => {
    if (lang === "hi" && item.categoryNameHindi) {
      return item.categoryNameHindi;
    }
    return item.categoryName; // English default
  };
//   console.log("***********", cartStatus);
// if(cartStatus=="paymentResult"){
//   console.log("((**********************");
//   dispatch(clearCart());
//    dispatch(deleteCartFromBackend());
// }
 useEffect(() => {
    if (location.state?.from === "paymentResult") {
      dispatch(clearCart());
    }
  }, [location.state, dispatch]);

  return (
    <>
      {/* Top Bar */}
      <Navbar bg="light" className="shadow-sm border-bottom py-0">
        <Container fluid className="topbar-container">
          <div className="d-flex align-items-center topbar-logo-group">
            <img src={`${IMAGE_URL}/images/emblem.png`} width="50" className="me-3" />
            <img src={`${IMAGE_URL}/images/mki.png`} width="100" />
          </div>
          <div className="text-center topbar-center">
            {/* <img src={`${IMAGE_URL}/images/logo4.png`} width="130" className="img-fluid" alt="Aajeevika Mart"/> */}
            <img src={`${IMAGE_URL}/images/logo4.png`} className="img-fluid w-25" alt="Aajeevika Mart" />
          </div>
          <div className="d-flex align-items-center topbar-logo-group">
            <img src={`${IMAGE_URL}/images/AAJEEVIKALOGO.png`} width="110" className="me-3" />
            <img src={`${IMAGE_URL}/images/logo.png`} width="65" />
          </div>
        </Container>
      </Navbar>

      {/* Main Navbar */}
      <Navbar expand="lg" className="shadow-sm custom-navbar py-0">
        <Container fluid className="px-3">
          <Navbar.Toggle aria-controls="menu-bar" />

          {/* Mobile Cart */}
          <div className="d-flex align-items-center ms-auto d-lg-none">
            <div className="position-relative">
              <FaShoppingCart size={19} />
              {cartCount > 0 && (
                <Badge bg="danger" pill className="position-absolute top-0 start-100 translate-middle">
                  {cartCount}
                </Badge>
              )}
            </div>
          </div>
          <Navbar.Collapse id="menu-bar">
            <Nav className="mx-auto fw-semibold align-items-center flex-nowrap">

              <Nav.Link href="/aajiveekamart/" className="nav-item-link"><span>{t("common.home")}</span></Nav.Link>

              {categories.slice(0, 5).map((cat) =>
                cat.childList?.length ? (
                  <NavDropdown key={cat.id} title={getName(cat)} className="nav-item-link">
                    {cat.childList.map(sub => (
                      <NavDropdown.Item key={sub.id} href={`/aajiveekamart/productlist/${cat.id}/${sub.id}`}>
                        {getName(sub)}
                      </NavDropdown.Item>
                    ))}
                  </NavDropdown>
                ) : (
                  <Nav.Link key={cat.id} href={`/aajiveekamart/productlist/${cat.id}`} className="nav-item-link">
                    {getName(cat)}
                  </Nav.Link>
                )
              )}

              <NavDropdown title={t("common.collection")} id="category-dropdown" className="nav-item-link">
                {categories.map(cat =>
                  cat.childList?.length ? (
                    <NavDropdown
                      key={cat.id} title={getName(cat)} drop="end">
                      {cat.childList.map(sub => (
                        <NavDropdown.Item

                          key={sub.id} href={`/aajiveekamart/productlist/${cat.id}/${sub.id}`} >
                          {getName(sub)}
                        </NavDropdown.Item>
                      ))}
                    </NavDropdown>
                  ) : (
                    <NavDropdown.Item key={cat.id} href={`/aajiveekamart/productlist/${cat.id}`} >
                      {getName(cat)}
                    </NavDropdown.Item>
                  )
                )}
              </NavDropdown>

              <Nav.Link href="/aajiveekamart/odop" className="nav-item-link"><span>{t("common.odop")}</span></Nav.Link>
            </Nav>

            {/* Right section */}
            <div className="d-flex align-items-center mt-3 mt-lg-0 right-section">
              {/* <div className="me-3" style={{ cursor: "pointer" }} onClick={() => setShowSearch(!showSearch)}>
                  <FaSearch size={18} />
                </div> */}

                 <OverlayTrigger
                    placement="bottom"
                    overlay={<Tooltip id="order-history-tooltip">Cart</Tooltip>}
                  >
              <div className="position-relative me-3 d-none d-lg-block">
                <a href="/aajiveekamart/cart" className="fs-5 text-dark">
                  <FaShoppingCart />
                  {cartCount > 0 && <Badge bg="danger" pill className="position-absolute top-0 start-100 translate-middle">{cartCount}</Badge>}
                </a>
              </div>

              </OverlayTrigger>


              {!user ? (
                <>
                  <Button variant="outline-dark" href="/aajiveekamart/login" className="me-2">
                    {t("common.login")}</Button>
                  <Button variant="dark" href="/aajiveekamart/usertypeselection">{t("common.signup")}</Button>
                </>
              ) : (
                <>
                  <OverlayTrigger
                    placement="bottom"
                    overlay={<Tooltip id="order-history-tooltip">Order History</Tooltip>}
                  >
                    <Nav.Link href="/aajiveekamart/orderhistory"><FaClipboardList size={18} /></Nav.Link>
                  </OverlayTrigger>

                   <OverlayTrigger
                    placement="bottom"
                    overlay={<Tooltip id="order-history-tooltip">Profile</Tooltip>}
                  >
                  <NavDropdown align="end" title="👤" id="profile-dropdown" className="nav-item-link">
                    
                    <NavDropdown.Item href="/aajiveekamart/edit-profile">Edit Profile</NavDropdown.Item>
                    <NavDropdown.Divider />
                    <NavDropdown.Item href="/aajiveekamart/changepassword">Change Password</NavDropdown.Item>
                    <NavDropdown.Divider />
                    <button onClick={() => setShowLogoutModal(true)} className="dropdown-item text-danger fw-semibold">{t("common.logout")}</button>
                  </NavDropdown>
                  </OverlayTrigger>
                </>
              )}
            </div>
          </Navbar.Collapse>

        </Container>

        {showSearch && (
          <div className="search-floating bg-white shadow rounded p-2 position-absolute top-100 start-50 translate-middle-x">
            <Form className="d-flex flex-grow-1">
              <Form.Control placeholder="Search..." className="me-2" autoFocus />
              <Button variant="dark">Search</Button>
            </Form>
            <Button variant="outline-danger" size="sm" className="ms-2" onClick={() => setShowSearch(false)}><FaTimes /></Button>
          </div>
        )}

        <LogoutModal show={showLogoutModal} onClose={() => setShowLogoutModal(false)}   onConfirm={() => logoutUser("manual")}/>
      </Navbar>

      <style>{`
        .custom-navbar .navbar-nav {
          flex-wrap: nowrap !important;
          gap: 6px;
        }

        .custom-navbar .nav-item-link,
        .custom-navbar .dropdown-toggle {
          display: flex !important;
          align-items: center !important;
          height: 50px;
          padding: 0 8px !important;
          line-height: normal !important;
        }

        #profile-dropdown .nav-link,
        #profile-dropdown .dropdown-toggle {
          display: flex !important;
          align-items: center !important;
          height: 50px;
        }

        .custom-navbar {
          min-height: 50px;
        }

        .right-section {
          flex-shrink: 0 !important;
          margin-top: 0 !important;
        }

        /* Floating search */
        .search-floating { z-index: 1100; width: 90%; }

        /* Responsive font adjustments */
        @media(max-width:1200px) { .custom-navbar .nav-link { font-size:14px !important; } }
        @media(max-width:992px) { .custom-navbar .nav-link { font-size:13px !important; } }
        @media(max-width:768px) { .custom-navbar .nav-link { font-size:12px !important; } }

        .navbar,
.custom-navbar {
  position: relative;
  z-index: 1000 !important;
}
      `}</style>
    </>
  );
}

export default NavBar;
