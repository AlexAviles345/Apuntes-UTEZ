import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom'
import './App.css'
import Perfil from './Perfil'

function App() {

  // Rutas de la aplicacion
  return (
    <>
      <Router>
        <Routes>
          <Route path='/users/:id' element={<Perfil />}></Route>
        </Routes>
      </Router>
    </>
  )
}

export default App
