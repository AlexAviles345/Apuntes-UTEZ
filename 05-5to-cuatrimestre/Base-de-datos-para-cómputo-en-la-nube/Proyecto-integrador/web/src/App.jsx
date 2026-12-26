import React from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import Login from './Screens/Login';
import PrivateRoute from './components/PrivateRoute';
import AnimalListApp from './Screens/Animal/visualizarAnimales';
import AnimalForm from './Screens/Animal/AnimalForm';
import AnimalDetails from './Screens/Animal/AnimalDetails';
import AnimalEdit from './Screens/Animal/AnimalEdit';
import EspeciesListApp from './Screens/Especies/EspeciesListApp';
import EspecieForm from './Screens/Especies/EspecieForm';
import EspecieDetails from './Screens/Especies/EspecieDetails';
import EspecieEdit from './Screens/Especies/EspecieEdit';
import UserRegister from './Screens/Usuarios/UserRegister';
import UsuariosListApp from './Screens/Usuarios/UsuariosListApp';
import ChangePassword from './Screens/Usuarios/ChangePassword';

import { AuthProvider } from './AuthContext';

function App() {
  return (
    <AuthProvider>
      <Router>
        <Routes>
          {/* Ruta pública */}
          <Route path="/" element={<Login/>} />

          {/* Rutas protegidas */}
          <Route element={<PrivateRoute />}>
            {/* Rutas de Animales */}
            <Route path="/animals" element={<AnimalListApp />} />
            <Route path="/animal/nuevo" element={<AnimalForm />} />
            <Route path="/animal/:id" element={<AnimalDetails />} />
            <Route path="/animal/editar/:id" element={<AnimalEdit />} />

            {/* Rutas de Especies */}
            <Route path="/especies" element={<EspeciesListApp />} />
            <Route path="/especies/nueva" element={<EspecieForm />} />
            <Route path="/especies/editar/:id" element={<EspecieEdit />} />
            <Route path="/especies/:id" element={<EspecieDetails />} />

            {/* Ruta de Usuarios */}
            <Route path="/usuarios" element={<UsuariosListApp/>} />
            <Route path="/registro" element={<UserRegister/>} />

            {/* Ruta de configuracion */}
            <Route path="/configuracion" element={<ChangePassword/>} />
          </Route>

          {/* Ruta de fallback para cualquier ruta no definida */}
          <Route path="*" element={<Navigate to="/" replace />} />
        </Routes>
      </Router>
    </AuthProvider>
  );
}

export default App;