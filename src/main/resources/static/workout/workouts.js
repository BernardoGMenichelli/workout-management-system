const authHeader = localStorage.getItem("authHeader");
let lista = [];
let users = [];

async function carregarUsuarios() {
    try {
        const res = await fetch(`${BASE_URL}/users`, { headers: { Authorization: authHeader } });
        const dados = await tratarResposta(res);
        if (dados) {
            users = dados;
            const select = document.getElementById("userId");
            if (select) {
                select.innerHTML = '<option value="">Selecione o Usuário</option>';
                users.forEach(u => {
                    select.innerHTML += `<option value="${u.id}">${u.name}</option>`;
                });
            }
        }
    } catch (e) {
        console.error("Erro ao carregar usuários:", e);
    }
}

async function carregar() {
    verificarLogin();
    await carregarUsuarios();
    try {
        const res = await fetch(`${BASE_URL}/workouts`, { headers: { Authorization: authHeader } });
        const dados = await tratarResposta(res);
        if (dados) {
            lista = dados;
            renderizarTabela();
        }
    } catch (e) {
        mostrarMsg("Erro ao carregar treinos.", "danger");
    }
}

function renderizarTabela() {
    const tbody = document.getElementById("lista");
    if (!tbody) return;
    tbody.innerHTML = "";

    lista.forEach(w => {
        // Agora acessamos w.user.name diretamente, pois o Backend enviará o objeto
        const nomeUsuario = w.user ? w.user.name : 'Sem usuário';
        const dataCriacao = w.createdAt ? new Date(w.createdAt).toLocaleDateString() : '-';

        tbody.innerHTML += `<tr>
            <td>${w.name}</td>
            <td>${w.goal || '-'}</td>
            <td>${dataCriacao}</td>
            <td>${nomeUsuario}</td>
            <td>
                <button class="btn btn-sm btn-warning" onclick="editar('${w.id}')">Editar</button>
                <button class="btn btn-sm btn-danger" onclick="excluir('${w.id}','${w.name}')">Excluir</button>
            </td>
        </tr>`;
    });
}

function abrirModalCadastro() {
    document.getElementById("workoutId").value = "";
    document.getElementById("name").value = "";
    document.getElementById("goal").value = "";
    document.getElementById("userId").value = "";
    new bootstrap.Modal(document.getElementById("workoutModal")).show();
}

function editar(id) {
    const w = lista.find(w => w.id === id);
    if (w) {
        document.getElementById("workoutId").value = w.id;
        document.getElementById("name").value = w.name;
        document.getElementById("goal").value = w.goal || '';
        document.getElementById("userId").value = w.user?.id || '';
        new bootstrap.Modal(document.getElementById("workoutModal")).show();
    }
}

async function salvar() {
    const id = document.getElementById("workoutId").value;
    const data = {
        name: document.getElementById("name").value,
        goal: document.getElementById("goal").value,
        user: { id: document.getElementById("userId").value } // Formato correto para o Spring
    };

    const method = id ? "PUT" : "POST";
    const url = id ? `${BASE_URL}/workouts/${id}` : `${BASE_URL}/workouts`;

    try {
        const res = await fetch(url, {
            method,
            headers: { "Content-Type": "application/json", Authorization: authHeader },
            body: JSON.stringify(data)
        });
        if (res.status === 401) return logout();
        if (res.ok) {
            bootstrap.Modal.getInstance(document.getElementById("workoutModal")).hide();
            mostrarMsg("Treino salvo!", "success");
            carregar();
        }
    } catch (e) {
        mostrarMsg("Erro ao salvar treino.", "danger");
    }
}

async function excluir(id, nome) {
    if (!confirm(`Excluir o treino ${nome}?`)) return;
    try {
        const res = await fetch(`${BASE_URL}/workouts/${id}`, {
            method: "DELETE",
            headers: { Authorization: authHeader }
        });
        if (res.status === 401) return logout();
        if (res.ok) {
            mostrarMsg("Treino removido!", "success");
            carregar();
        }
    } catch (e) {
        mostrarMsg("Erro ao excluir.", "danger");
    }
}

carregar();