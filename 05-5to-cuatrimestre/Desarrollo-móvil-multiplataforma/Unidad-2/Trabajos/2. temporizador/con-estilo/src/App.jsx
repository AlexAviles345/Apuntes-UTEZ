import { useState } from 'react'
import reactLogo from './assets/react.svg'
import logoTempo from './img/reloj.webp'
import './App.css'
// Aqui se importa el componente Timer
import React from "react";
import Timer from "./components/Timer";

function App() {
  const [count, setCount] = useState(0)

  return (
    <>
        <a href="https://vite.dev" target="_blank">
          <img src={logoTempo} className="logo" alt="Vite logo" />
        </a>
        <div>
          <></>
          <Timer initialTime={0} />
        </div>
    </>
    
  )
}

export default App
