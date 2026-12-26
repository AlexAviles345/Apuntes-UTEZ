import { useState } from 'react'
import './Semaforo.css'

function Semaforo({ text, primary }) {
    return (
        <button className={primary ? primary : 'off'}>
            {text}
        </button>
    )
}

export default Semaforo
