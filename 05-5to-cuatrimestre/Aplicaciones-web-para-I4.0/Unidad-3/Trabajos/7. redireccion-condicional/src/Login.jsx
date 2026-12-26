import { useState, useRef } from 'react'
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom'
import './App.css'
import { useNavigate, useParams } from 'react-router-dom'

function Login() {
  const usuario = "admin";
  const contraseña = "1234";

  const [logeado, setLogeado] = useState(false)
  const inputUsuario = useRef(null);
  const inputContraseña = useRef(null);

  let navigate = useNavigate()

  const ingresar = () => {
    if( usuario === inputUsuario.current.value 
      && contraseña === inputContraseña.current.value ){
        setLogeado(true);
        navigate("/dashboard")
    }
    else{
      alert("Usuario o contraseña incorrectos");
    }
  }

  return (
    <>
      <h3>Login</h3>
      <p>Usuario: </p>
      <input type="text" ref={inputUsuario}/>
      <p>Contraseña: </p>
      <input type="text" ref={inputContraseña}/>
      <br />
      <button onClick={ingresar}>
          Ingresar
        </button>
    </>
  )
}

export default Login
