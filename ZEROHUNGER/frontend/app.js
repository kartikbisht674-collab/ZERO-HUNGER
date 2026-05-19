const API_BASE = "http://localhost:8080";

const api = {
  async postJson(url, data) {
    const res = await fetch(`${API_BASE}${url}`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(data),
    });
    const body = await res.json();
    if (!res.ok) throw new Error(body.error || "Request failed");
    return body;
  },

  async postForm(url, formData) {
    const res = await fetch(`${API_BASE}${url}`, {
      method: "POST",
      body: formData,
    });
    const body = await res.json();
    if (!res.ok) throw new Error(body.error || "Request failed");
    return body;
  },

  async get(url) {
    const res = await fetch(`${API_BASE}${url}`);
    const body = await res.json();
    if (!res.ok) throw new Error(body.error || "Request failed");
    return body;
  },
};

function saveUser(user) {
  localStorage.setItem("zhUser", JSON.stringify(user));
}

function getUser() {
  const raw = localStorage.getItem("zhUser");
  return raw ? JSON.parse(raw) : null;
}

function clearUser() {
  localStorage.removeItem("zhUser");
}

function showMessage(id, text, isError = false) {
  const el = document.getElementById(id);
  if (!el) return;
  el.textContent = text;
  el.className = `message ${isError ? "bad" : "good"}`;
}

function setButtonLoading(button, loading, loadingText = "Please wait...") {
  if (!button) return;
  if (loading) {
    button.dataset.originalText = button.textContent;
    button.textContent = loadingText;
    button.disabled = true;
  } else {
    button.textContent = button.dataset.originalText || button.textContent;
    button.disabled = false;
  }
}

function showToast(text, isError = false) {
  const toast = document.createElement("div");
  toast.className = `toast ${isError ? "bad" : "good"}`;
  toast.textContent = text;
  document.body.appendChild(toast);
  setTimeout(() => toast.classList.add("show"), 10);
  setTimeout(() => {
    toast.classList.remove("show");
    setTimeout(() => toast.remove(), 250);
  }, 2200);
}

function logout() {
  clearUser();
  window.location.href = "./index.html";
}
