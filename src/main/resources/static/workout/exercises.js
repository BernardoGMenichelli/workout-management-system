const authHeader = localStorage.getItem("authHeader");
let lista = [];

async function carregar() {
    verificarLogin();
    try {
        const res = await fetch(`${BASE_URL}/exercises`, { headers: { Authorization: authHeader } });
        const dados = await tratarResposta(res);
        if (dados) {
            lista = dados;
            renderizarTabela();
        }
    } catch (e) {
        mostrarMsg("Erro ao carregar exercícios.", "danger");
    }
}

function renderizarTabela() {
    const tbody = document.getElementById("lista");
    if (!tbody) return;
    tbody.innerHTML = "";
    lista.forEach(e => {
        tbody.innerHTML += `<tr>
            <td>${e.name}</td>
            <td>${e.muscleGroup || '-'}</td>
            <td>${e.description || '-'}</td>
            <td>
                <button class="btn btn-sm btn-warning" onclick="editar('${e.id}')">Editar</button>
                <button class="btn btn-sm btn-danger" onclick="excluir('${e.id}','${e.name}')">Excluir</button>
            </td>
        </tr>`;
    });
}

function abrirModalCadastro() {
    document.getElementById("exerciseId").value = "";
    document.getElementById("name").value = "";
    document.getElementById("muscleGroup").value = "";
    document.getElementById("description").value = "";
    new bootstrap.Modal(document.getElementById("exerciseModal")).show();
}

function editar(id) {
    const ex = lista.find(e => e.id === id);
    if (ex) {
        document.getElementById("exerciseId").value = ex.id;
        document.getElementById("name").value = ex.name;
        document.getElementById("muscleGroup").value = ex.muscleGroup || '';
        document.getElementById("description").value = ex.description || '';
        new bootstrap.Modal(document.getElementById("exerciseModal")).show();
    }
}

async function salvar() {
    const id = document.getElementById("exerciseId").value;
    const data = {
        name: document.getElementById("name").value,
        muscleGroup: document.getElementById("muscleGroup").value,
        description: document.getElementById("description").value
    };
    const method = id ? "PUT" : "POST";
    const url = id ? `${BASE_URL}/exercises/${id}` : `${BASE_URL}/exercises`;

    try {
        const res = await fetch(url, {
            method,
            headers: { "Content-Type": "application/json", Authorization: authHeader },
            body: JSON.stringify(data)
        });
        if (res.status === 401) return logout();
        if (res.ok) {
            bootstrap.Modal.getInstance(document.getElementById("exerciseModal")).hide();
            mostrarMsg("Salvo com sucesso!", "success");
            carregar();
        }
    } catch (e) { mostrarMsg("Erro ao salvar.", "danger"); }
}

async function excluir(id, nome) {
    if (!confirm(`Excluir ${nome}?`)) return;
    try {
        const res = await fetch(`${BASE_URL}/exercises/${id}`, {
            method: "DELETE",
            headers: { Authorization: authHeader }
        });
        if (res.status === 401) return logout();
        if (res.ok) {
            mostrarMsg("Excluído!", "success");
            carregar();
        }
    } catch (e) { mostrarMsg("Erro ao excluir.", "danger"); }
}

carregar();