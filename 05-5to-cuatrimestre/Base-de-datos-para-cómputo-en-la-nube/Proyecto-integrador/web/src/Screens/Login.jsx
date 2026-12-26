import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../AuthContext';
import api from '../request/api';
import './Login.css';
import Navbar from '../components/Navbar';
import Footer from '../components/Footer';

const Login = () => {
  const { login, isAuthenticated } = useAuth();
  const navigate = useNavigate();
  const [correo, setCorreo] = useState('');
  const [contraseña, setContraseña] = useState('');
  const [error, setError] = useState('');
  const [showRegisterModal, setShowRegisterModal] = useState(false);
  const [nombreRegistro, setNombreRegistro] = useState('');
  const [correoRegistro, setCorreoRegistro] = useState('');
  const [contraseñaRegistro, setContraseñaRegistro] = useState('');
  const [isLoading, setIsLoading] = useState(false);

  // Redirigir si ya está autenticado
  useEffect(() => {
    if (isAuthenticated) {
      navigate('/animals');
    }
  }, [isAuthenticated, navigate]);

  // Prevenir scroll cuando el modal está abierto
  useEffect(() => {
    if (showRegisterModal) {
      document.body.style.overflow = 'hidden';
    } else {
      document.body.style.overflow = 'auto';
    }
    
    return () => {
      document.body.style.overflow = 'auto';
    };
  }, [showRegisterModal]);

  const handleSubmit = async (e) => {
    e.preventDefault();
    setIsLoading(true);
    setError('');

    try {
      const response = await api.post('/auth/login', {
        username: correo,
        password: contraseña,
      });
      
      // Si la petición es exitosa, guardar datos y redirigir
      login(response.data);
      navigate('/animals');
    } catch (err) {
      console.error('Error de inicio de sesión:', err);
      setError('Usuario no encontrado o credenciales incorrectas');
    } finally {
      setIsLoading(false);
    }
  };

  const handleRegisterSubmit = async (e) => {
    e.preventDefault();
    setIsLoading(true);

    try {
      const response = await api.post('/api/usuario/save', {
        nombre: nombreRegistro,
        correo: correoRegistro,
        contrasena: contraseñaRegistro,
      });
      
      alert(`Usuario ${response.data.nombre} registrado exitosamente.`);
      setShowRegisterModal(false);
      setNombreRegistro('');
      setCorreoRegistro('');
      setContraseñaRegistro('');
    } catch (err) {
      console.error('Error de registro:', err);
      alert('Error al registrar el usuario. Inténtalo de nuevo.');
    } finally {
      setIsLoading(false);
    }
  };

  return (
    <div className="page-container">
      <Navbar />
      
      <div className="login-container">
        <div className="login-box">
          <h2 className="login-title">Iniciar Sesión</h2>
          {error && <p className="login-error-message">{error}</p>}
          <form onSubmit={handleSubmit} className="login-form">
            <div className="login-form-group">
              <label htmlFor="correo" className="login-label">
                Correo Electrónico:
              </label>
              <input
                type="email"
                id="correo"
                value={correo}
                onChange={(e) => setCorreo(e.target.value)}
                placeholder="Ingresa tu correo"
                className="login-input"
                required
                disabled={isLoading}
              />
            </div>
            <div className="login-form-group">
              <label htmlFor="contraseña" className="login-label">
                Contraseña:
              </label>
              <input
                type="password"
                id="contraseña"
                value={contraseña}
                onChange={(e) => setContraseña(e.target.value)}
                placeholder="Ingresa tu contraseña"
                className="login-input"
                required
                disabled={isLoading}
              />
            </div>
            <button type="submit" className="login-button" disabled={isLoading}>
              {isLoading ? 'Procesando...' : 'Iniciar Sesión'}
            </button>
          </form>
        </div>
      </div>
      <Footer/>
    </div>
  );
};

export default Login;