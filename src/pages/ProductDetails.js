import { useState, useEffect } from "react";
import {
  Container,
  Row,
  Col,
  Card,
  Button,
  Badge,
  Tabs,
  Tab,
  Breadcrumb,
  Image,
  Toast,
} from "react-bootstrap";
import { FaStar, FaStarHalfAlt, FaRegStar, FaShoppingCart } from "react-icons/fa";
import { toast } from "react-toastify";
import axios from "axios";


import { useDispatch } from "react-redux";
import { useParams, useNavigate, Link } from "react-router-dom";
import Swal from "sweetalert2";

import { addToCart,clearCart } from "../store/cartSlice"; // use your slice

import { useTranslation } from "react-i18next";

import { getProductByPmsId, getProductMasterById } from "../services/shgProductService";
import api from "../services/api";

const IMAGE_BASE_URL = process.env.REACT_APP_API_BASE_URL || "";
const DEFAULT_IMG = `${process.env.REACT_APP_IMAGE_BASE_URL}/images/no-image-available.png`;
const STATIC_REVIEWS = [
  {
    id: 1,
    userName: "Ramesh Kumar",
    rating: 5,
    review: "Excellent quality! Authentic handmade product. Totally worth the price.",
    images: [
      `/images/banner-img-1.png`,
      `/images/banner-img-1.png`,
    ],
    createdAt: "2024-12-10",
  },
  {
    id: 2,
    userName: "Sunita Verma",
    rating: 4,
    review: "Very nice craftsmanship. Packaging was good and delivery was fast.",
    images: [],
    createdAt: "2024-11-25",
  },
  {
    id: 3,
    userName: "Amit Patel",
    rating: 4.5,
    review: "Looks exactly like the photos. Supporting SHG artisans feels great!",
    images: [
      `/images/banner-img-1.png`,
    ],
    createdAt: "2024-10-18",
  },
];

function ProductDetails() {
  const { productId } = useParams();
  const [product, setProduct] = useState(null);
  const [selectedImage, setSelectedImage] = useState("");
  const dispatch = useDispatch();
  const [reviews, setReviews] = useState(STATIC_REVIEWS);
  const [avgRating, setAvgRating] = useState(0);
  const { t, i18n } = useTranslation();
  const lang = i18n.language;

  const navigate = useNavigate();
  useEffect(() => {
    if (product?.productMasterId) {
      fetchReviews();
    }
  }, [product?.productMasterId]);
 const fetchReviews = async () => {
  try {
    const res = await axios.get(
      `${API_BASE_URL}/feedback/product/review/${product.productMasterId}`
    );

    const { avgRating, totalReviews, reviews } = res.data || {};

    // Normalize reviews for UI
    const normalizedReviews = (reviews || []).map(r => ({
      id: r.id,
      userName: r.userName || "Verified Buyer",
      rating: r.rating || 0,
      review: r.description || "",     // 🔥 FIX
      images: r.images1 || [],          // 🔥 FIX
      createdAt: r.createdAt
    }));

    setReviews(normalizedReviews);
    setAvgRating(avgRating?.toFixed(1) || "0.0");

  } catch (err) {
    console.error("Review API failed", err);
    setReviews([]);
    setAvgRating("0.0");
  }
};




  useEffect(() => {
    fetchProductDetails();
  }, [productId]);

  const IMAGE_BASE_URL = process.env.REACT_APP_API_BASE_URL || "";
  const API_BASE_URL = process.env.REACT_APP_API_BASE_URL || "";

  const fetchProductDetails = async () => {
    try {
      // 🔹 STEP 1: Inventory detail (Response-2)
      const res1 = await getProductByPmsId(productId);
      const inventory = res1.data.content
        ? res1.data.content[0]
        : res1.data;


      const images = [
        inventory.imageUrl1,
        inventory.imageUrl2,
        inventory.imageUrl3,
        inventory.imageUrl4,
        inventory.imageUrl5,
      ]
        .filter(Boolean)
        .map(img => IMAGE_BASE_URL + img);

      setSelectedImage(images[0] || "");

      // 🔹 STEP 2: Product master
      const res2 = await getProductMasterById(inventory.productMasterId);
      const master = res2.data;

      setProduct({
        inventoryId: inventory.id,
        productMasterId: inventory.productMasterId,

        product_name: master.productName,
        product_name_hindi: master.hindiName,
        category_name: master.categoryName,

        salePrice: inventory.salePrice,
        mrpWithGst: inventory.mrpWithGst,
        hasDiscount: inventory.hasDiscount,

         discountAmount: inventory.discountAmount, 
  discountPercent: inventory.discountPercent,
        quantityAvailable: inventory.quantityAvailable,

        images,
        description: master.metaDescription,
        specifications: master.specifications || null,

        rating: inventory.avgRating || 0,
  totalReviews: inventory.totalReviews || 0,
      });
    } catch (err) {
      console.error("Product fetch failed", err);
    }
  };

  const renderStars = (rating = 0) => {
    const stars = [];
    for (let i = 1; i <= 5; i++) {
      if (rating >= i) stars.push(<FaStar key={i} color="#ff9800" />);
      else if (rating >= i - 0.5) stars.push(<FaStarHalfAlt key={i} color="#ff9800" />);
      else stars.push(<FaRegStar key={i} color="#ff9800" />);
    }
    return stars;
  };

  if (!product) {
    return (
      <div className="text-center mt-5">
        <div className="spinner-border text-primary"></div>
        <p className="mt-3">Loading product details...</p>
      </div>
    );
  }
  const handleAddToCartClick = (e) => {
    e.stopPropagation();
    addToCartHandler();
  };


 const handleBuyNowClick = (e) => {
  e.stopPropagation();

  const buyNowItem = {
    id: product.inventoryId, // must match slice id
    name:
      lang === "hi" && product.product_name_hindi
        ? product.product_name_hindi
        : product.product_name,

    price: product.salePrice,
    image: product.images?.[0] || "",
    quantity: 1,

    cartId: null, // because it is not in backend cart

    // GST default
    cgst: 0,
    sgst: 0,
    igst: 0,
    gstCgstAmount: 0,
    gstSgstAmount: 0,
    gstIgstAmount: 0,
    gstTotalAmount: 0,

    availableQty: product.quantityAvailable,
  };

  navigate("/cart?buyNow=true", {
    state: { buyNowItem },
  });
};


const addToCartHandler = async (redirectTo = null) => {
  if (!product) return;

  const cartItem = {
    inventoryId: product.inventoryId,
    productName:
      lang === "hi" && product.product_name_hindi
        ? product.product_name_hindi
        : product.product_name,
    category: product.category_name,
    unitPrice: product.salePrice,
    imageUrl: product.images?.[0] || "",
    quantity: 1,
  };

  const isLoggedIn = !!localStorage.getItem("user");

  // 🔹 GUEST USER
  if (!isLoggedIn) {
    dispatch(addToCart(cartItem));

   if (redirectTo === "payment") {
  dispatch(clearCart()); // optional but recommended
  dispatch(addToCart(cartItem));
  navigate("/cart?buyNow=true");
  return;
} else {
      Swal.fire({
        icon: "success",
        title: "Added to Cart",
        text: "Product added successfully!",
        confirmButtonColor: "#ff1493",
      }).then(() => navigate(-1));
    }
    return;
  }

  // 🔹 LOGGED-IN USER
  try {
    const res = await api.post(`${API_BASE_URL}/mpmart/addToCart`, {
      inventoryId: product.inventoryId,
      quantity: 1,
    });

    const { status, message, data } = res.data;

    if (status) {
      dispatch(addToCart(data));

      if (redirectTo === "payment") {
  dispatch(clearCart()); // optional but recommended
  dispatch(addToCart(cartItem));
  navigate("/cart?buyNow=true");
  return;
} else {
        Swal.fire({
          icon: "success",
          title: "Added to Cart",
          text: message,
          confirmButtonColor: "#ff1493",
        }).then(() => navigate(-1));
      }
    } else {
      toast.error(message || "Unable to add item.");
    }
  } catch (err) {
    // 🔹 Offline fallback
    dispatch(addToCart(cartItem));

   if (redirectTo === "payment") {
  dispatch(clearCart()); // optional but recommended
  dispatch(addToCart(cartItem));
  navigate("/cart?buyNow=true");
  return;
} else {
      toast.info("🛒 Added to cart (Offline)");
    }
  }
};







  return (
    <div style={{ backgroundColor: "#fffdfb", minHeight: "100vh" }}>
      <div
        style={{
          backgroundSize: "cover",
          backgroundPosition: "center",
          padding: "25px 0",
          color: "#fff",
        }}
      >
        <Container>
          <Breadcrumb className="mb-3">
            <Breadcrumb.Item linkAs={Link} linkProps={{ to: "/" }}>{t("common.home")}</Breadcrumb.Item>
            <Breadcrumb.Item active>{product.category_name}</Breadcrumb.Item>
            <Breadcrumb.Item active>
              {lang === "hi" && product.product_name_hindi
                ? product.product_name_hindi
                : product.product_name}
            </Breadcrumb.Item>
          </Breadcrumb>
        </Container>
      </div>

      <Container className="my-5">
        <Row>
          <Col md={6}>
            <Card className="shadow-sm border-0 mb-3">
              <Image
                src={selectedImage}
                onError={(e) => {
                  e.target.onerror = null; // prevent infinite loop
                  e.target.src = DEFAULT_IMG;
                }}
                fluid
                style={{ maxHeight: "420px", objectFit: "contain", borderRadius: "12px" }}
              />
            </Card>
            <div className="d-flex gap-2 flex-wrap">
              {product.images.map((img, i) => (
                <Image
                  key={i}
                  src={img}
                  thumbnail
                  onClick={() => setSelectedImage(img)}
                  onError={(e) => {
                    e.target.onerror = null; // prevent infinite loop
                    e.target.src = DEFAULT_IMG;
                  }}
                  style={{
                    width: "90px",
                    height: "90px",
                    cursor: "pointer",
                    border: selectedImage === img ? "3px solid #ff1493" : "1px solid #ddd",
                    borderRadius: "10px",
                    objectFit: "cover",
                  }}
                />
              ))}
            </div>
          </Col>

          <Col md={6}>
            <h2 className="fw-bold text-dark">
              {lang === "hi" && product.product_name_hindi
                ? product.product_name_hindi
                : product.product_name}
            </h2>

            <div className="d-flex align-items-center mb-2">
  {renderStars(product.rating || 0)}
  <span className="ms-2 text-muted">
    {(product.rating || 0).toFixed(1)} ({product.totalReviews || 0} reviews)
  </span>
</div>


            <Badge bg="success" className="mb-3">
              {product.category_name}
            </Badge>

            {/* <h3 className="text-danger">₹{product.salePrice}</h3>
            <small className="text-muted">Inclusive of all taxes</small> */}
          <div className="mb-2">
  {product.hasDiscount ? (
    <>
      <div>
        <span
          className="text-muted me-2"
          style={{ textDecoration: "line-through", fontSize: "1rem" }}
        >
          ₹{product.mrpWithGst}
        </span>

        <span
          className="text-danger fw-bold"
          style={{ fontSize: "1.6rem" }}
        >
          ₹{product.salePrice}
        </span>

        {product.discountPercent > 0 && (
          <Badge bg="success" className="ms-2">
            {product.discountPercent}% OFF
          </Badge>
        )}
      </div>

      {product.discountAmount > 0 && (
        <small className="text-success fw-semibold">
          You save ₹{product.discountAmount}
        </small>
      )}
    </>
  ) : (
    <span
      className="text-danger fw-bold"
      style={{ fontSize: "1.6rem" }}
    >
      ₹{product.salePrice}
    </span>
  )}
</div>

<small className="text-muted">Inclusive of all taxes</small>



            <p className="mt-3 text-dark">{product.description}</p>

           <div className="d-flex gap-3 mb-4">
  <Button
    variant="primary"
    className="d-flex align-items-center gap-2"
    onClick={handleAddToCartClick}
  >
    <FaShoppingCart /> {t("common.addToCart")}
  </Button>

  <Button
    variant="danger"
    className="fw-semibold px-4"
    onClick={handleBuyNowClick}
  >
    {t("common.buyNow") || "Buy Now"}
  </Button>
</div>


            <p>
              <strong className="text-dark">{t("common.availability")}</strong>{" "}
              {product.quantityAvailable > 0 ? (
                <span className="text-success">{t("common.inStock")}</span>
              ) : (
                <span className="text-danger">{t("common.outOfStock")}</span>
              )}
            </p>
          </Col>
        </Row>

        <Row className="mt-5">
          <Col>
            <Tabs defaultActiveKey="description" className="mb-3">
              <Tab className="text-dark" eventKey="description" title={t("common.description")}>
                <p>{product.description || "No description available."}</p>
              </Tab>
              <Tab className="text-dark" eventKey="specs" title={t("common.specifications")}>
                {product.specifications ? (
                  <ul>
                    {Object.entries(product.specifications).map(([key, value]) => (
                      <li key={key}>
                        <strong>{key.charAt(0).toUpperCase() + key.slice(1)}:</strong>{" "}
                        {value}
                      </li>
                    ))}
                  </ul>
                ) : (
                  <p>No specifications available.</p>
                )}
              </Tab>
              <Tab eventKey="reviews" title={t("common.review")}>
                <Card className="p-3 shadow-sm border-0 rounded-4">

                  {/* RATING SUMMARY */}
                  <div className="d-flex align-items-center mb-3">
  <h3 className="fw-bold mb-0 me-2">{avgRating}</h3>
  <div>
    {renderStars(avgRating)}
    <div className="text-muted small">
     {product.totalReviews || 0} reviews

    </div>
  </div>
</div>

                  <hr />

                  {/* REVIEWS LIST */}
                  {reviews.length === 0 ? (
                    <p className="text-muted">
                      No reviews yet. Be the first to review this product!
                    </p>
                  ) : (
                    reviews.map((review, index) => (
                      <Card
                        key={index}
                        className="mb-3 p-3 border rounded-4"
                      >
                        <div className="d-flex justify-content-between align-items-center mb-1">
                          <strong>{review.userName || "Verified Buyer"}</strong>
                          <small className="text-muted">
                            {new Date(review.createdAt).toLocaleDateString("en-IN", {
  day: "2-digit",
  month: "short",
  year: "numeric",
})}
                          </small>
                        </div>

                        {/* STAR RATING */}
                        <div className="mb-2">
                          {renderStars(review.rating)}
                        </div>

                   <p className="mb-2">{review.review}</p>

{review.images?.length > 0 && (
  <div className="d-flex gap-2 flex-wrap mt-2">
    {review.images.map((img, i) => (
      <Image
        key={i}
        src={`${IMAGE_BASE_URL}${img}`}
        thumbnail
        onError={(e) => (e.target.src = DEFAULT_IMG)}
        style={{
          width: 80,
          height: 80,
          objectFit: "cover",
          borderRadius: 8,
        }}
      />
    ))}
  </div>
)}
                      </Card>
                    ))
                  )}
                </Card>
              </Tab>

            </Tabs>
          </Col>
        </Row>
      </Container>
    </div>
  );
}

export default ProductDetails;