const authHeader = localStorage.getItem("authHeader");
let lista = [];
let workouts = [];
let exercises = [];

async function carregarFiltros() {
    try {
        const headers = { Authorization: authHeader };
        const [wData, eData] = await Promise.all([
            fetch(`${BASE_URL}/workouts`, { headers }).then(tratarResposta),
            fetch(`${BASE_URL}/exercises`, { headers }).then(tratarResposta)
        ]);

        if (wData) workouts = wData;
        if (eData) exercises = eData;

        const selW = document.getElementById("workoutId");
        const selE = document.getElementById("exerciseId");

        if (selW) {
            selW.innerHTML = '<option value="">Selecione o Treino</option>';
            workouts.forEach(w => {
                selW.innerHTML += `<option value="${w.id}">${w.name}</option>`;
            });
        }
        if (selE) {
            selE.innerHTML = '<option value="">Selecione o Exercício</option>';
            exercises.forEach(e => {
                selE.innerHTML += `<option value="${e.id}">${e.name}</option>`;
            });
        }
    } catch (e) { console.error("Erro nos filtros:", e); }
}

async function carregar() {
    verificarLogin();
    await carregarFiltros();
    try {
        const res = await fetch(`${BASE_URL}/workout-exercises`, { headers: { Authorization: authHeader } });
        const dados = await tratarResposta(res);
        if (dados) {
            lista = dados;
            console.log("Associações recebidas:", lista); // Log para conferir no F12
            renderizarTabela();
        }
    } catch (e) { mostrarMsg("Erro ao carregar associações.", "danger"); }
}

function renderizarTabela() {
    const tbody = document.getElementById("lista");
    if (!tbody) return;
    tbody.innerHTML = "";

    lista.forEach(assoc => {
        // Lógica Robusta: tenta pegar o nome do objeto ou do campo direto
        const nomeTreino = assoc.workoutName || (assoc.workout ? assoc.workout.name : 'Treino');
        const nomeExercicio = assoc.exerciseName || (assoc.exercise ? assoc.exercise.name : 'Exercício');

        tbody.innerHTML += `<tr>
            <td><strong>${nomeTreino}</strong></td>
            <td>${nomeExercicio}</td>
            <td>${assoc.sets}</td>
            <td>${assoc.reps}</td>
            <td>${assoc.weight || 0}kg</td>
            <td>
                <button class="btn btn-sm btn-outline-danger" onclick="excluir('${assoc.id}')">Remover</button>
            </td>
        </tr>`;
    });
}

async function salvar() {
    const data = {
        workout: { id: document.getElementById("workoutId").value },
        exercise: { id: document.getElementById("exerciseId").value },
        sets: document.getElementById("sets").value,
        reps: document.getElementById("reps").value,
        weight: document.getElementById("weight").value
    };

    if (!data.workout.id || !data.exercise.id) {
        alert("Selecione o treino e o exercício!");
        return;
    }

    try {
        const res = await fetch(`${BASE_URL}/workout-exercises`, {
            method: "POST",
            headers: { "Content-Type": "application/json", Authorization: authHeader },
            body: JSON.stringify(data)
        });
        if (res.status === 401) return logout();
        if (res.ok) {
            bootstrap.Modal.getInstance(document.getElementById("assocModal")).hide();
            mostrarMsg("Associação salva!", "success");
            carregar();
        }
    } catch (e) { mostrarMsg("Erro ao salvar.", "danger"); }
}

async function excluir(id) {
    if (!confirm("Remover este exercício do treino?")) return;
    try {
        const res = await fetch(`${BASE_URL}/workout-exercises/${id}`, {
            method: "DELETE",
            headers: { Authorization: authHeader }
        });
        if (res.status === 401) return logout();
        if (res.ok) {
            mostrarMsg("Removido!", "success");
            carregar();
        }
    } catch (e) { mostrarMsg("Erro ao remover.", "danger"); }
}

carregar();