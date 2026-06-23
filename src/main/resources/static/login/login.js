document.getElementById("loginForm").addEventListener("submit", async (e) => {
    e.preventDefault();
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;
    const authHeaderLocal = "Basic " + btoa(`${email}:${password}`);

    try {
        const response = await fetch(`${BASE_URL}/users`, {
            headers: { Authorization: authHeaderLocal }
        });
        if (response.ok) {
            localStorage.setItem("authHeader", authHeaderLocal);
            localStorage.setItem("userEmail", email);
            window.location.href = "/dashboard/dashboard.html";
        } else {
            showError("Credenciais inválidas");
        }
    } catch (error) {
        showError("Servidor indisponível.");
    }
});

function abrirModalCadastro() {
    document.getElementById("cadNome").value = "";
    document.getElementById("cadEmail").value = "";
    document.getElementById("cadSenha").value = "";
    new bootstrap.Modal(document.getElementById('cadastroModal')).show();
}

async function realizarCadastro() {
    const nome = document.getElementById("cadNome").value;
    const email = document.getElementById("cadEmail").value;
    const senha = document.getElementById("cadSenha").value;

    if (!nome || !email || !senha) { alert("Preencha tudo!"); return; }

    try {
        const res = await fetch(`${BASE_URL}/users`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ name: nome, email: email, password: senha })
        });
        if (res.ok) {
            alert("Sucesso! Faça login.");
            bootstrap.Modal.getInstance(document.getElementById('cadastroModal')).hide();
        } else { alert("Erro ao cadastrar."); }
    } catch (e) { alert("Erro de conexão."); }
}

function showError(msg) {
    const alert = document.getElementById("errorAlert");
    alert.textContent = msg;
    alert.classList.remove("d-none");
    setTimeout(() => alert.classList.add("d-none"), 3000);
}