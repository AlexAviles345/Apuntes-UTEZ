import { useState } from 'react'
import './App.css'
import UserCard from './UserCard'

function App() {
  const [count, setCount] = useState(0)

  // La función recibe el valor más reciente y devuelve el nuevo
  const sumarUno = () => {
    setCount((actual) => actual + 1)
  }

  // Suma 5 porque cada llamada parte del valor que dejó la anterior.
  // Con setCount(count + 1) solo sumaría 1.
  const sumarCinco = () => {
    sumarUno()
    sumarUno()
    sumarUno()
    sumarUno()
    sumarUno()
  }

  return (
    <div>
      <h1>Contador: {count}</h1>
      <button onClick={sumarUno}>+1</button>
      <button onClick={sumarCinco}>+5</button>

      {/* name y score son props. Lo que va entre las etiquetas es children */}
      <UserCard name="María" score={79} />
      <UserCard name="Juan" score={89}>
        <button>Actualizar</button>
      </UserCard>
    </div>
  )
}

export default App
