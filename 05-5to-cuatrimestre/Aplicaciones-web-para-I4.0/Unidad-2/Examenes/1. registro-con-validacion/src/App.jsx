import { useState } from 'react'
import './App.css'
import OtroComponente from './OtroComponente'

function App() {
  const [aprobarNombre, setAprobarNombre] = useState(true);
  const [aprobarContraseña, setAprobarContraseña] = useState(true);
  const [aprobarCorreo, setAprobarCorreo] = useState(true);

  const [registrar, setRegistrar] = useState(false);


  //Variables que cambian;
  const [nombre, setNombre] = useState("");
  const [correo, setCorreo] = useState("");
  const [contraseña, setContraseña] = useState("");

  const nombreValidar = (e) => {
    if (e.target.value === "") {
      setAprobarNombre(false)
    }
    else {
      setNombre(e.target.value);
      setAprobarNombre(true)
    }
  }

  const contraseñaValidar = (e) => {
    console.log(e.target.value.length)
    if (e.target.value.length <= 6) {
      setAprobarContraseña(false)
    }
    else {
      setContraseña(e.target.value);
      setAprobarContraseña(true)
    }
  }

  // No funciona como yo queria :(
  const validarCorreo = (e) => {

    let patron = /[A-Za-z0-9]*@[A-Za-z]*/;
    
    if ( !patron.test(e.target.value) ) {
      setAprobarCorreo(false)
    }
    else {
      setCorreo(e.target.value);
      setAprobarCorreo(true)
    }
  }

  // Funcion para el boton
  const registrarFinal = () => {
    // Si se acaba de entrar al formulario
    if (aprobarNombre && aprobarContraseña && aprobarCorreo) {
      setRegistrar(true)
    }
    else {
      setRegistrar(false)
      alert("Tienes errores")
    }
  }


  return (

    <>
      
      <div>
        <label>Nombre:</label>
        <input type="text" onChange={nombreValidar}></input>
        {aprobarNombre ? "" : <p style={{ color: 'red' }} >El nombre no debe estar vacio</p>}
        <br />
        <label>Correo:</label>
        <input type="text" onChange={validarCorreo}></input>
        {aprobarCorreo ? "" : <p style={{ color: 'red' }} >El correo debe ser valido</p>}
        <br />
        <label>Contraseña:</label>
        <input type="text" onChange={contraseñaValidar}></input>
        {aprobarContraseña ? "" : <p style={{ color: 'red' }} >La contraseña debe ser mayor de 6 caracteres</p>}
        <br />
        <button onClick={registrarFinal}>Registrar</button>
        <br />
        <br />
        <br />
        { registrar ? <OtroComponente name={nombre} email={correo} password={contraseña}/> : "" }
        {/*registrar ?
          <div>
            <p>Nombre: {nombre}</p>
            <p>Correo: {correo}</p>
            <p>Contraseña: {contraseña}</p>
          </div>
          : ""*/}

      </div>

    </>
  )
}

export default App
