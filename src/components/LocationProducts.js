
import React, { useEffect, useState } from "react";
import { Container, Row, Col, Nav, Button } from "react-bootstrap";
import ProductCard from "./ProductCard";
import MPOdopMap from "./MPOdopMap"; // odop map 

function LocationProducts() {
  const IMAGE_BASE_URL = process.env.REACT_APP_IMAGE_BASE_URL || "/assets";

  const locationData = {
    Bhopal: [
      { name: "Laddoo Mix", category: "Handicrafts", price: "₹800", image: `${IMAGE_BASE_URL}/images/ProductByLocation/Product1.JPG` },
      { name: "Organic Wheat", category: "Agriculture", price: "₹900", image: `${IMAGE_BASE_URL}/images/ProductByLocation/Product6.jpg` },
      { name: "Terracotta Pot", category: "Handicrafts", price: "₹1200", image: `${IMAGE_BASE_URL}/images/ProductByLocation/Product1(15).jpg` },
      { name: "Herbal Tea", category: "Food", price: "₹450", image: `${IMAGE_BASE_URL}/images/ProductByLocation/Product1(16).jpg` },
    ],
    Indore: [
      { name: "Cotton Saree", category: "Textiles", price: "₹1500", image: `${IMAGE_BASE_URL}/images/ProductByLocation/Product1(17).jpg` },
      { name: "Namkeen Pack", category: "Food", price: "₹250", image: `${IMAGE_BASE_URL}/images/ProductByLocation/Product1(18).jpg` },
      { name: "Soybean Oil", category: "Agriculture", price: "₹700", image: `${IMAGE_BASE_URL}/images/ProductByLocation/product9.jpg` },
    ],
    Jabalpur: [
      { name: "Marble Idol", category: "Handicrafts", price: "₹2000", image: `${IMAGE_BASE_URL}/images/ProductByLocation/product5.jpg` },
    ],
    Gwalior: [
      { name: "Handwoven Carpet", category: "Textiles", price: "₹3000", image: `${IMAGE_BASE_URL}/images/ProductByLocation/product6.jpg` },
    ],
  };

  const [activeLocation, setActiveLocation] = useState("Bhopal");
  const [visibleCount, setVisibleCount] = useState(2);

  const products = locationData[activeLocation] || [];
  const handleViewMore = () => setVisibleCount(prev => prev + 2);
  const handleLocationChange = (loc) => {
    setActiveLocation(loc);
    setVisibleCount(2);
  };
  const [windowWidth, setWindowWidth] = useState(window.innerWidth);

  useEffect(() => {
    function handleResize() {
      setWindowWidth(window.innerWidth);
    }
    window.addEventListener("resize", handleResize);
    return () => window.removeEventListener("resize", handleResize);
  }, []);

  const heightRem = windowWidth < 768 ? 25 : 40; // mobile 25rem, desktop 40rem

  return (
    <section >
        <Row>
          {/* Left: Tabs + Products */}
          {/* <Col md={6}>
            <h3 className="fw-bold mb-4">Products by Location</h3>

            <Nav variant="tabs" className="mb-4" activeKey={activeLocation} onSelect={handleLocationChange}>
              {Object.keys(locationData).map((loc, idx) => (
                <Nav.Item key={idx}>
                  <Nav.Link eventKey={loc}>{loc}</Nav.Link>
                </Nav.Item>
              ))}
            </Nav>

            <Row className="g-4">
              {products.slice(0, visibleCount).map((prod, idx) => (
                <Col key={idx} xs={12} sm={6} md={6}>
                  <ProductCard
                    name={prod.name}
                    category={prod.category}
                    price={prod.price}
                    image={prod.image}
                    onAddToCart={() => alert(`Added ${prod.name} to cart`)}
                  />
                </Col>
              ))}
            </Row>

            {visibleCount < products.length && (
              <div className="text-center mt-4">
                <Button variant="outline-primary" size="sm" onClick={handleViewMore}>
                  View More
                </Button>
              </div>
            )}
          </Col> */}

          {/* 👉 Right: React ODOP Map (NO IFRAME) */}
          {/* <Col
            md={6}
            className="d-flex align-items-center justify-content-center"
            style={{ borderLeft: "1px solid #686868e2" }}
          > */}
           
           
            {/* <div 
            style={{ width: "100%", height: "590px" }}>
              <MPOdopMap />
            </div> */}
<div
  style={{
    width: "100%",
    height: `${heightRem}rem`,
    backgroundImage: `url("${IMAGE_BASE_URL}/images/map-backgorund.png")`,
    backgroundSize: "cover",
    backgroundPosition: "center",
    backgroundRepeat: "no-repeat",
    position: "relative",
    overflow: "hidden",
  }}
>
  {/* Soft overlay */}
  <div
    style={{
      position: "absolute",
      inset: 0,
      background: "rgba(255, 255, 255, 0)",
      zIndex: 1,
    }}
  />
{/* 🌸 MADHYA PRADESH TEXT BADGE */}
<div
  style={{
    position: "absolute",
    top: "6%",
    right: "4%",
    background: "#035840ff", // pink
    color: "#fff",
    padding: "14px 28px",
    fontSize: windowWidth < 768 ? "16px" : "22px",
    fontWeight: "700",
    letterSpacing: "1px",
    borderRadius: "30px",
    zIndex: 4,
    boxShadow: "0 6px 14px rgba(0,0,0,0.25)",
    textTransform: "uppercase",
    pointerEvents: "none",
  }}
>
 One District One Product
</div>
<div
  style={{
    position: "absolute",
    bottom: "6%",
    left: "4%",
    // background: "#E91E63", // pink
    color: "#fff",
    padding: "14px 28px",
    fontSize: windowWidth < 768 ? "16px" : "22px",
    fontWeight: "700",
    letterSpacing: "1px",
    borderRadius: "30px",
    zIndex: 4,
    // boxShadow: "0 6px 14px rgba(0,0,0,0.25)",
    textTransform: "uppercase",
    pointerEvents: "none",
  }}
>
  Madhya Pradesh
</div>
  {/* MAP – top-left */}
  <div
    style={{
      position: "absolute",
      top: "0%",
      left: "4%",
      width: "90%",
      height: "80%",
      zIndex: 2,
    }}
  >
    <MPOdopMap />
  </div>

  {/* 🧺 BASKET IMAGE – ABOVE MAP */}
  <img
    src={`${IMAGE_BASE_URL}/images/odop-basket.png`}
    alt="ODOP Products"
    style={{
      position: "absolute",
      bottom: "-10%",
      right: "0%",
      width: "74%",
      zIndex: 3,
      pointerEvents: "none", // 👈 map still clickable
    }}
  />
  
</div>


          {/* </Col> */}
        </Row>
    
    </section>
  );
}

export default LocationProducts;
