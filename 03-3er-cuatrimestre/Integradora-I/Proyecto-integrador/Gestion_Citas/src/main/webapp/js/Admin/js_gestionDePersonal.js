// Funcionalidad de cambiar las acciones de los form de cada empleado en la ventana de gestion del personal
function submitForm(action, id) {
    var form = document.getElementById('opciones-personal-' + id);
    form.action = action;
    form.submit();
}

// Función para mostrar el cuadro de confirmación y eliminar la cuenta de un empleado
function confirmDelete(action, id, name) {
    var confirmed = window.confirm("¿Estás seguro de que quieres eliminar la cuenta de " + name +"?");
    if (confirmed) {
        // Si el usuario confirma, llama a submitForm para enviar el formulario
        submitForm(action, id);
        return true;
    } else {
        // Si el usuario cancela, no envía el formulario
        return false;
    }
}


//Alert  de Cambios guardados correctamente al modificar un personal
document.addEventListener("DOMContentLoaded", function() {
    function mostrarAlertas() {
        var notificacion = document.getElementById("notificacion").value;
        console.log("Valor de notificacion:", notificacion);
        if (notificacion === "empleadoModificado") {
            alert("Se han guardado los cambios correctamente");
        }
        else if(notificacion === "empleadoAgregado"){
            alert("Se ha agregado correctamente al usuario");
        }
    }

// Llama a mostrarAlertas al cargar la página
    mostrarAlertas();


// Limitar el campo BUSCARNOMBRE DEL PERSONAL a solo letras
    var nombreInput = document.getElementById('nombreBuscar');

    nombreInput.addEventListener('input', function(e) {
        // Permitir solo letras (mayúsculas y minúsculas), espacios y acentos
        this.value = this.value.replace(/[^a-zA-ZáéíóúÁÉÍÓÚüÜñÑ\s]/g, '');
    });
});

