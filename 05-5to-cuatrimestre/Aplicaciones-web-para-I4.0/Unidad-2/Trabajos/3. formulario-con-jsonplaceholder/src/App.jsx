import { useEffect, useRef, useState } from 'react'
import './App.css'
import axios from 'axios'

function App() {
  // Datos
  const passwordRef = useRef(null);
  const [datos, setDatos] = useState({}) // Para capturar los datos de la API
  const [logeado, setLogeado] = useState(false) // Para provocar la renderizacion
  const contraseña = "contraseña"; // contraseña establecida

  const handleForm = (e) => {
    e.preventDefault();

    // Aqui se valida la contraseña
    if (passwordRef.current.value === contraseña) {

      // Solicita los datos a la API
      axios
        .get("https://jsonplaceholder.typicode.com/users")
        .then((response) => { // .then utiliza los datos hasta que se carguen
          setDatos(response.data[0]);
        })

        // Se cambia de estado y provoca la renderizacio
        setLogeado(true);
    }
    else {
      alert("La contraseña es incorrecta")
    }
  }


  return (
    <div>
      {!logeado ?

        <form onSubmit={handleForm}>
          <input type='password' placeholder='pass' ref={passwordRef}></input >
          <input type='submit' value={"login"} ></input >
        </form>

        :

        <div>
          <p>Id: {datos.id}</p>
          <p>Name: {datos.name}</p>
          <p>Username: {datos.username}</p>
          <p>Email: {datos.email}</p>
        </div>
      }

    </div>
  )
}

export default App
