document.addEventListener("DOMContentLoaded", function() {
    // Obtener elementos
    const formChangePassword = document.getElementById('changePasswordForm');
    const alerta = document.getElementById('alerta');

    // Validación del formulario de cambio de contraseña
    if (formChangePassword) {
        formChangePassword.addEventListener('submit', function (event) {
            const oldPassword = document.getElementById('contraseña_antigua').value;
            const newPassword1 = document.getElementById('contraseña_nueva1').value;
            const newPassword2 = document.getElementById('contraseña_nueva2').value;


            // Validar que las contraseñas nuevas coincidan
            if (newPassword1 !== newPassword2) {
                alert("Sus contraseñas nuevas no coinciden.");
                event.preventDefault(); // Evitar el envío del formulario
                return;
            }

            // Validar que la nueva contraseña no sea igual a la antigua
            if (newPassword1 === oldPassword) {
                alert("Su contraseña nueva es la misma que la antigua.");
                event.preventDefault(); // Evitar el envío del formulario
                return;
            }

            // Validar la longitud de la nueva contraseña
            if (newPassword1.length < 8) {
                alert("Tu contraseña es demasiado corta, usa mínimo 8 caracteres.");
                event.preventDefault(); // Evitar el envío del formulario
                return;
            }
        });

    }

    // Mostrar alerta si la contraseña antigua no es válida
    if (alerta && alerta.value === 'contraseñaAntiguaNoValida') {
        alert("La contraseña antigua no es válida.");
    }


});