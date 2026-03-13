import React, { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import "bootstrap/dist/css/bootstrap.min.css";
import "bootstrap/dist/js/bootstrap.bundle.min.js";

const OdopDemographyDetail = () => {
  const { districtName } = useParams();
  const navigate = useNavigate();

  const [row, setRow] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  const BASE_URL = process.env.REACT_APP_API_URL || "";
  const imageBase = process.env.REACT_APP_IMAGE_BASE_URL;
  const RANDOM_FALLBACK_IMAGES = [
    `${imageBase}/images/no-image-available.png`,
  ];

  useEffect(() => {
    if (!districtName) {
      setError("No district name provided");
      setLoading(false);
      return;
    }

    const fetchDetail = async () => {
      setLoading(true);
      try {
        const decodedName = decodeURIComponent(districtName);
        const res = await fetch(
          `${BASE_URL}/mpmart/fetchOdopData/district?district=${encodeURIComponent(decodedName)}`
        );
        if (!res.ok) throw new Error(`HTTP error! status: ${res.status}`);
        const data = await res.json();
        setRow(data.data);
      } catch (e) {
        setError("Failed to load detail data");
        console.error(e);
      } finally {
        setLoading(false);
      }
    };

    fetchDetail();
  }, [districtName, BASE_URL]);

  // Get images helper
  const getImages = (type) => {
    if (!row) return [];

    const imgs = [];
    for (let i = 1; i <= 3; i++) {
      const key = `image${i}${type}`;
      if (row[key]) imgs.push(row[key]);
    }

    const mapped = imgs
      .filter(Boolean)
      .map((img) => (img.startsWith("http") ? img : `${BASE_URL}${img}`));

    if (!mapped.length) {
      const randomImg =
        RANDOM_FALLBACK_IMAGES[
          Math.floor(Math.random() * RANDOM_FALLBACK_IMAGES.length)
        ];
      return [randomImg];
    }
    return mapped;
  };

  const dpiitImages = getImages("Dpiit");
  const mofpiImages = getImages("Mofpi");

  const badgeClass = (type) =>
    type?.toLowerCase() === "farm" ? "badge bg-success" : "badge bg-secondary";

  // Custom ImageSlider component
  const ImageSlider = ({ images }) => {
    const [current, setCurrent] = useState(0);
    const length = images.length;

    if (length === 0) {
      return <p className="text-muted">No images available.</p>;
    }

    const nextSlide = () => {
      setCurrent(current === length - 1 ? 0 : current + 1);
    };

    const prevSlide = () => {
      setCurrent(current === 0 ? length - 1 : current - 1);
    };

    return (
      <div
        style={{
          position: "relative",
          maxWidth: "100%",
          height: "380px",
          borderRadius: "8px",
          overflow: "hidden",
          boxShadow: "0 0 8px rgba(0,0,0,0.1)",
        }}
      >
        {images.map((img, index) => (
          <img
            key={index}
            src={img}
            alt={`slide-${index}`}
            draggable={false}
            onError={(e) => {
              e.target.onerror = null;
              e.target.src = RANDOM_FALLBACK_IMAGES[0];
            }}
            style={{
              width: "100%",
              height: "380px",
              objectFit: "cover",
              borderRadius: "8px",
              position: "absolute",
              top: 0,
              left: 0,
              opacity: index === current ? 1 : 0,
              transition: "opacity 0.5s ease-in-out",
              userSelect: "none",
              pointerEvents: index === current ? "auto" : "none",
            }}
          />
        ))}

        {/* Left arrow */}
        {length > 1 && (
          <button
            onClick={prevSlide}
            style={{
              position: "absolute",
              top: "50%",
              left: "10px",
              transform: "translateY(-50%)",
              backgroundColor: "rgba(0,0,0,0.4)",
              border: "none",
              borderRadius: "50%",
              color: "white",
              fontSize: "24px",
              width: "36px",
              height: "36px",
              cursor: "pointer",
              userSelect: "none",
              outline: "none",
            }}
            aria-label="Previous Slide"
          >
            ‹
          </button>
        )}

        {/* Right arrow */}
        {length > 1 && (
          <button
            onClick={nextSlide}
            style={{
              position: "absolute",
              top: "50%",
              right: "10px",
              transform: "translateY(-50%)",
              backgroundColor: "rgba(0,0,0,0.4)",
              border: "none",
              borderRadius: "50%",
              color: "white",
              fontSize: "24px",
              width: "36px",
              height: "36px",
              cursor: "pointer",
              userSelect: "none",
              outline: "none",
            }}
            aria-label="Next Slide"
          >
            ›
          </button>
        )}

        {/* Dots */}
        {length > 1 && (
          <div
            style={{
              position: "absolute",
              bottom: "10px",
              left: "50%",
              transform: "translateX(-50%)",
              display: "flex",
              gap: "8px",
            }}
          >
            {images.map((_, idx) => (
              <div
                key={idx}
                onClick={() => setCurrent(idx)}
                style={{
                  width: "10px",
                  height: "10px",
                  borderRadius: "50%",
                  backgroundColor:
                    idx === current
                      ? "rgba(255,255,255,0.9)"
                      : "rgba(255,255,255,0.5)",
                  cursor: "pointer",
                }}
              />
            ))}
          </div>
        )}
      </div>
    );
  };

  if (loading) {
    return (
      <div className="container mt-5 text-center">
        <p>Loading...</p>
      </div>
    );
  }

  if (error || !row) {
    return (
      <div className="container mt-5 text-center">
        <h4>{error || "No detail data available"}</h4>
        <button className="btn btn-primary mt-3" onClick={() => navigate(-1)}>
          Go Back
        </button>
      </div>
    );
  }

  return (
    <div className="container mt-5 mb-5">
      <button className="btn btn-secondary mb-4" onClick={() => navigate(-1)}>
        ← Back
      </button>

      <h2
        className="mb-4 text-primary fw-bold text-center"
        style={{ letterSpacing: "0.05em" }}
      >
        {row.demographyNameEng}
      </h2>

      <div className="row g-4">
        {/* DPIIT Section */}
        <div className="col-md-6">
          <div className="card shadow-sm border-0 rounded-lg h-100">
            <div className="card-body d-flex flex-column">
              <h4 className="card-title mb-4 text-secondary fw-semibold">
                Product 1
              </h4>
              <p>
                <strong>Name:</strong>{" "}
                <span className="text-primary fw-semibold">
                  {row.odopClusterDpiit || "-"}
                </span>
              </p>
              {/* <p><strong>Type:</strong> {row.clusterTypeDpiit ? <span className={badgeClass(row.clusterTypeDpiit)}>{row.clusterTypeDpiit}</span> : "-"}</p> */}
              <p
                className="mb-4 text-muted"
                style={{ minHeight: "4.5rem" }}
              >
                {row.descriptionDpiit || "No description available."}
              </p>
              <ImageSlider images={dpiitImages} />
            </div>
          </div>
        </div>

        {/* MOFPI Section */}
        <div className="col-md-6">
          <div className="card shadow-sm border-0 rounded-lg h-100">
            <div className="card-body d-flex flex-column">
              <h4 className="card-title mb-4 text-secondary fw-semibold">
                Product 2
              </h4>
              <p>
                <strong>Name:</strong>{" "}
                <span className="text-primary fw-semibold">
                  {row.odopClusterMofpi || "-"}
                </span>
              </p>
              {/* <p><strong>Type:</strong> {row.clusterTypeMofpi ? <span className={badgeClass(row.clusterTypeMofpi)}>{row.clusterTypeMofpi}</span> : "-"}</p> */}
              <p
                className="mb-4 text-muted"
                style={{ minHeight: "4.5rem" }}
              >
                {row.descriptionMofpi || "No description available."}
              </p>
              <ImageSlider images={mofpiImages} />
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default OdopDemographyDetail;
