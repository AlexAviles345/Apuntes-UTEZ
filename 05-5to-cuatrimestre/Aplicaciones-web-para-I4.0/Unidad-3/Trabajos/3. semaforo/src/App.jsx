import { useEffect, useState, useRef } from 'react'
import './App.css'
import Semaforo from './Semaforo'

const App = () => {
  const [currentLigh, setCurrentLigh] = useState("green")
  const lastLigh = useRef("green") // Guarda el anterior antes del amarillo

  useEffect(() => {
    const intervalo = setInterval(() => {
      setCurrentLigh((prevLight) => { // Se actualiza el estado de la luz

        // Si es rojo o verde, se dice que va pasar a amarillo
        if (prevLight === "green" || prevLight === "red") {
          return "yellow"
        } 
        // Si es amarillo para a alguno de los otros dos
        else if (prevLight === "yellow") {
          if (lastLigh.current === "red") {
            lastLigh.current = "green"
            return "green"
          } else {
            lastLigh.current = "red"
            return "red"
          }
        }
        return prevLight
      })
    }, 5000)

    return () => clearInterval(intervalo) // Se limpia el intervalo cuando el componente se desmonte
  }, [])

  return (
    <>
      <div>
        {/* Se les da un titulo y una clase en base al estado del currentLigh */}
        <Semaforo text={"Verde"} primary={currentLigh === "green" ? 'green' : ''} />
        <Semaforo text={"Amarillo"} primary={currentLigh === "yellow" ? 'yellow' : ''} />
        <Semaforo text={"Rojo"} primary={currentLigh === "red" ? 'red' : ''} />
      </div>
    </>
  )
}

export default App
