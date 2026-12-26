import React, { useState, useRef } from "react";

const Timer = ({ initialTime }) => {
    // [GETTER, SETTER] = funcion(INICIALIZACION)
  const [time, setTime] = useState(initialTime);
  const [isRunning, setIsRunning] = useState(false);
  const intervalRef = useRef(null);

  const startTimer = () => {
    if (!isRunning) {
      setIsRunning(true);
      const interval = setInterval(() => {
        setTime((prevTime) => prevTime + 1);
      }, 1000);
      // Guardar la referencia del intervalo (para detenerlo después)
      intervalRef.current = interval;
    }
  };

  const stopTimer = () => {
    setIsRunning(false);
    clearInterval(intervalRef.current);
  };

  return (
    <div>
      <h1>Temporizador mejorado</h1>
      <p class= "contador" >Tiempo: {time} segundos</p>
      <button onClick={startTimer} disabled={isRunning}>Iniciar</button>
      <button onClick={stopTimer} disabled={!isRunning}>Detener</button>
    </div>
  );
};

export default Timer;