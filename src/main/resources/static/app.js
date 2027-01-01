const API = "/api/festivos";

const formatoFecha = new Intl.DateTimeFormat("es-CO", {
    weekday: "long",
    day: "numeric",
    month: "long",
    year: "numeric",
    timeZone: "UTC"
});

function aFecha(texto) {
    return new Date(texto + "T00:00:00Z");
}

function hoyEnColombia() {
    const texto = new Date().toLocaleDateString("en-CA", { timeZone: "America/Bogota" });
    return aFecha(texto);
}

async function pedir(ruta) {
    const respuesta = await fetch(API + ruta);
    const datos = await respuesta.json();
    if (!respuesta.ok) {
        throw new Error(datos.error || "No se pudo consultar el servidor");
    }
    return datos;
}

async function cargarProximo() {
    const nombre = document.getElementById("proximo-nombre");
    try {
        const festivo = await pedir("/proximo");
        const fecha = aFecha(festivo.fecha);
        const dias = Math.round((fecha - hoyEnColombia()) / 86400000);

        nombre.textContent = festivo.nombre;
        document.getElementById("proximo-fecha").textContent = formatoFecha.format(fecha);
        document.getElementById("proximo-faltan").textContent =
            dias === 0 ? "¡Es hoy!" : "Faltan " + dias + " días";
    } catch (error) {
        nombre.textContent = error.message;
        nombre.classList.add("error");
    }
}

async function cargarAnio(anio) {
    const lista = document.getElementById("lista-festivos");
    const total = document.getElementById("total");
    lista.innerHTML = "";
    total.classList.remove("error");

    try {
        const festivos = await pedir("/" + anio);
        const hoy = hoyEnColombia();
        total.textContent = festivos.length + " festivos en " + anio;

        festivos.forEach((festivo) => {
            const fecha = aFecha(festivo.fecha);
            const item = document.createElement("li");
            if (fecha < hoy) {
                item.classList.add("pasado");
            }

            const nombre = document.createElement("span");
            nombre.textContent = festivo.nombre;
            const dia = document.createElement("span");
            dia.textContent = formatoFecha.format(fecha);

            item.append(nombre, dia);
            lista.append(item);
        });
    } catch (error) {
        total.textContent = error.message;
        total.classList.add("error");
    }
}

async function consultarFecha(evento) {
    evento.preventDefault();
    const fecha = document.getElementById("fecha").value;
    const resultado = document.getElementById("resultado-consulta");
    resultado.classList.remove("error");

    try {
        const datos = await pedir("/consultar?fecha=" + fecha);
        resultado.textContent = datos.festivo
            ? "Sí, es festivo: " + datos.nombre
            : "No es festivo.";
    } catch (error) {
        resultado.textContent = error.message;
        resultado.classList.add("error");
    }
}

document.getElementById("form-consulta").addEventListener("submit", consultarFecha);

document.getElementById("form-anio").addEventListener("submit", (evento) => {
    evento.preventDefault();
    cargarAnio(document.getElementById("anio").value);
});

cargarProximo();
cargarAnio(2027);
