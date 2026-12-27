let numeroCardsGeneradas = 0;

const titulos = [
    "Playas Paradisíacas", "Ciudades Históricas", "Turismo de Aventura",
    "Rutas Gastronómicas", "Viajes Culturales", "Ecoturismo",
    "Cruceros Internacionales", "Destinos Exóticos",
    "Turismo Rural", "Viajes de Lujo"
];

const descripciones = [
    "Relájate en arenas blancas y aguas cristalinas.",
    "Descubre lugares llenos de historia y tradición.",
    "Vive experiencias llenas de adrenalina.",
    "Sabores únicos que representan cada región.",
    "Conoce el arte, la música y las costumbres locales.",
    "Viaja respetando y cuidando la naturaleza.",
    "Explora varios destinos en un solo viaje.",
    "Conoce lugares únicos y poco explorados.",
    "Disfruta de la tranquilidad del campo.",
    "Experiencias exclusivas con el máximo confort."
];

// Rutas sin usar {% static %} porque este archivo JS no se procesa con Django
const imagenes = [
    "/static/img/turismo/1.svg",
    "/static/img/turismo/2.svg",
    "/static/img/turismo/3.svg",
    "/static/img/turismo/4.svg",
    "/static/img/turismo/5.svg",
    "/static/img/turismo/6.svg",
    "/static/img/turismo/7.svg",
    "/static/img/turismo/8.svg",
    "/static/img/turismo/9.svg",
    "/static/img/turismo/10.svg",
];


function generarCards() {
    // Obtiene el contenedor de la lista
    var contenedor = document.getElementById("content");

    for (let i = 0; i < 4; i++) {
        numeroCardsGeneradas++;

        // Genera una posición random
        let numeroRandom = Math.floor(Math.random() * 10);

        // Crea la columna
        var columna = document.createElement("div"); 
        columna.className = "col-lg-3 col-md-4 col-sm-6 col-12"; // Responsivo: 4 en desktop, 3 en laptop grande, 2 en tablet, 1 en móvil

        columna.innerHTML = `<div class="card h-100 shadow-sm">
                                <img src="${imagenes[numeroRandom]}" class="card-img-top" alt="Turismo" style="height: 200px; object-fit: cover; width: 100%;">
                                <div class="card-body">
                                    <h5 class="card-title">${titulos[numeroRandom]}</h5>
                                    <p class="card-text">${descripciones[numeroRandom]}</p>
                                    <a href="#" class="btn btn-success btn-sm">Ver más</a>
                                </div>
                            </div>`;

        contenedor.appendChild(columna);
    }
}

window.addEventListener('scroll', () => {
    if ((window.innerHeight + window.scrollY) >= document.body.offsetHeight - 100) {
        if(numeroCardsGeneradas <= 100){
            generarCards();
        }
    }
})

// Cargar las primeras 6 cards (2 llamadas)
document.addEventListener('DOMContentLoaded', () => {
    generarCards();
    generarCards();
});