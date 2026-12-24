document.addEventListener("DOMContentLoaded", function() {
    //
    applyClassBasedOnWord();
});

// Funcion que le pone al texto del estado del documento dependiendo de su estado
function applyClassBasedOnWord() {

    const prefix = 'spanMsjDocumento-'; // Prefijo común de los IDs
    let i = 0; // Contador inicial

    while (true) {
        const spanId = `${prefix}${i}`;
        const span = document.getElementById(spanId);

        if (!span) {
            break; // Sale del bucle si no encuentra más spans con ese patrón de ID
        }

        const text = span.textContent.trim().toLowerCase();

        if (text === 'aprobados') {
            span.className = 'aprobado';
        } else if (text === 'rechazados') {
            span.className = 'denegado';
        } else if (text === 'pendientes') {
            span.className = 'pendientes';
        } else if (text === 'por revisar') {
            span.className = 'por-revisar';
        } else {
            span.className = ''; // Sin clase si la palabra no coincide
        }

        i++;
    }

}

// Funcionalidad de cambiar las acciones de los form de cada cita en la ventana de Citas Pendientes
function submitForm(action, id) {
    var form = document.getElementById('opciones-cita-' + id);
    form.action = action;
    form.submit();
}

// Función para mostrar el cuadro de confirmación y manejar la cancelación de la cita
function confirmCancelCita(action, id) {
    var confirmed = window.confirm("¿Estás seguro de que quieres eliminar la cita?");
    if (confirmed) {
        // Si el usuario confirma, llama a submitForm para enviar el formulario
        submitForm(action, id);
        return true;
    } else {
        // Si el usuario cancela, no envía el formulario
        return false;
    }
}


