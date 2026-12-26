import { useState, useRef, useEffect } from 'react'
import './App.css'
import axios from 'axios'

function App() {
  const [users, setUsers] = useState([])
  const [usuariosFiltrados, setUsuariosFiltrados] = useState([])
  const inputRef = useRef(null)

  // Se manda a llamar todos los datos de la API
  useEffect(()=>{ 
    axios
    .get("https://jsonplaceholder.typicode.com/users")
    .then(response=>{
      setUsers(response.data)
      setUsuariosFiltrados(response.data)
    })
  },[])

  const buscar = () => {
    // Se obtiene el valor del input
    const buscado = inputRef.current.value;

    // Se obtiene el valor del input
    const filtrados = users.filter(user => user.name.startsWith(buscado)) 
    setUsuariosFiltrados(filtrados) // Se ponen los filtrados
  }

  return (
    <>
      <label>Buscar: </label>
      <input type="text" ref={inputRef} onChange={buscar} />
     
      <h1>Usuarios</h1>
      <ul>
        {usuariosFiltrados.map(user => (
          <p key={user.id}>{user.name}</p>
        ))}
      </ul>
    </>
  )
}

export default App
