// Funcionalidad para la barra superior de la pagina
const nav = document.querySelector("#nav");
const abrir = document.querySelector("#abrir");
const cerrar = document.querySelector("#cerrar");

abrir.addEventListener("click", () => {
    nav.classList.add("visible");
});

cerrar.addEventListener("click", () => {
    nav.classList.remove("visible");
});

// Función para mostrar el cuadro de confirmación de si esta seguro el usuario que quiere cerrar sesion
function confirmCancel(lugar) {
    if (confirm("¿Está seguro que quiere cerrar sesión?")) {
        // Redirige al usuario al servlet de logout
        window.location.href = lugar;
        return true;
    } else {
        // Si el usuario cancela, no hace nada
        return false;
    }
}

