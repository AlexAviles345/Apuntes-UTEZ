const URL = 'https://pokeapi.co/api/v2/pokemon/';

const cargarBusqueda = async () => {
    let pokemonBuscado = document.getElementById("inputBuscar").value.toLowerCase();
    let busquedas = document.getElementById("tablaBusquedas");
    let pokemon = {};

    await fetch(`${URL}${pokemonBuscado}`)
        .then(response => response.json())
        .then(data => { pokemon = data; })
        .catch(error => { busquedas.innerHTML = `No se encontró el pokemon`; });

    let content = `
        <div class="card me-4 mb-5" style="width: 18rem;">
            <img src="${pokemon.sprites.front_default}" class="card-img-top" alt="${pokemon.name}">
            <div class="card-body">
                <h5 class="card-title">${pokemon.name}</h5>
                <p class="card-text">Height: ${pokemon.height} | Weight: ${pokemon.weight}</p>
                <a href="#" class="btn btn-danger">Ver detalles</a>
            </div>
        </div>`;

    busquedas.innerHTML = content;
};
