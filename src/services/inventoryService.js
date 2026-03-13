// Simple fetch helpers with JSON + credentials
const API_BASE = process.env.REACT_APP_API_URL;// || "http://localhost:8080/aajiveekamart";

async function httpGet(path, { params, signal } = {}) {
  const url = new URL(`${API_BASE}${path}`);
  if (params) Object.keys(params).forEach(k => {
    if (params[k] !== undefined && params[k] !== null && params[k] !== "") {
      url.searchParams.append(k, params[k]);
    }
  });
  const res = await fetch(url.toString(), { credentials: "include", signal });
  if (!res.ok) throw new Error(`GET ${url} failed: ${res.status}`);
  return res.json();
}

async function httpPost(path, body) {
  const url = `${API_BASE}${path}`;
  const res = await fetch(url, {
    method: "POST",
    credentials: "include",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(body || {})
  });
  if (!res.ok) throw new Error(`POST ${url} failed: ${res.status}`);
  return res.json();
}

export { httpGet, httpPost, API_BASE };
