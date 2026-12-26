import { useState, useEffect } from 'react';
import { useNavigate, useParams } from 'react-router-dom'
import axios from 'axios';
import './App.css'

function Perfil() {
  const [persona, setPersona] = useState({});
  let navigate = useNavigate()
  let { id } = useParams();

  useEffect(() => {
    axios
      .get(`https://jsonplaceholder.typicode.com/users/${id}`)
      .then((response) => {
        console.log(response.data);
        setPersona(response.data);

      }).catch(error => {
        alert("Error al cargar usuario");
      });
  }, []); // Se ejecuta solo una vez cuando se monta el componente

  // Rutas de la aplicacion
  return (
    <div>
      <p><strong>Name: </strong>{persona.name}</p>
      <p><strong>Username: </strong>{persona.username}</p>
      <p><strong>Email: </strong>{persona.email}</p>
      <p><strong>Phone: </strong>{persona.phone}</p>
      <p><strong>Website: </strong>{persona.website}</p>
    </div>
  )
}

export default Perfil
