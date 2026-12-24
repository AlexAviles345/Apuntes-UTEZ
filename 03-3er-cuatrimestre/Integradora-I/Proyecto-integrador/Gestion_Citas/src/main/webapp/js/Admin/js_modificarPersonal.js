let nombre;
let apellidoPaterno;
let apellidoMaterno;
let ventanilla;
let horaDescansoSelect;
let correoElectronico;
let contraseña;

document.addEventListener("DOMContentLoaded", function() {

    // Inicialización de funciones al cargar la página
    seleccionarVentanilla();
    seleccionarHoraDescanso();
    mostrarAlertas();

    // Se obtienen todos los parametros para luego validarlos
    nombre = document.getElementById('nombre').value;
    apellidoPaterno = document.getElementById('apellidoPaterno').value;
    apellidoMaterno = document.getElementById('apellidoMaterno').value;
    ventanilla = document.getElementById('ventanilla').value;
    horaDescansoSelect = document.getElementById('horaDescansoSelect').value;
    correoElectronico = document.getElementById('correoElectronico').value;
    contraseña = document.getElementById('contraseña').value;



    // Validación del formulario al enviar
    document.querySelector('form').onsubmit = function(event) {
        if (!validateInput()) {
            event.preventDefault(); // Detener el envío si hay error
        }
    }


});



// Función que sirve para seleccionar correctamente por defecto la ventanilla del personal al cargarse la página
function seleccionarVentanilla() {
    // Obtener elementos

    var select = document.getElementById('ventanilla');
    var ventanilla = document.getElementById('numeroVentanilla');
    var opcSeleccionada;

    // Si el numero de ventanilla vino como 0, el caso se trata como que no esta asignada la ventanilla
    if (ventanilla.value == 0) {
        opcSeleccionada = "No asignado";
    } else {
        opcSeleccionada = ventanilla.value + "";
    }

    // Se recorren las opciones para seleccionar la que coincida
    for (var i = 0; i < select.options.length; i++) {
        if (select.options[i].value === opcSeleccionada) {
            select.selectedIndex = i;
            break;
        }
    }
}



// Funcion de cancelar el submit de guardar cambios
function cancelarModificado(lugar) {
    let nombreFinal = document.getElementById('nombre').value;
    let apellidoPaternoFinal = document.getElementById('apellidoPaterno').value;
    let apellidoMaternoFinal = document.getElementById('apellidoMaterno').value;
    let ventanillaFinal = document.getElementById('ventanilla').value;
    let horaDescansoSelectFinal = document.getElementById('horaDescansoSelect').value;
    let correoElectronicoFinal = document.getElementById('correoElectronico').value;
    let contraseñaFinal = document.getElementById('contraseña').value;


    console.log(nombre + " " + nombreFinal);
    console.log(apellidoPaterno + " " + apellidoPaternoFinal);
    console.log(apellidoMaterno + " " + apellidoMaternoFinal);
    console.log(ventanilla + " " + ventanillaFinal);
    console.log(horaDescansoSelect + " " + horaDescansoSelectFinal);
    console.log(correoElectronico + " " + correoElectronicoFinal);
    console.log(contraseña + " " + contraseñaFinal);




    if( nombre !== nombreFinal ||
        apellidoPaterno !== apellidoPaternoFinal ||
        apellidoMaterno !== apellidoMaternoFinal ||
        ventanilla !== ventanillaFinal ||
        horaDescansoSelect !== horaDescansoSelectFinal ||
        correoElectronico !== correoElectronicoFinal ||
        contraseña !== contraseñaFinal ){

        var confirmed = window.confirm("Tienes cambios realizados, ¿Estás seguro que quieres salir?");

        if (confirmed) {
            // Si el usuario confirma, llama a submitForm para enviar el formulario
            window.location.href = lugar; // Redirige a otra pantalla
            return true;
        } else {
            // Si el usuario cancela, no envía el formulario
            return false;
        }

    }
    else {
        window.location.href = lugar; // Redirige a otra pantalla
    }

}


// Funcion que sirve para seleccionar correctamente por defecto el horario de descanso del personal
function seleccionarHoraDescanso() {
    // Obtener elementos
    var select = document.getElementById('horaDescansoSelect');
    var horaDescanso = document.getElementById('horaDescanso');
    var opcSeleccionada;

    // Si el numero de ventanilla vino como 0, el caso se trata como que no esta asignada la ventanilla
    if (horaDescanso.value === "") {
        opcSeleccionada = "Sin hora";
    } else {
        opcSeleccionada = horaDescanso.value + "";
    }


    // Se recorren las opciones para seleccionar la que coincida
    for (var i = 0; i < select.options.length; i++) {
        if (select.options[i].value === opcSeleccionada) {
            select.selectedIndex = i;
            break;
        }
    }
}


//Alert de error al actualizar la modificacion de personal
function mostrarAlertas() {
    // Obtener elementos para lanzar notificaciones
    const alerta = document.getElementById('alerta');

    // Mostrar alerta si la contraseña se cambió correctamente
    if (alerta && alerta.value === 'correoOcupado') {
        alert("Error! El correo que ingresaste ya existe");
    }

}



// Funcion que valida los campos de texto de nombre y apellidos
function validateInput() {
    const name1 = document.getElementById("nombre").value;
    const lastName1 = document.getElementById("apellidoMaterno").value;
    const lastName2 = document.getElementById("apellidoPaterno").value;
    const newPassword1 = document.getElementById("contraseña").value;

    const regex =  /^[A-Za-zÁÉÍÓÚáéíóúÜüÑñ\s]+$/; // Solo letras y espacios

    if (!regex.test(name1)) {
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
    if (newPassword1.length < 8) {
        alert("Tu contraseña es demasiado corta, usa mínimo 8 caracteres.");
        return false; // Prevenir el envío del formulario
    }

    return true; // Si todo es válido
}