import React, { useEffect, useMemo, useState } from "react";
import { useNavigate } from "react-router-dom";

const imageBase = process.env.REACT_APP_IMAGE_BASE_URL;

const FALLBACK_IMAGES = [
  `${imageBase}/images/no-image-available.png`,
];

const DEFAULT_PAGE_SIZE = 10;

const OdopDemography = () => {
  const [data, setData] = useState([]);
  const [search, setSearch] = useState("");
  const [sortOrder, setSortOrder] = useState("asc");
  const [currentPage, setCurrentPage] = useState(1);
  const [pageSize, setPageSize] = useState(DEFAULT_PAGE_SIZE);
  const [loading, setLoading] = useState(false);

  const BASE_URL = process.env.REACT_APP_API_URL;
  const navigate = useNavigate();

  useEffect(() => {
    fetchData();
  }, []);

  const fetchData = async () => {
    try {
      setLoading(true);
      const res = await fetch(`${BASE_URL}/mpmart/fetchOdopData`);
      const json = await res.json();
      setData(json || []);
    } catch (e) {
      console.error("Failed to load ODOP data", e);
    } finally {
      setLoading(false);
    }
  };

  const getImages = (row, type) => {
    const imgs = [];
    for (let i = 1; i <= 3; i++) {
      const key = `image${i}${type}`;
      if (row[key]) imgs.push(row[key]);
    }
    return imgs.map((img) =>
      img.startsWith("http") ? img : `${BASE_URL}${img}`
    );
  };

  const getRandomFallback = () =>
    FALLBACK_IMAGES[Math.floor(Math.random() * FALLBACK_IMAGES.length)];

  /* SEARCH */
  const filteredData = useMemo(() => {
    return data.filter((d) =>
      (d.demographyNameEng + d.odopClusterDpiit + d.odopClusterMofpi)
        ?.toLowerCase()
        .includes(search.toLowerCase())
    );
  }, [data, search]);

  /* SORT */
  const sortedData = useMemo(() => {
    return [...filteredData].sort((a, b) => {
      const v1 = (a.demographyNameEng || "").toLowerCase();
      const v2 = (b.demographyNameEng || "").toLowerCase();
      return sortOrder === "asc" ? v1.localeCompare(v2) : v2.localeCompare(v1);
    });
  }, [filteredData, sortOrder]);

  /* PAGINATION LOGIC (with ALL) */
const totalPages = Math.ceil(
  sortedData.length / DEFAULT_PAGE_SIZE
);


  const pageData =
  pageSize === "ALL"
    ? sortedData
    : sortedData.slice(
        (currentPage - 1) * DEFAULT_PAGE_SIZE,
        currentPage * DEFAULT_PAGE_SIZE
      );


  const toggleDistrictSort = () =>
    setSortOrder((prev) => (prev === "asc" ? "desc" : "asc"));

  const openDetailPage = (row) => {
    navigate(`/odop-detail/${encodeURIComponent(row.demographyNameEng)}`, {
      state: { detailData: row },
    });
  };

  return (
    <div className="container-fluid mt-4">
      <h3 className="mb-4 text-center fw-bold">ONE DISTRICT ONE PRODUCT</h3>

      {/* Search + Sort */}
      <div className="row mb-4 justify-content-center">
        <div className="col-md-5">
          <input
            type="search"
            className="form-control form-control-lg"
            placeholder="Search district or cluster..."
            onChange={(e) => {
              setSearch(e.target.value);
              setCurrentPage(1);
            }}
          />
        </div>

        <div className="col-md-3 mt-3 mt-md-0 text-center">
          <button
            className="btn btn-outline-dark px-4"
            onClick={toggleDistrictSort}
          >
            Sort District {sortOrder === "asc" ? "▲" : "▼"}
          </button>
        </div>
      </div>

      {/* Cards */}
      <div className="d-flex flex-wrap odop-card-wrapper">
        {!loading &&
          pageData.map((row, i) => {
            const previewImg =
              getImages(row, "Dpiit")[0] ||
              getImages(row, "Mofpi")[0] ||
              getRandomFallback();

            return (
              <div
                key={i}
                className="odop-card"
                onClick={() => openDetailPage(row)}
              >
                <div className="odop-img-wrapper">
                  <img
                    src={previewImg}
                    alt={row.demographyNameEng}
                    onError={(e) => {
                      e.target.onerror = null;
                      e.target.src = getRandomFallback();
                    }}
                  />
                </div>

                <div className="odop-card-body">
                  <h6>
                    {row.demographyNameEng}
                    {row.odopClusterDpiit && ` - ${row.odopClusterDpiit}`}
                  </h6>
                  <small>View ODOP Details →</small>
                </div>
              </div>
            );
          })}
      </div>

      {/* Pagination with ALL */}
      {sortedData.length > 0 && (
       <nav className="mt-4">
  <ul className="pagination justify-content-center flex-wrap">

    {/* Page Numbers (ALWAYS visible) */}
    {[...Array(totalPages)].map((_, i) => (
      <li
        key={i}
        className={`page-item ${
          currentPage === i + 1 && pageSize !== "ALL" ? "active" : ""
        }`}
      >
        <button
          className="page-link"
          onClick={() => {
            setPageSize(DEFAULT_PAGE_SIZE); // back to normal
            setCurrentPage(i + 1);
          }}
        >
          {i + 1}
        </button>
      </li>
    ))}

    {/* ALL button */}
    <li className={`page-item ${pageSize === "ALL" ? "active" : ""}`}>
      <button
        className="page-link fw-bold"
        onClick={() => {
          setPageSize("ALL");
          setCurrentPage(1);
        }}
      >
        All
      </button>
    </li>

  </ul>
</nav>

      )}

      {/* STYLES */}
      <style>{`
        .odop-card-wrapper { gap: 1.5rem; }

        .odop-card {
          flex: 0 0 calc(20% - 1.5rem);
          max-width: calc(20% - 1.5rem);
          cursor: pointer;
          border-radius: 16px;
          overflow: hidden;
          background: #fff;
          min-height: 310px;
          box-shadow: 0 8px 20px rgba(0,0,0,0.08);
          transition: all 0.3s ease;
          display: flex;
          flex-direction: column;
        }

        .odop-card:hover {
          transform: translateY(-6px);
          box-shadow: 0 14px 30px rgba(0,0,0,0.18);
        }

        .odop-img-wrapper {
          height: 190px;
          background: #f1f1f1;
        }

        .odop-img-wrapper img {
          width: 100%;
          height: 100%;
          object-fit: cover;
        }

        .odop-card-body {
          padding: 12px;
          text-align: center;
          flex-grow: 1;
          display: flex;
          flex-direction: column;
          justify-content: center;
        }

        .odop-card-body h6 {
          font-weight: 600;
          color: #0d6efd;
          margin-bottom: 4px;
        }

        .odop-card-body small {
          color: #6c757d;
        }

        @media (max-width: 1200px) {
          .odop-card { flex: 0 0 calc(25% - 1.5rem); max-width: calc(25% - 1.5rem); }
        }
        @media (max-width: 992px) {
          .odop-card { flex: 0 0 calc(33.33% - 1.5rem); max-width: calc(33.33% - 1.5rem); }
        }
        @media (max-width: 768px) {
          .odop-card { flex: 0 0 calc(50% - 1rem); max-width: calc(50% - 1rem); }
        }
        @media (max-width: 576px) {
          .odop-card { flex: 0 0 100%; max-width: 100%; }
        }
      `}</style>
    </div>
  );
};

export default OdopDemography;
