import React, { useEffect, useState, useRef } from "react";
import { MapContainer, GeoJSON } from "react-leaflet";
import "leaflet/dist/leaflet.css";
import { Modal } from "react-bootstrap";

// FIXED MAP COLORS
const FIXED_PALETTE = [
  "#27AE60", "#E67E22", "#2980B9", "#8E44AD",
  "#D81B60", "#FBC02D", "#C0392B", "#00897B",
  "#EF6C00", "#00ACC1", "#6A1B9A", "#B71C1C"
];

const BASE_URL = process.env.REACT_APP_API_URL;
const IMAGE_BASE = process.env.REACT_APP_IMAGE_BASE_URL;

// 🖼️ FALLBACK IMAGES (STATIC)
const FALLBACK_IMAGES = [
  `${IMAGE_BASE}/images/products/Product1.jpg`,
  `${IMAGE_BASE}/images/products/Product2.jpg`,
  `${IMAGE_BASE}/images/products/Product3.jpg`,
  `${IMAGE_BASE}/images/products/Product4.jpg`,
];

// 🔎 If image invalid → return static fallback
const getValidImage = (imagePath) => {
  if (!imagePath || imagePath === "" || imagePath === null) {
    return FALLBACK_IMAGES[Math.floor(Math.random() * FALLBACK_IMAGES.length)];
  }
  return `${BASE_URL}${imagePath}`;
};

export default function MPOdopMap() {
  const [geoData, setGeoData] = useState(null);
  const [districtData, setDistrictData] = useState(null);
  const [showModal, setShowModal] = useState(false);
  const [lightboxImage, setLightboxImage] = useState(null);
  const geoJsonRef = useRef(null);

  useEffect(() => {
    async function loadData() {
      try {
        // Lazy load GeoJSON (52 MB) only when component mounts
        const mpData = await import("../assets/mpGeo.json").then(m => m.default);

        const res = await fetch(`${BASE_URL}/mpmart/fetchOdopData`);
        const apiData = await res.json();

        let colorIndex = 0;

        const updated = mpData.features.map((f) => {
          const name = f.properties?.dist_nm_e?.trim();
          const match = apiData.find(d => d.demographyNameEng?.trim() === name);

          f.properties.odop_product = match?.odopClusterDpiit || "Coming Soon";

          f.properties.fixed_color = FIXED_PALETTE[colorIndex];
          colorIndex = (colorIndex + 1) % FIXED_PALETTE.length;

          return f;
        });

        setGeoData({ ...mpData, features: updated });
      } catch (err) {}
    }
    loadData();
  }, []);

  function style(feature) {
    return {
      fillColor: feature.properties?.fixed_color,
      weight: 1,
      color: "#222",
      opacity: 1,
      fillOpacity: 0.85
    };
  }

async function openModal(name) {
  try {
    setShowModal(true);

    const res = await fetch(
      `${BASE_URL}/mpmart/fetchOdopData/district?district=${name}`
    );

    const response = await res.json();

    console.log("API RESPONSE =", response);

    setDistrictData(response.data);

  } catch (err) {
    alert("⚠ Failed loading district details.");
  }
}

  function onImageClick(url) {
    setLightboxImage(url);
  }

  function closeLightbox() {
    setLightboxImage(null);
  }

 function onEachFeature(feature, layer) {
  const name = feature.properties?.dist_nm_e;
  const product = feature.properties?.odop_product || "Coming Soon";

  // 🔹 Permanent district label
  layer.bindTooltip(name, {
    permanent: true,
    direction: "center",
    className: "district-label",
    opacity: 0.9
  });

  // 🔹 Hover tooltip (optional – product info)
  layer.bindPopup(
    `<b>${name}</b><br/>${product}`,
    { closeButton: false }
  );

  layer.on({
    click: () => openModal(name),
    mouseover: (e) => {
      e.target.setStyle({
        weight: 3,
        color: "#000",
        fillOpacity: 1
      });
      e.target.openPopup();
    },
    mouseout: (e) => {
      geoJsonRef.current.resetStyle(e.target);
      e.target.closePopup();
    }
  });
}


  useEffect(() => {
    if (!geoData) return;
    const layer = geoJsonRef.current;
    if (!layer || !layer._map) return;

    const bounds = layer.getBounds();
    if (bounds.isValid()) layer._map.fitBounds(bounds);
  }, [geoData]);

  return (
    <div>
    <MapContainer
  center={[23.5, 78.5]}
  zoom={5}
  minZoom={5}
  maxZoom={7}
  scrollWheelZoom={false}
  dragging={false}          // 🚫 Disable drag / pan
  doubleClickZoom={false}   // (optional) disable double click zoom
  touchZoom={false}         // (optional) disable pinch zoom
  boxZoom={false}           // (optional)
  keyboard={false}          // (optional)
  style={{ height: "600px", width: "100%" }}
  attributionControl={false}
>
        {geoData && (
          <GeoJSON
            data={geoData}
            style={style}
            onEachFeature={onEachFeature}
            ref={geoJsonRef}
          />
        )}
      </MapContainer>

      {/* District Modal */}
      <Modal show={showModal} onHide={() => setShowModal(false)} size="lg">
        <Modal.Header closeButton>
          <Modal.Title>{districtData?.demographyNameEng || "Loading..."}</Modal.Title>
        </Modal.Header>

        <Modal.Body>
          {districtData ? (
            <>
              <p><b>Product 1:</b> {districtData?.odopClusterDpiit}</p>
             {/* <p><b>Cluster Type DPIIT:</b> {districtData?.clusterTypeDpiit}</p>*/}
              <p><b>Description:</b> {districtData?.descriptionDpiit || "No description available"}</p>

              <div className="d-flex gap-3 my-3">
                <img
                  src={getValidImage(districtData?.image1Dpiit)}
                  width="100"
                  style={{ cursor: "pointer" }}
                  onClick={() => onImageClick(getValidImage(districtData?.image1Dpiit))}
                  onError={(e) => {
      e.target.onerror = null; 
      e.target.src = FALLBACK_IMAGES[Math.floor(Math.random() * FALLBACK_IMAGES.length)];
  }}
                />
                <img
                  src={getValidImage(districtData?.image2Dpiit)}
                  width="100"
                  style={{ cursor: "pointer" }}
                  onClick={() => onImageClick(getValidImage(districtData?.image2Dpiit))}
                  onError={(e) => {
      e.target.onerror = null; 
      e.target.src = FALLBACK_IMAGES[Math.floor(Math.random() * FALLBACK_IMAGES.length)];
  }}
                />
                <img
                  src={getValidImage(districtData?.image3Dpiit)}
                  width="100"
                  style={{ cursor: "pointer" }}
                  onClick={() => onImageClick(getValidImage(districtData?.image3Dpiit))}
                  onError={(e) => {
      e.target.onerror = null; 
      e.target.src = FALLBACK_IMAGES[Math.floor(Math.random() * FALLBACK_IMAGES.length)];
  }}
                />
              </div>

              <hr />

              <p><b>Product 2:</b> {districtData?.odopClusterMofpi}</p>
             {/* <p><b>Cluster Type Mofpi:</b> {districtData?.clusterTypeMofpi}</p> */}
              <p><b>Description:</b> {districtData?.descriptionMofpi || "No description available"}</p>

              <div className="d-flex gap-3 my-3">
                <img
  src={getValidImage(districtData?.image1Mofpi)}
  width="100"
  style={{ cursor: "pointer" }}
  onClick={() => onImageClick(getValidImage(districtData?.image1Mofpi))}
  onError={(e) => {
      e.target.onerror = null; 
      e.target.src = FALLBACK_IMAGES[Math.floor(Math.random() * FALLBACK_IMAGES.length)];
  }}
/>
                <img
                  src={getValidImage(districtData?.image2Mofpi)}
                  width="100"
                  style={{ cursor: "pointer" }}
                  onClick={() => onImageClick(getValidImage(districtData?.image2Mofpi))}
                  onError={(e) => {
      e.target.onerror = null; 
      e.target.src = FALLBACK_IMAGES[Math.floor(Math.random() * FALLBACK_IMAGES.length)];
  }}
                />
                <img
                  src={getValidImage(districtData?.image3Mofpi)}
                  width="100"
                  style={{ cursor: "pointer" }}
                  onClick={() => onImageClick(getValidImage(districtData?.image3Mofpi))}
                  onError={(e) => {
      e.target.onerror = null; 
      e.target.src = FALLBACK_IMAGES[Math.floor(Math.random() * FALLBACK_IMAGES.length)];
  }}
                />
              </div>
            </>
          ) : (
            <p>Loading data...</p>
          )}
        </Modal.Body>
      </Modal>

      {/* Full Image Lightbox */}
      <Modal show={!!lightboxImage} onHide={closeLightbox} size="xl" centered backdrop="static">
        <Modal.Body style={{ padding: 0, backgroundColor: "#000" }}>
          <img
            src={lightboxImage}
            alt="Enlarged"
            style={{ width: "100%", height: "auto", display: "block", margin: "0 auto" }}
            onClick={closeLightbox}
            onError={(e) => {
      e.target.onerror = null; 
      e.target.src = FALLBACK_IMAGES[Math.floor(Math.random() * FALLBACK_IMAGES.length)];
  }}
          />
        </Modal.Body>
      </Modal>
    </div>
  );
}
