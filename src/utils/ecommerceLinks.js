export const MAX_LINK_LENGTH = 64;

const PREFIX = {
  amazon: "https://www.amazon",
  flipkart: "https://www.flipkart",
};
const NAME = { amazon: "Amazon", flipkart: "Flipkart", other: "Other store" };
const BLOCKED_IN_OTHER =
  /(^|\.)(amazon\.[a-z.]+|amzn\.[a-z]+|a\.co|flipkart\.com|fkrt\.[a-z]+)$/;

export const getLinkError = (kind, value) => {
  const v = String(value || "").trim();
  if (!v) return "";
  if (v.length > MAX_LINK_LENGTH) {
    return `${NAME[kind]} link can be at most ${MAX_LINK_LENGTH} characters. Please use a shorter link`;
  }
  let url = null;
  try {
    url = new URL(v);
  } catch (e) {
    url = null;
  }
  if (/\s/.test(v) || !url || url.username || !url.hostname.includes(".")) {
    return `Enter a valid ${NAME[kind]} link`;
  }
  if (PREFIX[kind]) {
    return v.startsWith(PREFIX[kind]) && v.length > PREFIX[kind].length
      ? ""
      : `${NAME[kind]} link must start with ${PREFIX[kind]}`;
  }
  if (!v.startsWith("https://"))
    return "Other store link must start with https://";
  if (BLOCKED_IN_OTHER.test(url.hostname.replace(/\.$/, ""))) {
    return "Amazon and Flipkart links go in their own fields";
  }
  return "";
};
