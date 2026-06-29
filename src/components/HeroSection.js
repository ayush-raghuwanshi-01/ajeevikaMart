

import React, { useState, useEffect } from "react";
import { Carousel, Container, Badge } from "react-bootstrap";
import "./HeroSection.css"; // ✅ Add styles here
import { useTranslation } from "react-i18next";
import { useNavigate } from "react-router-dom";
import { getCategories } from "../services/categoryService";
import { fetchProductList } from "../services/productService";


function HeroSection() {

  const [products, setProducts] = useState([]);
  const [selectedProduct, setSelectedProduct] = useState([]);

  const IMAGE_BASE_URL = process.env.REACT_APP_IMAGE_BASE_URL || "/assets";

  const { t } = useTranslation();

  const suggestions = [
    "Handicrafts",
    "Textiles",
    "Agriculture",
    "Food Products",
    "Local Artisans",
  ];
  const [categories, setCategories] = useState([]);
  const navigate = useNavigate();

  const [searchText, setSearchText] = useState("");
  const [selectedCategories, setSelectedCategories] = useState([]);
  const [showDropdown, setShowDropdown] = useState(false);
  const slides = [
    {
      image: `${IMAGE_BASE_URL}/images/banner-1.jpg`,
      title: t("common.title1"),

      subtitle:
        t("common.subTitle1"),
      showSearch: true,
      loading: "eager", // First slide loads immediately
    },
    {
      image: `${IMAGE_BASE_URL}/images/DIDI CAFE CM House Bhopal.jpg`,
      title: t("common.title2"),
      subtitle: t("common.subTitle2"),
      showSearch: false,
      loading: "lazy",
    },
    {
      image: `${IMAGE_BASE_URL}/images/DIDI CAFE Vikas Bhavan.jpg`,
      title: t("common.title3"),
      subtitle: t("common.subTitle3"),
      showSearch: false,
      loading: "lazy",
    },
  ];

  useEffect(() => {
    
    const loadInitialData = async () => {
      try {
        // existing category call
        const categoryData = await getCategories();
        setCategories(flattenCategories(categoryData));

        // NEW: product API call
        const productData = await fetchProductList();
        setProducts(productData || []);

      } catch (err) {
        console.error("Error loading search data:", err);
      }
    };

    loadInitialData();
  }, []);


  const flattenCategories = (data = []) => {
    const result = [];

    data.forEach((parent) => {
      if (parent?.categoryName) {
        result.push({
          id: parent.id,
          name: parent.categoryName.trim(),
          parentId: parent.parentId,
          type: "PARENT",
        });
      }

      if (Array.isArray(parent.childList)) {
        parent.childList.forEach((child) => {
          if (child?.categoryName) {
            result.push({
              id: child.id,
              name: child.categoryName.trim(),
              parentId: parent.id,
              type: "CHILD",
            });
          }
        });
      }
    });

    return result;
  };

  const filteredCategories = categories.filter((cat) => {
    const text = cat?.name || "";
    return (
      text.toLowerCase().includes(searchText.toLowerCase()) &&
      !selectedCategories.some((c) => c.id === cat.id)
    );
  });

  const filteredProducts = products.filter((p) => {
    const text = p?.productName || "";
    return (
      text.toLowerCase().includes(searchText.toLowerCase()) &&
      !selectedProduct?.some((sp) => sp.id === p.id)
    );
  });



  const addCategory = (cat) => {
    console.log(cat)
    setSelectedCategories([...selectedCategories, cat]);
    setSearchText("");
    setShowDropdown(false);
  };

  const addProduct = (product) => {
  setSelectedProduct((prev) => [...prev, product]);

  // DO NOT AUTO SELECT CATEGORY
  // Just keep the product

  setSearchText("");
  setShowDropdown(false);
};





  const removeCategory = (id) => {
    setSelectedCategories(selectedCategories.filter((c) => c.id !== id));
    // setSelectedProduct(null);
  };

  const handleSearch = () => {

    //NEW PRODUCT LOGIC (ADDED)

    if (selectedProduct.length > 0) {
  const p = selectedProduct[0];

  const parentId = p.category.parentId;
  const subIds = p.category.id;
  const productIds = selectedProduct.map(p => p.id).join(",");

  navigate(`/productlist/${parentId}/${subIds}/${productIds}`);
  return;
}



    if (!selectedCategories.length) return;

    // Parent categories selected
    const parents = selectedCategories.filter(c => c.type === "PARENT");

    // Sub-categories selected
    const children = selectedCategories.filter(c => c.type === "CHILD");

    // Case 1: Only parent selected
    if (parents.length && !children.length) {
      navigate(`/productlist/${parents[0].id}`);
      return;
    }

    // Case 2: Sub-categories selected
    if (children.length) {
      // Take parentId from first child (all children belong to same parent ideally)
      const parentId = children[0].parentId;

      const subIds = children.map(c => c.id).join(",");
      navigate(`/productlist/${parentId}/${subIds}`);
      return;
    }
  };


  return (
    <Carousel controls={false} indicators={true} interval={5000} fade>
      {slides.map((slide, idx) => (
        <Carousel.Item key={idx}>
          <div
            className="hero-slide"
            style={{
              backgroundImage: `url('${slide.image}')`,
            }}
          >
            <div className="hero-overlay">
              <h1 className="hero-title" style={{ textTransform: "uppercase" }}>{slide.title}</h1>
              <p className="hero-subtitle">{slide.subtitle}</p>

              {slide.showSearch && (
                <>
                  <Container className="hero-search position-relative">
                    <div className="multi-select-input">
                      {/* CATEGORY CHIPS */}
                      {selectedCategories.map((cat) => (
                        <span key={`cat-${cat.id}`} className="selected-chip">
                          {cat.name}
                          <span
                            className="remove-chip"
                            onClick={() => removeCategory(cat.id)}
                          >
                            ×
                          </span>
                        </span>
                      ))}

                      {/* PRODUCT CHIPS */}
                      {selectedProduct.map((prod) => (
                        <span
                          key={`prod-${prod.id}`}
                          className="selected-chip product-chip"
                        >
                          {prod.productName}
                          <span
                            className="remove-chip"
                            onClick={() =>
                              setSelectedProduct(selectedProduct.filter(p => p.id !== prod.id))
                            }
                          >
                            ×
                          </span>
                        </span>
                      ))}


                      <input
                        type="text"
                        className="search-input"
                        placeholder={
                          selectedCategories.length ? "" : "Search products, categories..."
                        }
                        value={searchText}
                        onChange={(e) => {
                          setSearchText(e.target.value);
                          setShowDropdown(true);
                          console.log("search text::", e.target.value)
                        }}
                        onFocus={() => setShowDropdown(true)}
                      />
                    </div>

                    <button className="btn hero-btn" onClick={handleSearch}>
                      🔍 Search
                    </button>

                    {showDropdown && searchText && (filteredCategories.length > 0 || filteredProducts.length > 0) && (
                      <div className="autocomplete-dropdown">
                        {filteredCategories.map((cat) => (
                          <div
                            key={cat.id}
                            className={`autocomplete-item ${cat.type === "PARENT" ? "parent" : "child"}`}
                            onClick={() => addCategory(cat)}
                          >
                            <span className="item-name">{cat.name}</span>
                            {cat.type === "PARENT" && (
                              <span className="item-tag">Category</span>
                            )}
                          </div>
                        ))}
                        {/* PRODUCT RESULTS */}

                        {filteredProducts.map((product) => (
                          <div
                            key={product.id}
                            className="autocomplete-item product"
                            onClick={() => addProduct(product)}

                          >
                            <span className="item-name">{product.productName}</span>
                            <span className="item-tag">Product</span>
                          </div>
                        ))}


                      </div>

                    )}
                  </Container>


                  {/* <div className="selected-categories mt-2">
                    {selectedCategories.map((cat) => (
                      <Badge
                        key={cat.id}
                        bg="primary"
                        pill
                        className="me-2"
                        style={{ cursor: "pointer" }}
                        onClick={() => removeCategory(cat.id)}
                      >
                        {cat.name} ✕
                      </Badge>
                    ))}
                  </div> */}
                  {/* {selectedProduct.map((p) => (
                    <span key={p.id} className="selected-chip product">
                      {p.productName}
                      <span
                        className="remove-chip"
                        onClick={() =>
                          setSelectedProduct(selectedProduct.filter(sp => sp.id !== p.id))
                        }
                      >
                        ×
                      </span>
                    </span>
                  ))} */}

                  {/* <div className="hero-tags">
                    {suggestions.map((tag, i) => (
                      <Badge
                        key={i}
                        pill
                        bg="light"
                        text="dark"
                        className="hero-tag"
                        onClick={() => alert(`Search for "${tag}"`)}
                      >
                        {tag}
                      </Badge>
                    ))}
                  </div> */}
                </>
              )}
            </div>
          </div>
        </Carousel.Item>
      ))}
    </Carousel>
  );
}

export default HeroSection;
