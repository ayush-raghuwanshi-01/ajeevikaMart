// Optional e-commerce links: flipkart field takes only Flipkart, amazon field only Amazon,
// "other" takes any http/https link. Returns an error message, or "" when empty or valid.
const HOSTS = {
  flipkart: /(^|\.)(flipkart\.com|fkrt\.(it|cc|co))$/,
  amazon: /(^|\.)(amazon\.(in|com|co\.in)|amzn\.(in|to|com)|a\.co)$/,
};

const MESSAGES = {
  flipkart: "Only a Flipkart link (flipkart.com) is allowed here",
  amazon:
    "Only an Amazon link (amazon.in / amazon.com / amzn.to) is allowed here",
};

export const getLinkError = (kind, value) => {
  const v = String(value || "").trim();
  if (!v) return "";
  const invalid = "Enter a valid link starting with http:// or https://";
  let url;
  try {
    url = new URL(v);
  } catch (e) {
    return invalid;
  }
  if (url.protocol !== "http:" && url.protocol !== "https:") return invalid;
  if (HOSTS[kind] && !HOSTS[kind].test(url.hostname.toLowerCase())) {
    return MESSAGES[kind];
  }
  return "";
};
