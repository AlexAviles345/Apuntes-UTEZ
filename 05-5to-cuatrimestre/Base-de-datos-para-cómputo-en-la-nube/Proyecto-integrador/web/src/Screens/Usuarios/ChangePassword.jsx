import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import Navbar from '../../components/Navbar';
import MainNavigation from '../../components/MainNavigation';
import Footer from '../../components/Footer';
import apiToken from '../../request/apiToken';
import { useAuth } from '../../AuthContext';
import { getInfoUser } from '../../storage/AuthService';
import './css/ChangePassword.css';

const ChangePassword = () => {
  const navigate = useNavigate();
  const { logout } = useAuth();
  
  const [userId, setUserId] = useState('');
  const [userData, setUserData] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [successMessage, setSuccessMessage] = useState('');
  
  const [formData, setFormData] = useState({
    id: '',
    nombre: '',
    correo: '',
    contrasena: '',
    confirmarContrasena: ''
  });
  
  // Función para manejar errores de autenticación
  const handleAuthError = (error) => {
    if (error.response && (error.response.status === 401 || error.response.status === 403)) {
      alert('Tu sesión ha expirado o no tienes permiso. Por favor, inicia sesión nuevamente.');
      logout();
      navigate('/');
    }
    return error;
  };
  
  // Obtener información del usuario actual
  useEffect(() => {
    const fetchUserData = async () => {
      try {
        // Obtener el ID del usuario actual del storage
        const storedUser = getInfoUser();
        if (!storedUser || !storedUser.id) {
          throw new Error('No se pudo obtener la información del usuario.');
        }
        
        setUserId(storedUser.id);
        
        // Obtener los datos del usuario de la API
        const response = await apiToken.get(`/api/usuario/${storedUser.id}`);
        setUserData(response.data);
        
        // Actualizar el formulario con los datos del usuario (excepto la contraseña)
        setFormData({
          id: response.data.id,
          nombre: response.data.nombre || '',
          correo: response.data.correo || '',
          contrasena: '',
          confirmarContrasena: ''
        });
        
        setLoading(false);
      } catch (err) {
        console.error('Error al obtener datos del usuario:', err);
        handleAuthError(err);
        setError('Error al obtener datos del usuario: ' + (err.response?.data?.mensaje || err.message));
        setLoading(false);
      }
    };
    
    fetchUserData();
  }, []);
  
  // Manejar cambios en los campos del formulario
  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setFormData({
      ...formData,
      [name]: value
    });
  };
  
  // Manejar el envío del formulario
  const handleSubmit = async (e) => {
    e.preventDefault();
    setError(null);
    setSuccessMessage('');
    
    // Validar que las contraseñas coincidan
    if (formData.contrasena !== formData.confirmarContrasena) {
      setError('Las contraseñas no coinciden');
      return;
    }
    
    // Validar que la contraseña no esté vacía
    if (!formData.contrasena.trim()) {
      setError('La contraseña no puede estar vacía');
      return;
    }
    
    setLoading(true);
    
    try {
      // Crear el objeto de usuario a actualizar
      const userToUpdate = {
        id: formData.id,
        nombre: formData.nombre,
        correo: formData.correo,
        contrasena: formData.contrasena
      };
      
      // Enviar la actualización a la API
      await apiToken.put('/api/usuario/update', userToUpdate);
      
      setSuccessMessage('¡Contraseña actualizada correctamente!');
      
      // Limpiar campos de contraseña
      setFormData({
        ...formData,
        contrasena: '',
        confirmarContrasena: ''
      });
    } catch (err) {
      console.error('Error al actualizar contraseña:', err);
      handleAuthError(err);
      setError('Error al actualizar la contraseña: ' + (err.response?.data?.mensaje || err.message));
    } finally {
      setLoading(false);
    }
  };
  
  if (loading && !userData) {
    return (
      <div className="app-container">
        <Navbar />
        <MainNavigation />
        <div className="content">
          <div className="loading-message">Cargando datos...</div>
        </div>
        <Footer />
      </div>
    );
  }
  
  return (
    <div className="app-container">
      <Navbar />
      <MainNavigation />
      
      <div className="content">
        <div className="change-password-container">
          <div className="change-password-card">
            <h2 className="section-header">Cambiar Contraseña</h2>
            
            {error && <div className="error-message">{error}</div>}
            {successMessage && <div className="success-message">{successMessage}</div>}
            
            <form onSubmit={handleSubmit} className="change-password-form">
              <div className="form-group">
                <label>Nombre:</label>
                <div className="user-info-text">{formData.nombre}</div>
              </div>
              
              <div className="form-group">
                <label>Correo electrónico:</label>
                <div className="user-info-text">{formData.correo}</div>
              </div>
              
              <div className="form-group">
                <label htmlFor="contrasena">Nueva contraseña:</label>
                <input
                  type="password"
                  id="contrasena"
                  name="contrasena"
                  value={formData.contrasena}
                  onChange={handleInputChange}
                  className="form-input"
                  required
                />
              </div>
              
              <div className="form-group">
                <label htmlFor="confirmarContrasena">Confirmar nueva contraseña:</label>
                <input
                  type="password"
                  id="confirmarContrasena"
                  name="confirmarContrasena"
                  value={formData.confirmarContrasena}
                  onChange={handleInputChange}
                  className="form-input"
                  required
                />
              </div>
              
              <div className="form-actions">
                <button
                  type="submit"
                  className="submit-button"
                  disabled={loading}
                >
                  {loading ? 'Actualizando...' : 'Actualizar Contraseña'}
                </button>
              </div>
            </form>
          </div>
        </div>
      </div>
      
      <Footer />
    </div>
  );
};

export default ChangePassword;