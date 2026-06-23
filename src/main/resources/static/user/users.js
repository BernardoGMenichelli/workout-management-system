const authHeader = localStorage.getItem("authHeader");
let lista = [];

async function carregar() {
    verificarLogin();
    try {
        const res = await fetch(`${BASE_URL}/users`, { headers: { Authorization: authHeader } });
        const dados = await tratarResposta(res);
        if (dados) {
            lista = dados;
            renderizarTabela();
        }
    } catch (e) { mostrarMsg("Erro ao carregar usuários.", "danger"); }
}

function renderizarTabela() {
    const tbody = document.getElementById("lista");
    if (!tbody) return;
    tbody.innerHTML = "";
    lista.forEach(u => {
        tbody.innerHTML += `<tr><td>${u.name}</td><td>${u.email}</td></tr>`;
    });
}

carregar();