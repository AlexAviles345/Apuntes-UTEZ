import { useState } from 'react'
import './App.css'

function App() {
  const [count, setCount] = useState(0)


  // Este ya funca
  const iniciarCuenta5 = () => {
    setInterval( () => { 
      setCount((count) => count + 1) // Recibe count y lo aumenta
    } , 1000); // Lo hace cada un segundo
  }

  
  return (
    <>
      <h2>CONTADOR</h2>
      <p>{count}</p>
      <button onClick={iniciarCuenta5}>Iniciar</button>
    </>
  )
}

export default App
