document.addEventListener('DOMContentLoaded', function() {
    const form = document.querySelector('form.from');
    const password1 = document.getElementById('contraseña_nueva1');
    const password2 = document.getElementById('contraseña_nueva2');

    form.addEventListener('submit', function(event) {
        // Validar la longitud de la nueva contraseña
        if (password1.value.length < 8) {
            event.preventDefault(); // Evitar el envío del formulario
            alert("Tu contraseña es demasiado corta, usa mínimo 8 caracteres.");
            password1.value = ''; // Limpia los campos de contraseña
            password2.value = '';
            password1.focus(); // Coloca el foco en el primer campo de contraseña
            return;
        }
        if (password1.value !== password2.value) {
            event.preventDefault(); // Evita que el formulario se envíe
            alert('Las contraseñas no coinciden. Por favor, inténtelo de nuevo.');
            password1.value = ''; // Limpia los campos de contraseña
            password2.value = '';
            password1.focus(); // Coloca el foco en el primer campo de contraseña
        }
    });
});