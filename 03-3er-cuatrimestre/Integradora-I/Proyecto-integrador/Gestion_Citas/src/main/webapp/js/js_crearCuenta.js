//Opciones globales de las carreras
var opcionesTSU = [];
var opcionesIngenieria = [];
var cuatri1 = [1, 2, 3, 4, 5, 6];
var cuatri2 = [7, 8, 9, 10, 11];

//Aqui se cargan todas las opciones traidas desde la base de datos
document.addEventListener("DOMContentLoaded", function() {
    // Obtener el elemento select
    var selectOpcionesCarreras = document.getElementById("career");

    // Obtener todas las opciones del select
    var opcionesCarreras = Array.from(selectOpcionesCarreras.options);

    selectOpcionesCarreras.innerHTML = ""; // Se vacian las opciones que vinieron de la base de datos, en el select

    for (var i = 0; i < opcionesCarreras.length; i++) {
        if(opcionesCarreras[i].text.includes("TSU")){
            opcionesTSU.push(opcionesCarreras[i]);
        }
        else if (opcionesCarreras[i].text.includes("Ingeniería") || opcionesCarreras[i].text.includes("Licenciatura")){
            opcionesIngenieria.push(opcionesCarreras[i]);
        }
    }

    filterOption();




//Alert de error al ingresar con correo ya existente
    function mostrarAlertas() {
        var notificacion = document.getElementById("alerta").value;

        console.log("Valor de notificacion:", notificacion);
        //Alert de error correoYaExistente
        if(notificacion === "correoOcupado"){
            alert("Error! El correo que ingresaste ya existe");
            limpiarNotificacion();

        }
        //funcion para limpiar variable de notificion
        function limpiarNotificacion() {
            notificacion = null;
            console.log("Notificación limpiada. Nuevo valor:", notificacion);
        }
    }
// Inicialización de funciones al cargar la página
    mostrarAlertas();


});

function filterOption() {
    //Se obtienen los elementos correspondientes de la pagina
    var dropdown1 = document.getElementById("studies");
    var selectValue = dropdown1.options[dropdown1.selectedIndex].value;
    var dropdown2 = document.getElementById("career");
    var dropdown3 = document.getElementById("quarter");

    // Primero se vacian los campos
    dropdown2.innerHTML = "";
    dropdown3.innerHTML = "";

    if(selectValue === "TSU"){
        // Se agregan las funciones antes especificadas de TSU
        opcionesTSU.forEach(function(option) {
            dropdown2.add(option.cloneNode(true));
        });

        //Se llena de cuatrimestres el campo de cuatrimestre
        cuatri1.forEach(function(cuatri) {
            var optionElement = document.createElement("option");
            optionElement.text = cuatri;
            optionElement.value = cuatri;
            dropdown3.add(optionElement);
        });

    } else if (selectValue === "Ingenieria/Licenciatura"){
        // Se agregan las funciones antes especificadas de Ingenierias y licenciaturas
        opcionesIngenieria.forEach(function(option) {
            dropdown2.add(option.cloneNode(true));
        });

        //Se llena de cuatrimestres el campo de cuatrimestre
        cuatri2.forEach(function(cuatri) {
            var optionElement = document.createElement("option");
            optionElement.text = cuatri;
            optionElement.value = cuatri;
            dropdown3.add(optionElement);
        });
    }
}

// Funcion que valida los campos de texto de nombre y apellidos
function validateInput() {
    const name = document.getElementById("name").value;
    const lastName1 = document.getElementById("last_name1").value;
    const lastName2 = document.getElementById("last_name2").value;
    const newPassword = document.getElementById("password").value;

    const regex = /^[A-Za-z\s]+$/; // Solo letras y espacios

    if (!regex.test(name)) {
        alert("El nombre solo puede contener letras y espacios.");
        return false; // Prevenir el envío del formulario
    }
    if (!regex.test(lastName1)) {
        alert("El apellido paterno solo puede contener letras y espacios.");
        return false; // Prevenir el envío del formulario
    }
    if (lastName2 && !regex.test(lastName2)) {
        alert("El apellido materno solo puede contener letras y espacios.");
        return false; // Prevenir el envío del formulario
    }
    // Validar la longitud de la nueva contraseña
    if (newPassword.length < 8) {
        alert("Tu contraseña es demasiado corta, usa mínimo 8 caracteres.");
        return false; // Prevenir el envío del formulario
    }

    return true; // Si todo es válido
}

document.querySelector('form').onsubmit = function(event) {
    if (!validateInput()) {
        event.preventDefault(); // Detener el envío si hay error
    }
};


