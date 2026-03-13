import React, { useState, useEffect } from "react";
import { Collapse, Nav, Spinner } from "react-bootstrap";
import {
  FaChevronDown,
  FaChevronUp,
  FaBars,
  FaTimes,
  FaRegCircle
} from "react-icons/fa";
import { FaAngleRight } from "react-icons/fa";
import "./Sidebar.css"; // 👈 use this new CSS file
import api from "../../../services/api";

const Sidebar = ({ isSidebarOpen, setIsSidebarOpen}) => {
  const demography = JSON.parse(localStorage.getItem("demography") || "{}");
  const demographyType = demography?.demographyTypeName;
  //console.log("demographyType:: ", demographyType)
  const MENUS = ["Inventory", "View Inventory","View Warehouse", "MpMart MIS", "Purchase Requests", "Odop District Form", "Customer's List", "View All Receipt","SHG Payment Details","Sanction Orders"];
const user = JSON.parse(localStorage.getItem("user") || "{}");
const userRole = user?.role;
  
  const [openMenu, setOpenMenu] = useState(null);

  const [menus, setMenus] = useState([]);
  const [submenus, setSubmenus] = useState([]);
  const [loading, setLoading] = useState(true);

  const toggleMenu = (menuId) => {
    setOpenMenu(openMenu === menuId ? null : menuId);
  };

  useEffect(() => {
    api.get(`${process.env.REACT_APP_API_URL}/api/nav/sidebar`)//, { credentials: "include" })

      .then((data) => {
        if (data.data.status === "SUCCESS") {
          setMenus(data.data.menus);
          setSubmenus(data.data.submenus);
        }
        setLoading(false);
      })
      .catch((err) => {
        console.error("Sidebar API error:", err);
        setLoading(false);
      });
  }, []);

  const getSubMenus = (parentId) => {
    return submenus.filter((sub) => sub.parentId === String(parentId));
  };

  /*const filteredMenus =
   demographyType === "District" || demographyType === "Block"
     ? menus.filter(menu => !INVENTORY_MENUS.includes(menu.name))
     : menus; */

  const filteredMenus = menus.filter(menu => {


  // 🔹 Show View Inventory SHG ONLY for ROLE_SHG
  if (menu.url === "#viewInventorySHG") {
    return userRole === "ROLE_SHG";
  }
    
    // 1. If it's District or Block, apply the Inventory filter
    if (demographyType === "District" || demographyType === "Block") {

      // First, check if the menu is in the excluded inventory list
      if (MENUS.includes(menu.name)) {
        return false;
      }

      // 2. Additional specific rule: Hide "Officers Information" only for Block
      if (demographyType === "Block" && menu.id === 7) {
        return false;
      }


    }

    // Otherwise, show the menu
    return true;
  });

  return (
    <>
      {/* 🔹 Mobile toggle button */}
      <div className="sidebar-toggle d-lg-none">
        <button
          className="btn btn-sm btn-outline-pink d-flex align-items-center"
          onClick={() => setIsSidebarOpen(!isSidebarOpen)}
        >
          {isSidebarOpen ? <FaTimes size={18} /> : <FaBars size={18} />}
          <span className="ms-2 fw-semibold">Menu</span>
        </button>
      </div>

      {/* 🔹 Sidebar */}
      <div className={`sidebar ${isSidebarOpen ? "open" : "closed"}`}>
        <div className="sidebar-header">
          <h5 className="fw-bold text-center mb-0">Panel</h5>
        </div>

        {loading ? (
          <div className="text-center py-4">
            <Spinner animation="border" variant="secondary" />
          </div>
        ) : (
          // <Nav className="flex-column">
          //   {menus.map((menu) => {
          //     const subList = getSubMenus(menu.id);
          //     const hasSubmenu = subList.length > 0;

          //     return (
          //       <div className="sidebar-item" key={menu.id}>
          //         <div
          //           className="sidebar-link"
          //           onClick={() =>
          //             hasSubmenu
          //               ? toggleMenu(menu.id)
          //               : (window.location = menu.url.replace("#", "/aajiveekamart/admin/"))
          //           }
          //         >
          //           <span>{menu.name}</span>
          //           {hasSubmenu &&
          //             (openMenu === menu.id ? (
          //               <FaChevronUp className="ms-auto" />
          //             ) : (
          //               <FaChevronDown className="ms-auto" />
          //             ))}
          //         </div>

          //         {hasSubmenu && (
          //           <Collapse in={openMenu === menu.id}>
          //             <div className="submenu">
          //               {subList.map((sub) => (
          //                 <Nav.Link
          //                   key={sub.id}
          //                   href={sub.url}
          //                   className="submenu-link"
          //                 >
          //                   <FaRegCircle className="me-2 small-icon" />
          //                   {sub.name}
          //                 </Nav.Link>
          //               ))}
          //             </div>
          //           </Collapse>
          //         )}
          //       </div>
          //     );
          //   })}
          // </Nav>
          <Nav className="flex-column">
            <div className="sidebar-item">
            </div>
            {filteredMenus.map((menu) => {
              const subList = getSubMenus(menu.id);
              const hasSubmenu = subList.length > 0;

              return (
                <div className="sidebar-item" key={menu.id}>
       <div
  className={`sidebar-link ${openMenu === menu.id ? "active" : ""}`}
  onClick={() =>
    hasSubmenu
      ? toggleMenu(menu.id)
      : (window.location = menu.url.replace("#", "/aajiveekamart/admin/"))
  }
>
  <span>{menu.name}</span>

  {hasSubmenu && (
    <FaAngleRight
      size={14}
      style={{
        marginLeft: "auto",
        transition: "transform 0.3s ease",
        transform: openMenu === menu.id ? "rotate(90deg)" : "rotate(0deg)",
      }}
    />
  )}
</div>
                 {hasSubmenu && (
  <Collapse in={openMenu === menu.id}>
    <div className="submenu">
      {subList.map((sub) => (
        <Nav.Link
          key={sub.id}
          className="submenu-link"
          onClick={() => {
            const cleanUrl = sub.url.replace(
              "#",
              "/aajiveekamart/admin/"
            );
            window.location.href = cleanUrl;
          }}
        >
         
          <span className="submenu-text">{sub.name}</span>
        </Nav.Link>
      ))}
    </div>
  </Collapse>
)}
                </div>
              );
            })}
          </Nav>

        )}
      </div>
    </>
  );
};

export default Sidebar;  