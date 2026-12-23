
/** The saved link from the API, or "" when it is null, blank or not http/https */
export function getStoreUrl(link) {
  const v = String(link || "").trim();
  return /^https?:\/\/\S+$/i.test(v) ? v : "";
}

export function openStoreLink(url) {
  if (!url) return;
  window.open(url, "_blank", "noopener,noreferrer");
}
