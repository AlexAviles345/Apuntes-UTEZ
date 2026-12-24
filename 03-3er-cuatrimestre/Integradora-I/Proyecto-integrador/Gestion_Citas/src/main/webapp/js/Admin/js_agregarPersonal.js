document.addEventListener("DOMContentLoaded", function() {
    // Inicialización de funciones al cargar la página
    mostrarAlertas();

});

//Alert de error al actualizar la modificacion de personal
function mostrarAlertas() {
    var notificacion = document.getElementById("notificacion").value;

    console.log("Valor de notificacion:", notificacion);
    //Alert de error correoYaExistente
    if(notificacion === "correoYaExiste"){
        alert("Error! El correo que ingresaste ya existe");
        limpiarNotificacion();
    }
    //funcion para limpiar variable de notificion
    function limpiarNotificacion() {
        notificacion = null;
        console.log("Notificación limpiada. Nuevo valor:", notificacion);
    }

    return true; // Permitir el envío si la validación es correcta

}



// Funcion que valida los campos de texto de nombre y apellidos
function validateInputs() {
    const names = document.getElementById("nombre").value;
    const lastNames1 = document.getElementById("apellidoMaterno").value;
    const lastNames2 = document.getElementById("apellidoPaterno").value;
    const newPasswords1 = document.getElementById("contraseña").value;

    const regex =  /^[A-Za-zÁÉÍÓÚáéíóúÜüÑñ\s]+$/; // Solo letras y espacios

    if (!regex.test(names)) {
        alert("El nombre solo puede contener letras y espacios.");
        return false; // Prevenir el envío del formulario
    }
    if (!regex.test(lastNames1)) {
        alert("El apellido paterno solo puede contener letras y espacios.");
        return false; // Prevenir el envío del formulario
    }
    if (lastNames2 && !regex.test(lastNames2)) {
        alert("El apellido materno solo puede contener letras y espacios.");
        return false; // Prevenir el envío del formulario
    }

    // Validar la longitud de la nueva contraseña
    if (newPasswords1.length < 8) {
        alert("Tu contraseña es demasiado corta, usa mínimo 8 caracteres.");
        return false; // Prevenir el envío del formulario
    }

    return true; // Si todo es válido
}


// Funcion de cancelar el submit de crear nuevo usuario
function cancelarGuardado(lugar) {
    let nombre = document.getElementById('nombre').value;
    let apellidoPaterno = document.getElementById('apellidoPaterno').value;
    let apellidoMaterno = document.getElementById('apellidoMaterno').value;
    let ventanilla = document.getElementById('ventanilla').value;
    let horaDescansoSelect = document.getElementById('horaDescansoSelect').value;
    let correoElectronico = document.getElementById('correoElectronico').value;
    let contraseña = document.getElementById('contraseña').value;

    if( nombre !== "" ||
        apellidoPaterno !== "" ||
        apellidoMaterno !== "" ||
        ventanilla !== "No asignado" ||
        horaDescansoSelect !== "Sin hora" ||
        correoElectronico !== "" ||
        contraseña !== "" ){

        var confirmed = window.confirm("¿Estás seguro que quieres salir?");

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

