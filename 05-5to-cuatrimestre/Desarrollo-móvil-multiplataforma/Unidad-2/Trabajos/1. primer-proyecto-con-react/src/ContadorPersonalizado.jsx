import { useState } from 'react'

function ContadorPersonalizado({ inicio }) {
    const [count, setCount] = useState(inicio)
    
    return <button onClick={() => setCount((count) => count + 10)}>
    count is {count}
    </button>;
}

export default ContadorPersonalizado;  // Nombre de la funcion a exportar