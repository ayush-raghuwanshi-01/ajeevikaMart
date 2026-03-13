import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { useTranslation } from "react-i18next";
import { Container, Row, Col, Card, Form, Spinner } from "react-bootstrap";
import axios from "axios";
import ProductCard from "./../components/ProductCard";
import { getCategories } from "../services/categoryService";
import CategoryAccordion from "./../components/CategoryAccordion";
import { useNavigate } from "react-router-dom";

function ProductList() {
  const navigate = useNavigate();

  const { t, i18n } = useTranslation();
  const { categoryId, subCategoryId, productIds } = useParams();

  const [categoryData, setCategoryData] = useState(null);
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [categories, setCategories] = useState([]);

  const [brand, setBrand] = useState("");
  const [priceRange, setPriceRange] = useState("");
  const [sortBy, setSortBy] = useState("");
  const [availability, setAvailability] = useState(false); //make it false for not filtering by quantity
  const [priceValue, setPriceValue] = useState(0);
  const [allProducts, setAllProducts] = useState([]);

  const [selectedCategoryIds, setSelectedCategoryIds] = useState([]);
  const [selectedSubCategoryIds, setSelectedSubCategoryIds] = useState([]);

  const [currentPage, setCurrentPage] = useState(1);
  const itemsPerPage = 12;

  const imageBase = process.env.REACT_APP_API_URL;
  const apiBase = process.env.REACT_APP_API_URL;

  const DEFAULT_IMG = `${process.env.REACT_APP_IMAGE_BASE_URL}/images/no-image-available.png`;

  const normalizeImg = (url) => {
    if (!url) return DEFAULT_IMG;
    const u = String(url);
    if (u.startsWith("http://") || u.startsWith("https://")) return u;
    if (u.startsWith("/")) return `${imageBase}${u}`;
    return `${imageBase}/${u}`;
  };

  // ---------------- API ----------------
  const fetchProducts = async (mainCategoryId, subIds, productId) => {
    if (!mainCategoryId) return; // ❗ never call with invalid category

    setLoading(true);
    try {
      const subIdsArray = Array.isArray(subIds) ? subIds : [];
      const subCategoryIdsParam =
        subIdsArray.length > 0 ? subIdsArray.join(",") : null;

      const res = await axios.get(
        `${apiBase}/mpmart/fetchCategoryWiseInventoryProducts.do/${mainCategoryId}`,
        {
          params: {
            subCategoryIds: subCategoryIdsParam,
            brand,
            priceRange,
            sortBy,
            availability,
            priceValue,
            page: 0,
            size: 500,
            ...(productId && { productMasterIds: productId }) // ✅ only if exists
          },
        }
      );

      const data = res.data;
      setCategoryData(data);

      let list = Array.isArray(data?.products) ? data.products : [];
      setAllProducts(list);
      setProducts(list);
      setCurrentPage(1);
    } catch (err) {
      console.error("Error fetching inventory products:", err);
      setProducts([]);
    } finally {
      setLoading(false);
    }
  };

  // ---------------- Load categories ----------------
  useEffect(() => {
    (async () => {
      try {
        const response = await getCategories();
        setCategories(Array.isArray(response) ? response : []);
      } catch (err) {
        console.error("Error fetching categories:", err);
      }
    })();
  }, []);

  // ---------------- On route change ----------------
  useEffect(() => {
    if (!categoryId) return;

    const subIdsArray = subCategoryId
      ? String(subCategoryId).split(",").map((x) => x.trim())
      : [];

    setSelectedCategoryIds([String(categoryId)]);
    setSelectedSubCategoryIds(subIdsArray);

    fetchProducts(categoryId, subIdsArray, productIds);
  }, [categoryId, subCategoryId, productIds]);

  // ---------------- On filters change ----------------
  useEffect(() => {
    if (selectedCategoryIds.length > 0) {
      fetchProducts(
        selectedCategoryIds[0],
        selectedSubCategoryIds,
        productIds
      );
    }
  }, [selectedSubCategoryIds, brand, priceRange, sortBy, availability, priceValue]);

  // ---------------- Pagination ----------------
  const paginatedProducts = products.slice(
    (currentPage - 1) * itemsPerPage,
    currentPage * itemsPerPage
  );

  const getCategoryTitle = () => {
    if (!categoryData) return t("products.allProducts");
    return i18n.language === "hi"
      ? categoryData.categoryNameHindi || categoryData.categoryName
      : categoryData.categoryName;
  };

  const getProductName = (prod) => {
    return i18n.language === "hi"
      ? prod.hindiName || prod.productName
      : prod.productName;
  };

  // ---------------- Filters ----------------
  const applyPriceFilter = (list) => {
    if (!priceRange) return list;
    return list.filter((p) => {
      const price = p.salePrice || 0;
      if (priceRange === "0-500") return price >= 0 && price <= 500;
      if (priceRange === "500-1000") return price > 500 && price <= 1000;
      if (priceRange === "1000-5000") return price > 1000 && price <= 5000;
      if (priceRange === "5000+") return price > 5000;
      return true;
    });
  };

  const applySorting = (list) => {
    if (!sortBy) return list;
    const sorted = [...list];
    if (sortBy === "newest")
      return sorted.sort(
        (a, b) => new Date(b.createdDate) - new Date(a.createdDate)
      );
    if (sortBy === "priceLowHigh")
      return sorted.sort(
        (a, b) => (a.salePrice || 0) - (b.salePrice || 0)
      );
    if (sortBy === "priceHighLow")
      return sorted.sort(
        (a, b) => (b.salePrice || 0) - (a.salePrice || 0)
      );
    return sorted;
  };

  const applyAvailability = (list) => {
    if (!availability) return list;
    return list.filter((p) => (p.quantityAvailable ?? 0) > 0);
  };

  useEffect(() => {
    let filtered = [...allProducts];
    filtered = applyAvailability(filtered);
    filtered = applyPriceFilter(filtered);
    filtered = applySorting(filtered);
    setProducts(filtered);
    setCurrentPage(1);
  }, [priceRange, sortBy, availability, allProducts]);
const clearFilters = () => {
  // reset filters
  setBrand("");
  setPriceRange("");
  setSortBy("");
  setAvailability(false);
  setPriceValue(0);

  // reset category selections
  setSelectedCategoryIds([]);
  setSelectedSubCategoryIds([]);

  // reset products
  setProducts([]);
  setAllProducts([]);

  // reset pagination
  setCurrentPage(1);

  
};


  // ---------------- UI (unchanged) ----------------
  return (
    <div style={{ backgroundColor: "#fff5f8", minHeight: "100vh" }}>
      <div
        style={{
          backgroundImage: `url(${imageBase}/banner-1.jpg)`,
          padding: "5px",
          color: "#000",
          backgroundSize: "cover",
          backgroundPosition: "center",
        }}
      ></div>

      <Container className="mt-4">
        <h2 className="mb-4">{getCategoryTitle()}</h2>

        <Row>
          {/* Sidebar */}
          <Col md={3}>
            <Card className="shadow-sm mb-4" style={{ borderRadius: "12px" }}>
              <Card.Body>
                <h5 className="fw-bold mb-3">{t("filters.title")}</h5>

                <Form.Select
                  className="mb-3"
                  value={priceRange}
                  onChange={(e) => setPriceRange(e.target.value)}
                >
                  <option value="">{t("filters.priceRange")}</option>
                  <option value="0-500">₹0 - ₹500</option>
                  <option value="500-1000">₹500 - ₹1000</option>
                  <option value="1000-5000">₹1000 - ₹5000</option>
                  <option value="5000+">{t("filters.above5k")}</option>
                </Form.Select>

                <Form.Select
                  className="mb-3"
                  value={sortBy}
                  onChange={(e) => setSortBy(e.target.value)}
                >
                  <option value="">{t("filters.sortBy")}</option>
                  <option value="newest">{t("filters.newest")}</option>
                  <option value="priceLowHigh">{t("filters.lowHigh")}</option>
                  <option value="priceHighLow">{t("filters.highLow")}</option>
                </Form.Select>

                <Form.Check
                  type="checkbox"
                  label={t("filters.availability")}
                  checked={availability}
                  onChange={(e) => setAvailability(e.target.checked)}
                  className="mb-3"
                />

                <h6 className="fw-bold">{t("filters.categories")}</h6>

                <CategoryAccordion
                  categories={categories}
                  selectedCategoryIds={selectedCategoryIds}
                  handleCategoryToggle={(id) => {
                    setSelectedCategoryIds([String(id)]);
                    setSelectedSubCategoryIds([]);
                    navigate(`/productlist/${id}`);
                  }}
                  selectedSubCategoryIds={selectedSubCategoryIds}
                  handleSubCategoryToggle={(subId) => {
                    setSelectedSubCategoryIds((prev) => {
                      const sid = String(subId);
                      const newList = prev.includes(sid)
                        ? prev.filter((x) => x !== sid)
                        : prev.concat([sid]);

                      navigate(
                        `/productlist/${selectedCategoryIds[0]}/${newList.join(",")}`
                      );

                      return newList;
                    });
                  }}

                  lang={i18n.language}
                />
                <button
  className="btn btn-outline-secondary w-100 mt-3"
  onClick={clearFilters}
>
  { "Clear Filters"}
</button>
              </Card.Body>
            </Card>
          </Col>

          {/* Products */}
          <Col md={9}>
            {loading ? (
              <div className="text-center py-5">
                <Spinner animation="border" variant="primary" />
              </div>
            ) : paginatedProducts.length === 0 ? (
              <div className="text-center py-5">
                <h5 className="fw-semibold text-muted">
                  No Products Found
                </h5>
                <p className="text-secondary mt-2">
                  Try changing filters or select another category.
                </p>
              </div>
            ) : (
              <Row>
                {paginatedProducts.map((prod) => {
                  const fallbackImages =
                    prod.images && prod.images.length
                      ? prod.images
                      : [
                        prod.imageUrl1,
                        prod.imageUrl2,
                        prod.imageUrl3,
                        prod.imageUrl4,
                        prod.imageUrl5,
                      ].filter(Boolean);

                  const images = (fallbackImages || []).map(normalizeImg);

                  return (
                    <Col
                      key={prod.inventoryId}
                      xs={12}
                      sm={6}
                      md={3}
                      style={{ padding: "10px" }}
                    >
                      <ProductCard
                        id={prod.inventoryId}
                        productId={prod.productMasterId}
                        name={getProductName(prod)}
                        category={getCategoryTitle()}
                     
                        //   price={`₹${prod.salePrice || 0}`}
                         salePrice={prod.salePrice}
                   mrpWithGst={prod.mrpWithGst}
                    hasDiscount={prod.hasDiscount}
                      discountPercent={prod.discountPercent}   

                        image={images[0] || DEFAULT_IMG}
                        images={images}
                         rating={Number(prod.avgRating) || 0}
                        reviews={Number(prod.totalReviews) || 0}
                        disableCardClick={true}
                        quantityAvailable={prod.quantityAvailable}
                      />
                    </Col>
                  );
                })}
              </Row>
            )}
          </Col>
        </Row>
      </Container>
    </div>
  );
}

export default ProductList;
