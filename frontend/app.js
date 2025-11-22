document.addEventListener('DOMContentLoaded', () => {
    // Referencias DOM
    const formNinja = document.getElementById('form-ninja');
    const formMision = document.getElementById('form-mision');
    const btnReporte = document.getElementById('btn-reporte');
    const btnCargarMisiones = document.getElementById('btn-cargar-misiones');
    const outputLog = document.getElementById('output-log');
    const outputReporte = document.getElementById('output-reporte');
    const misionListOutput = document.getElementById('mision-list-output');

    // --- 1. Registrar Ninja ---
    formNinja.addEventListener('submit', async (e) => {
        e.preventDefault();
        const jutsusArray = document.getElementById('ninja-jutsus').value.split(',').map(s => s.trim()).filter(s => s);
        const ninjaData = {
            nombre: document.getElementById('ninja-nombre').value,
            rango: document.getElementById('ninja-rango').value,
            nombreAldea: document.getElementById('ninja-aldea').value,
            ataque: parseInt(document.getElementById('ninja-ataque').value),
            defensa: parseInt(document.getElementById('ninja-defensa').value),
            nombresJutsu: jutsusArray
        };
        await enviarDatos('/api/ninjas', ninjaData, 'Ninja Registrado');
    });

    // --- 2. Registrar Misión ---
    formMision.addEventListener('submit', async (e) => {
        e.preventDefault();
        const misionData = {
            titulo: document.getElementById('mision-titulo').value,
            descripcion: "Misión registrada desde el frontend.",
            rango: document.getElementById('mision-rango').value,
            recompensa: parseFloat(document.getElementById('mision-recompensa').value),
            rangoRequerido: document.getElementById('mision-rango-req').value
        };
        await enviarDatos('/api/misiones', misionData, 'Misión Registrada');
    });

    // --- 3. Generar Reporte ---
    btnReporte.addEventListener('click', async () => {
        outputReporte.textContent = 'Cargando reporte...';
        try {
            const res = await fetch('/api/reporte/txt');
            if (!res.ok) throw new Error(`Error ${res.status}: No se pudo conectar con el servicio de reportes.`);
            const texto = await res.text();
            outputReporte.textContent = texto;
            log('Reporte generado exitosamente.');
        } catch (err) {
            log('Error Reporte:', err.message);
            outputReporte.textContent = 'Error: Verifica que asignacion-service esté corriendo y que nginx.conf tenga la ruta correcta.';
        }
    });

    // --- 4. Cargar Misiones y Calcular Ninjas (Lógica Frontend) ---
    btnCargarMisiones.addEventListener('click', async () => {
        misionListOutput.innerHTML = 'Cargando datos...';
        try {
            // A. Pedimos las misiones Y los ninjas por separado (Microservicios)
            const [resMisiones, resNinjas] = await Promise.all([
                fetch('/api/misiones'),
                fetch('/api/ninjas')
            ]);

            if (!resMisiones.ok || !resNinjas.ok) throw new Error('Error al cargar datos de la API');
            
            const misiones = await resMisiones.json();
            const ninjas = await resNinjas.json();

            log(`Datos recibidos: ${misiones.length} misiones, ${ninjas.length} ninjas.`);

            // C. Cruzamos la información aquí en el navegador
            let html = '';
            if (misiones.length === 0) html = '<p>No hay misiones.</p>';

            misiones.forEach(mision => {
                // Filtramos ninjas elegibles localmente
                const elegibles = ninjas.filter(n => cumpleRango(n.rango, mision.rangoRequerido));
                
                html += `
                <div class="mision-card" style="border:1px solid #ccc; padding:15px; margin:10px 0; background:#fff; border-radius:8px;">
                    <h3 style="margin-top:0; color:#2c3e50;">${mision.titulo} <small>(Rango: ${mision.rango})</small></h3>
                    <p>Requiere: <strong>${mision.rangoRequerido}</strong> | Recompensa: ${mision.recompensa}</p>
                    
                    <div style="background:#f9f9f9; padding:10px; border-radius:5px;">
                        <strong>Ninjas Disponibles para asignar:</strong>
                        <ul style="list-style:none; padding-left:0;">`;
                
                if (elegibles.length === 0) {
                    html += '<li><em>No hay ninjas con el rango suficiente.</em></li>';
                } else {
                    elegibles.forEach(n => {
                        html += `<li style="margin-bottom:5px;">
                            <label style="cursor:pointer;">
                                <input type="checkbox" class="ninja-check" data-mision="${mision.id}" value="${n.id}">
                                ${n.nombre} (${n.rango})
                            </label>
                        </li>`;
                    });
                }
                html += `</ul>
                        <button onclick="asignarEquipo(${mision.id})" style="background:#27ae60; color:white; border:none; padding:5px 10px; cursor:pointer; border-radius:3px;">Asignar Equipo</button>
                    </div>
                </div>`;
            });

            misionListOutput.innerHTML = html;

        } catch (error) {
            log('Error Carga:', error.message);
            misionListOutput.innerHTML = `<p style="color:red">Error: ${error.message}</p>`;
        }
    });

    // --- Funciones Auxiliares ---
    window.asignarEquipo = async (misionId) => {
        const checks = document.querySelectorAll(`.ninja-check[data-mision="${misionId}"]:checked`);
        const ninjaIds = Array.from(checks).map(c => parseInt(c.value));

        if (ninjaIds.length === 0) {
            alert("Selecciona al menos un ninja.");
            return;
        }
        // Enviamos al Orquestador
        await enviarDatos('/api/asignar/equipo', { misionId, ninjaIds }, 'Equipo Asignado Exitosamente');
    };

    async function enviarDatos(url, data, exitoMsg) {
        log(`Enviando a ${url}...`, data);
        try {
            const res = await fetch(url, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(data)
            });
            if (!res.ok) throw new Error(`Error ${res.status}`);
            const json = await res.json();
            log(exitoMsg, json);
            alert(exitoMsg);
            // Recargar el reporte automáticamente
            btnReporte.click();
        } catch (err) {
            log('Error:', err.message);
            alert('Error en la operación: ' + err.message);
        }
    }

    function log(msg, obj = '') {
        const texto = typeof obj === 'object' ? JSON.stringify(obj) : obj;
        outputLog.textContent = `[${new Date().toLocaleTimeString()}] ${msg} ${texto}\n` + outputLog.textContent;
        console.log(msg, obj);
    }

    function cumpleRango(ninjaRango, misionRango) {
        const niveles = { 'GENIN': 1, 'CHUNIN': 2, 'JONIN': 3 };
        return (niveles[ninjaRango] || 0) >= (niveles[misionRango] || 0);
    }
});