/* Una mayuscula, una minuscula, y un numero y  una longitud de 8 caracteres */

const formulario = document.getElementById("formulario");

const validar = (event) => {
    event.preventDefault() // Deja de hacer el submit y ejecuta todo lo de abajo
    const usuario = document.getElementById("usuario").value;
    const password = document.getElementById("password").value;

    if(usuario != "" && password.length >= 8){
        // Enviar el formulario
        formulario.submit()
    }
    else{
        alert("Revisa los datos proporcionados");
    }
}


formulario.addEventListener("submit", validar);