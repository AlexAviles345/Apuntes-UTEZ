import { useEffect, useState } from 'react'
import './App.css'
import axios from 'axios'

function App() {
  const [count, setCount] = useState(0)
  const[data, setData] = useState("")

  useEffect( () =>{
    axios
    .get("https://jsonplaceholder.typicode.com/comments")
    .then( (response) => { // .then utiliza los datos hasta que se carguen
      console.log(response.data)
      setData(response.data[0].email)
    } )
  }, [count] ) // Hace que ejecute la funcion cada vez que se actualiza count

  return (
    <div>
      Hola Bienvenido:
      <h1>Email: {data}</h1>
      <button onClick={()=>setCount(count + 1)}>{count} Update</button>
    </div>
  )
}

export default App
