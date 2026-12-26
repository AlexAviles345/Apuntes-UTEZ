import { useState, useEffect } from 'react'
import './App.css'
import axios from 'axios';

function App() {
  const [posts, setPosts] = useState([])
  const [mostrarId, setMostrarId] = useState(0)

  useEffect(() => {
    axios
      .get("https://jsonplaceholder.typicode.com/pos")
      .then((response) => {
        setPosts(response.data);

      }).catch(error => {
        alert("Error al cargar publicacion");
      });
  }, []); // Se ejecuta solo una vez cuando se monta el componente


  const mostrarDetalles = (item) => {
    // Aqui se asigna el id id una vez que se da click
    if (mostrarId === item.id) {
      setMostrarId(0)  // SI ya habia uno seleccionado, lo pone como cero
    }
    else {
      setMostrarId(item.id) // Si no habia uno, lo pone
    }
  }


  return (
    <>
      <div>

        <h3>Lista de publicaciones</h3>
        <ul>
          {
            posts.map((item, index) => (
              <div key={index}>
                <li style={{ textAlign: "left" }} onClick={() => mostrarDetalles(item)}>Post title: {item.title}</li>

                {
                  mostrarId === item.id ? // Se muestra el div dependiendo del id seleccionado
                    <div>
                      <p style={{ textAlign: "left" }}>Post user id: {item.userId}</p>
                      <p style={{ textAlign: "left" }}>Post id: {item.id}</p>
                      <p style={{ textAlign: "left" }}>Post body: {item.body}</p>
                    </div>
                    : ""
                }
              </div>
            ))
          }
        </ul>



      </div>

    </>
  )
}

export default App
