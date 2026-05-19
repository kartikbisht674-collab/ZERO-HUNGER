const api = {
  async postJson(url, data) {
    const res = await fetch(url, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(data),
    });
    const body = await res.json();
    if (!res.ok) throw new Error(body.error || "Request failed");
    return body;
  },

  async postForm(url, formData) {
    const res = await fetch(url, {
      method: "POST",
      body: formData,
    });
    const body = await res.json();
    if (!res.ok) throw new Error(body.error || "Request failed");
    return body;
  },

  async get(url) {
    const res = await fetch(url);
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

function logout() {
  clearUser();
  window.location.href = "/index.html";
}
