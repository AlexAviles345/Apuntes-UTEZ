import { useState, useEffect } from 'react';
import './App.css';
import axios from 'axios';

function App() {
  const [cargando, setCargando] = useState(false);
  const [user, setUsuario] = useState(null);

  async function cargarUsuario() {
    setCargando(true);  // Establecer cargando a true antes de la solicitud
    axios
      .get("https://randomuser.me/api/")
      .then((response) => {
        console.log(response.data.results[0]);
        setUsuario(response.data.results[0]);
        setCargando(false);
      }).catch(error =>{
        alert("Error al cargar usuario");
      });
  }

  useEffect(() => {
    cargarUsuario();
  }, []); // Se ejecuta solo una vez cuando se monta el componente

  const datos = (
    <div>
      <button onClick={cargarUsuario}>Cargar nuevos usuarios</button>
      <p>Nombre: {user?.name?.title} {user?.name?.first} {user?.name?.last}</p>
      <p>Correo electronico: {user?.email}</p>
      <img src={user?.picture?.medium} alt="Imagen" />
    </div>
  );

  return (
    <div>
      {cargando && <p>Cargando...</p>}
      {user && datos}
    </div>
  );
}

export default App;
