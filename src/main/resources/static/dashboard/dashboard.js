const authHeader = localStorage.getItem("authHeader");

async function load() {
    verificarLogin();
    try {
        const headers = { Authorization: authHeader };

        // Buscando dados
        const [u, e, w, we] = await Promise.all([
            fetch(`${BASE_URL}/users`, { headers }).then(tratarResposta),
            fetch(`${BASE_URL}/exercises`, { headers }).then(tratarResposta),
            fetch(`${BASE_URL}/workouts`, { headers }).then(tratarResposta),
            fetch(`${BASE_URL}/workout-exercises`, { headers }).then(tratarResposta)
        ]);

        if (!u || !e || !w || !we) return;

        // Atualizando contadores
        document.getElementById("usersCount").innerText = u.length;
        document.getElementById("exercisesCount").innerText = e.length;
        document.getElementById("workoutsCount").innerText = w.length;
        document.getElementById("associationsCount").innerText = we.length;

        // Gráfico de Grupos Musculares
        const groups = {};
        e.forEach(ex => {
            const g = ex.muscleGroup || "Outros";
            groups[g] = (groups[g] || 0) + 1;
        });

        new Chart(document.getElementById("muscleChart"), {
            type: 'bar',
            data: {
                labels: Object.keys(groups),
                datasets: [{
                    label: 'Exercícios por Grupo',
                    data: Object.values(groups),
                    backgroundColor: '#007bff'
                }]
            },
            options: { responsive: true, plugins: { legend: { display: false } } }
        });

        // Gráfico de Top Exercícios (mais usados em treinos)
        const counts = {};
        we.forEach(assoc => {
            const nome = assoc.exerciseName || "Exercício";
            counts[nome] = (counts[nome] || 0) + 1;
        });
        const sorted = Object.entries(counts).sort((a, b) => b[1] - a[1]).slice(0, 5);

        new Chart(document.getElementById("topChart"), {
            type: 'pie',
            data: {
                labels: sorted.map(s => s[0]),
                datasets: [{
                    data: sorted.map(s => s[1]),
                    backgroundColor: ['#007bff', '#1a1a1b', '#65676b', '#dbdbdb', '#f4f7f9']
                }]
            },
            options: { responsive: true }
        });

    } catch (err) {
        console.error("Erro ao carregar dashboard:", err);
    }
}

load();