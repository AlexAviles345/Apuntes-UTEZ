const URL = 'https://fakestoreapi.com/products';

const cargarBusqueda = async () => {
    let busquedas = document.getElementById("productosSeccion");
    let productos = [];
    let content = '';


    await fetch(`${URL}`)
        .then(response => response.json())
        .then(data => { productos = data; })
        .catch(error => { busquedas.innerHTML = `No se encontraron los productos`; });


    console.log(productos);

    productos.forEach((item, index) => {

        content += `
        <div class="card me-4 mb-5" style="width: 18rem;">
            <img src="${item.image}" class="card-img-top" alt="imagen de ${item.title}">
            <div class="card-body">
                <h5 class="card-title">${item.title}</h5>
                <p class="card-text">Precio: $${item.price} | Rating: ${item.rating.rate}</p>
                <a href="#" class="btn btn-danger">Ver detalles</a>
            </div>
        </div>`;

    });

    busquedas.innerHTML = content;
};


(async () => {
    await cargarBusqueda();
})();