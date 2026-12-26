import { useState } from 'react'
import './App.css'

// function OtroComponente( { name, email, password } ) {
function OtroComponente( props ) {
  
  return (
    <div>
        <p>Nombre: { props.name }</p>
        <br />
        <p>Correo: { props.email }</p>
        <br />
        <p>Contraseña: { props.password }</p>
    </div>
  )
}

export default OtroComponente
