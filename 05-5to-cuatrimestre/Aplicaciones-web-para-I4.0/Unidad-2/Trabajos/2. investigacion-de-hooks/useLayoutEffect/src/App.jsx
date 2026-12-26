import { useRef, useLayoutEffect, useState } from 'react'

const App = () => {
  const [state, setState] = useState()

  const printDate = () => {
    //La función hará algo muy sencillo, imprime en pantalla la fecha actual
    setState(new Date().toTimeString())
  }

  useLayoutEffect(() => {
    //Al agregarlos con LayoutEffect nos aseguramos que los manejadores de eventos
    //estén disponibles una vez el boton sea mostrado
    buttonRef.current.addEventListener("click", printDate)

    return () => buttonRef.current.removeEventListener("click", printDate)
    // En este caso agregarás la función de limpiado para remover el eventlistener 
    // una vez desaparezca el componente
  }, [])

  const buttonRef = useRef(null)

  return (
    <div>
      <h1>{state}</h1>
      <button ref={buttonRef}> Check date button</button>
    </div>
  )
}
export default App;
