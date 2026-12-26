import { useState } from 'react'
import './App.css'

function App() {
  const [logged, setLogger] = useState(false)

  const elementFalse = <p>Esto aparecera cuando sea falso</p>
  const elementTrue = <p>Esto aparecera cuando sea verdadero</p>

  return (
    <div>
      {logged ? elementTrue : elementFalse} {/* Operador ternario */}
    </div>
  )
}

export default App
