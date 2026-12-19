(() => {
    'use strict';

    const campo = id => document.getElementById(id);
    const formulario = campo('simulador');
    const tipos = document.querySelectorAll('button[data-tipo]');
    const grupos = document.querySelectorAll('fieldset[data-campos]');
    const nombres = { movil: 'Móvil', web: 'Web', iot: 'IoT' };
    const ejemplos = {
        movil: {
            lenguaje: 'Kotlin', base: true, lineas: 3200, complejidad: 15, pruebas: 64,
            permisos: 'Cámara, Ubicación, Archivos locales', nativa: true
        },
        web: {
            lenguaje: 'TypeScript', base: true, lineas: 12600, complejidad: 24, pruebas: 84,
            frontend: 'Angular', backend: 'Node.js'
        },
        iot: {
            lenguaje: 'C++', base: false, lineas: 840, complejidad: 52, pruebas: 80,
            interfaz: false, wifi: true, protocolo: 'MQTT'
        }
    };
    let tipo = 'movil';

    function mostrar(puntos, motivo, detalles = []) {
        campo('puntos').textContent = puntos === null ? '—' : String(puntos);
        campo('anillo').setAttribute('stroke-dasharray', (puntos ?? 0) + ' 100');
        campo('criterio').textContent = motivo;
        const lista = document.createDocumentFragment();
        for (const [titulo, valor] of detalles) {
            const dt = document.createElement('dt');
            const dd = document.createElement('dd');
            dt.textContent = titulo;
            dd.textContent = valor;
            lista.append(dt, dd);
        }
        campo('resumen').replaceChildren(lista);
    }

    function enteroValido(valor) {
        return Number.isInteger(valor) && valor >= 0 && valor <= 2147483647;
    }

    function recalcular() {
        const lenguaje = campo('lenguaje').value.trim();
        const lineas = campo('lineas').valueAsNumber;
        const complejidad = campo('complejidad').valueAsNumber;
        const pruebas = campo('pruebas').valueAsNumber;
        if (!lenguaje) return mostrar(null, 'Indica el lenguaje de programación.');
        if (!enteroValido(lineas) || !enteroValido(pruebas)) {
            return mostrar(null, 'Las líneas y las pruebas deben ser números enteros entre 0 y 2147483647.');
        }
        if (!Number.isFinite(complejidad) || complejidad < 0) {
            return mostrar(null, 'Indica una complejidad de 0 o más.');
        }

        const detalles = [
            ['Aplicación', nombres[tipo]],
            ['Lenguaje', lenguaje],
            ['Base de datos', campo('base').checked ? 'Sí' : 'No'],
            ['Líneas de código', lineas.toLocaleString('es-ES')],
            ['Complejidad', campo('complejidad').value.replace('.', ',')],
            ['Casos de prueba', pruebas.toLocaleString('es-ES')]
        ];
        if (tipo === 'movil') {
            const texto = campo('permisos').value.trim();
            const permisos = texto ? texto.split(',').map(p => p.trim()) : [];
            if (permisos.length > 100 || permisos.includes('')) {
                return mostrar(null, 'Escribe hasta 100 permisos separados por comas o deja el campo vacío.');
            }
            detalles.push(['Tecnología', campo('nativa').checked ? 'Nativa' : 'Híbrida'],
                ['Permisos', permisos.sort().join(', ') || 'Ninguno']);
        } else if (tipo === 'web') {
            const front = campo('frontend').value.trim();
            const back = campo('backend').value.trim();
            if (!front || !back) return mostrar(null, 'Indica el frontend y el backend.');
            detalles.push(['Frontend', front], ['Backend', back]);
        } else {
            const protocolo = campo('protocolo').value;
            if (!protocolo) return mostrar(null, 'Elige un protocolo.');
            detalles.push(['Interfaz gráfica', campo('interfaz').checked ? 'Sí' : 'No'],
                ['Wi-Fi', campo('wifi').checked ? 'Sí' : 'No'], ['Protocolo', protocolo]);
        }

        // Los mismos tramos de AppSoftware.calcularCalidad y su ajuste independiente.
        const inicial = complejidad > 50 ? 50 : complejidad > 20 ? 70 : complejidad > 10 ? 90 : 100;
        const descuento = complejidad >= 50 && pruebas <= 3000;
        const motivo = descuento
            ? 'Se restan 20 porque la complejidad es de 50 o más y hay hasta 3000 pruebas.'
            : complejidad < 50
                ? 'Con una complejidad inferior a 50, las pruebas no restan puntos.'
                : 'Con más de 3000 pruebas, la puntuación se mantiene.';
        mostrar(inicial - (descuento ? 20 : 0), inicial + ' puntos por complejidad. ' + motivo, detalles);
    }

    function cargarEjemplo() {
        for (const [id, valor] of Object.entries(ejemplos[tipo])) {
            if (typeof valor === 'boolean') campo(id).checked = valor;
            else campo(id).value = valor;
        }
        recalcular();
    }

    function seleccionar(nuevoTipo) {
        tipo = nuevoTipo;
        for (const boton of tipos) {
            boton.setAttribute('aria-pressed', String(boton.dataset.tipo === tipo));
        }
        for (const grupo of grupos) {
            grupo.hidden = grupo.dataset.campos !== tipo;
            grupo.disabled = grupo.hidden;
        }
        cargarEjemplo();
    }

    for (const boton of tipos) {
        boton.addEventListener('click', () => {
            if (tipo !== boton.dataset.tipo) seleccionar(boton.dataset.tipo);
        });
    }
    campo('ejemplo').addEventListener('click', cargarEjemplo);
    formulario.addEventListener('input', recalcular);
    formulario.addEventListener('change', recalcular);
    formulario.addEventListener('submit', evento => evento.preventDefault());
    seleccionar(tipo);
})();
