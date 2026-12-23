import React from "react";
import { useTranslation } from "react-i18next";
import { getStoreUrl, openStoreLink } from "../utils/marketplaceLinks";

/**
 * Buy links saved on the inventory record. Only links returned by the API are
 * shown; with none, nothing is rendered (no heading, no empty box).
 * variant: "chips" (product card) | "quickview" | "details"
 */
export default function MarketplaceLinks({
  amazon,
  flipkart,
  other,
  variant = "details",
  showHeading = false,
}) {
  const { t } = useTranslation();

  const stores = [
    { key: "amazon", url: getStoreUrl(amazon), mark: "a", title: "Amazon", sub: t("common.buyOnAmazon") },
    { key: "flipkart", url: getStoreUrl(flipkart), mark: "ƒ", title: "Flipkart", sub: t("common.buyOnFlipkart") },
    { key: "other", url: getStoreUrl(other), mark: "+", title: t("common.otherStore"), sub: t("common.buyOnline") },
  ].filter((store) => store.url);

  if (stores.length === 0) return null;

  const open = (e, url) => {
    e.stopPropagation(); // product cards are clickable
    openStoreLink(url);
  };

  if (variant === "chips") {
    return (
      <div className="product-mkt-chips">
        {stores.map((store) => (
          <button
            key={store.key}
            type="button"
            className={`product-mkt-chip ${store.key}`}
            onClick={(e) => open(e, store.url)}
          >
            <span className="product-mkt-chip-mark" aria-hidden="true">
              {store.mark}
            </span>
            {store.title}
          </button>
        ))}
      </div>
    );
  }

  const buttons = (
    <div className={variant === "quickview" ? "pqv-marketplace-row" : "pd-marketplace-row"}>
      {stores.map((store) => (
        <button
          key={store.key}
          type="button"
          className={`pd-mkt-btn pd-mkt-${store.key}`}
          onClick={(e) => open(e, store.url)}
        >
          <span className="pd-mkt-mark" aria-hidden="true">
            {store.mark}
          </span>
          <span className="pd-mkt-copy">
            <span className="pd-mkt-title">{store.title}</span>
            <span className="pd-mkt-sub">{store.sub}</span>
          </span>
          <span className="pd-mkt-arrow" aria-hidden="true">
            ↗
          </span>
        </button>
      ))}
    </div>
  );

  if (!showHeading) return buttons;

  return (
    <div className="pd-marketplace-block">
      <p className="pd-marketplace-label">{t("common.findOnMarketplace")}</p>
      {buttons}
    </div>
  );
}
