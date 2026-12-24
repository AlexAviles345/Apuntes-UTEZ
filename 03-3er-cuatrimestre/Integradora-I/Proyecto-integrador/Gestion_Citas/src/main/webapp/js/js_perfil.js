document.addEventListener("DOMContentLoaded", function() {
    // Obtener elementos
    const alerta = document.getElementById('alerta');

    // Mostrar alerta si la contraseña se cambió correctamente
    if (alerta && alerta.value === 'contraseñaCambiada') {
        alert("Contraseña cambiada correctamente.");
    }
    // Mostrar alerta si la contraseña actual es incorrecta
    else if (alerta && alerta.value === 'contraseñaNoCambiada') {
        alert("La contraseña actual es incorrecta.");
    }
    // Mostrar alerta si la contraseña actual es incorrecta
    else if (alerta && alerta.value === 'citaAgendada') {
        alert("La cita se ha agendado correctamente.");
    }


});