import React, { useEffect, useState } from "react";
import { Container, Row, Col, Card, Spinner } from "react-bootstrap";
import { Link } from "react-router-dom";
import {
  FaHammer,
  FaSpa,
  FaHome,
  FaLeaf,
  FaBolt,
  FaTshirt,
  FaTools,
  FaYarn,
  FaPaintBrush
} from "react-icons/fa";
import { FaBrush } from "react-icons/fa6";
import { getCategories } from "../services/categoryService";
import { useTranslation } from "react-i18next";


// 🎨 Category to icon mapping
const imageMap = {
  "Arts and Crafts": `${process.env.REACT_APP_IMAGE_BASE_URL}/images/categories/art.jpg`,
  "Beauty & Personal Care": `${process.env.REACT_APP_IMAGE_BASE_URL}/images/categories/beauty.jpg`,
  Construction: `${process.env.REACT_APP_IMAGE_BASE_URL}/images/categories/construction.jpg`,
  Electrical: `${process.env.REACT_APP_IMAGE_BASE_URL}/images/categories/electrical.jpg`,
  Fashion: `${process.env.REACT_APP_IMAGE_BASE_URL}/images/categories/fashion.jpg`,
  "Handloom Product": `${process.env.REACT_APP_IMAGE_BASE_URL}/images/categories/handloom.jpg`,
  "Home & Kitchen": `${process.env.REACT_APP_IMAGE_BASE_URL}/images/categories/home.jpg`,
  "Medicinal Plant Based Products": `${process.env.REACT_APP_IMAGE_BASE_URL}/images/categories/medicinal.jpg`,
  Default: `${process.env.REACT_APP_IMAGE_BASE_URL}/images/categories/art.jpg`,
};


function CategorySection() {
  const [categories, setCategories] = useState([]);
  const [loading, setLoading] = useState(true);

  const { t, i18n } = useTranslation();
  const lang = i18n.language; // "en" or "hi"


  useEffect(() => {
    const fetchCategories = async () => {
      try {
        const data = await getCategories();
        console.log("Fetched categories:", data);

        // ✅ Limit to first 8 categories only
        const limitedData = Array.isArray(data) ? data.slice(0, 8) : [];
        setCategories(limitedData);
      } catch (err) {
        console.error("Error fetching categories:", err);
      } finally {
        setLoading(false);
      }
    };

    fetchCategories();
  }, []);

  const getCatName = (cat) => {
    if (lang === "hi" && cat.categoryNameHindi) {
      return cat.categoryNameHindi;
    }
    return cat.categoryName; // English fallback
  };
const getImageUrl = (cat) => {
  if (!cat?.defaultImage) {
    return `${process.env.REACT_APP_IMAGE_BASE_URL}/images/categories/art.jpg`;
  }

  const img = cat.defaultImage;

  // Already full URL
  if (img.startsWith("http")) {
    return img;
  }

  // If starts with /
  if (img.startsWith("/")) {
    return `${process.env.REACT_APP_API_URL}${img}`;
  }

  // Only filename
  return `${process.env.REACT_APP_API_URL}/image/${img}`;
};

  return (
    <section className="py-5 bg-light">
      <Container>
        {/* Header */}
        <div className="d-flex justify-content-between align-items-center mb-4">
          <h3 className="fw-bold m-0">
            <span>{t("common.shopByCategories")}</span>
          </h3>

          {/* <Link to="/categories" className="text-pink fw-semibold text-decoration-none">
           {t("common.viewAll")} →
          </Link> */}
        </div>

        {/* Loader */}
        {loading ? (
          <div className="text-center py-5">
            <Spinner animation="border" variant="danger" />
          </div>
        ) : (
          <Row className="g-4 justify-content-center">
            {categories.map((cat, idx) => (
              <Col key={cat.id || idx} xs={6} md={3}>
                <Link to={`/productlist/${cat.id}`} className="text-decoration-none">
                  <Card
                    className="shadow-sm border-0 h-100"
                    style={{
                      borderRadius: "12px",
                      overflow: "hidden",
                      background: "#ffffff"
                    }}
                  >
                    {/* IMAGE SECTION */}
                    <div
                      style={{
                        width: "100%",
                        height: "140px",
                        backgroundColor: "#f7f7f7",
                        display: "flex",
                        alignItems: "center",
                        justifyContent: "center"
                      }}
                    >
                      <img
                        // src={imageMap[cat.categoryName] || imageMap["Default"]}
                        src={getImageUrl(cat)}
                        alt={getCatName(cat)}
                        style={{
                          width: "100%",
                          height: "100%",
                          objectFit: "cover"
                        }}
                      />
                    </div>

                    {/* TITLE */}
                    <Card.Body className="text-center">
                      <Card.Title
                        className="fw-semibold text-dark"
                        style={{ fontSize: "16px", marginTop: "10px" }}
                      >
                        {getCatName(cat)}
                      </Card.Title>
                    </Card.Body>
                  </Card>
                </Link>

              </Col>
            ))}
          </Row>
        )}
      </Container>
    </section>
  );
}

export default CategorySection;
