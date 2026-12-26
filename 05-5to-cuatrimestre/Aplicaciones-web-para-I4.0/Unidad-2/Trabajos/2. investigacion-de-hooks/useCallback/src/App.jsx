import { useState, useCallback } from "react";

function App() {
  const [count, setCount] = useState(0);

  // Memoriza la función para evitar que se redefina en cada render
  const handleIncrement = useCallback(() => {
    setCount((prevCount) => prevCount + 1);
  }, []);

  return (
    <div>
      <h2>Contador: {count}</h2>
      <button onClick={handleIncrement}>➕ Incrementar</button>
    </div>
  );
}

export default App;
