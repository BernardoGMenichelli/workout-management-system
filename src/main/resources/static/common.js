const BASE_URL = "http://localhost:8080";

function verificarLogin() {
    if (!localStorage.getItem("authHeader")) {
        window.location.replace("/login/login.html");
    }
}

function logout() {
    localStorage.clear();
    window.location.replace("/login/login.html");
}

async function tratarResposta(response) {
    if (response.status === 401) {
        logout();
        return null;
    }
    if (!response.ok) {
        const msg = await response.text();
        throw new Error(msg || "Erro na requisição");
    }
    return response.json();
}

function mostrarMsg(msg, tipo) {
    const div = document.getElementById("msg");
    if (!div) return;
    div.textContent = msg;
    div.className = `alert alert-${tipo}`;
    div.classList.remove("d-none");
    setTimeout(() => div.classList.add("d-none"), 3000);
}