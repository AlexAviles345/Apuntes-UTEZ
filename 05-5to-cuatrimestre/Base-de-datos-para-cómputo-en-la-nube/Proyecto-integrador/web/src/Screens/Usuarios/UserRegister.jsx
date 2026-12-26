import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import Navbar from '../../components/Navbar';
import Footer from '../../components/Footer';
import apiToken from '../../request/apiToken';
import './Css/UserRegister.css';

const UserRegister = () => {
  const navigate = useNavigate();
  
  const [formData, setFormData] = useState({
    nombre: '',
    correo: '',
    contrasena: '',
    confirmarContrasena: ''
  });
  
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  
  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setFormData({
      ...formData,
      [name]: value
    });
  };
  
  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError(null);
    
    // Validar que las contraseñas coincidan
    if (formData.contrasena !== formData.confirmarContrasena) {
      setError('Las contraseñas no coinciden');
      setLoading(false);
      return;
    }
    
    // Crear objeto para enviar a la API (sin confirmarContrasena)
    const usuarioData = {
      nombre: formData.nombre,
      correo: formData.correo,
      contrasena: formData.contrasena
    };
    
    try {
      await apiToken.post('/api/usuario/save', usuarioData);
      // Redireccionar a login después de registro exitoso
      navigate('/usuarios');
    } catch (err) {
      console.error('Error al registrar usuario:', err);
      setError(err.response?.data?.mensaje || 'Error al registrar el usuario');
    } finally {
      setLoading(false);
    }
  };
  
  const handleCancel = () => {
    navigate('/usuarios');
  };
  
  return (
    <div className="user-register-container">
      <Navbar />
      
      <div className="user-register-content">
        <div className="user-register-card">
          <button 
            className="user-register-close-btn" 
            onClick={handleCancel}
          >
            ✕
          </button>
          
          <h2 className="user-register-title">Registro de Usuario</h2>
          
          {error && <div className="user-register-error">{error}</div>}
          
          <form onSubmit={handleSubmit} className="user-register-form">
            <div className="user-register-columns">
              <div className="user-register-column">
                <div className="user-register-group">
                  <label htmlFor="nombre">Nombre:</label>
                  <input
                    type="text"
                    id="nombre"
                    name="nombre"
                    value={formData.nombre}
                    onChange={handleInputChange}
                    required
                    className="user-register-input"
                    placeholder="Ingrese su nombre"
                  />
                </div>
                
                <div className="user-register-group">
                  <label htmlFor="correo">Correo electrónico:</label>
                  <input
                    type="email"
                    id="correo"
                    name="correo"
                    value={formData.correo}
                    onChange={handleInputChange}
                    required
                    className="user-register-input"
                    placeholder="ejemplo@correo.com"
                  />
                </div>
              </div>
              
              <div className="user-register-column">
                <div className="user-register-group">
                  <label htmlFor="contrasena">Contraseña:</label>
                  <input
                    type="password"
                    id="contrasena"
                    name="contrasena"
                    value={formData.contrasena}
                    onChange={handleInputChange}
                    required
                    className="user-register-input"
                    placeholder="Ingrese su contraseña"
                  />
                </div>
                
                <div className="user-register-group">
                  <label htmlFor="confirmarContrasena">Confirmar contraseña:</label>
                  <input
                    type="password"
                    id="confirmarContrasena"
                    name="confirmarContrasena"
                    value={formData.confirmarContrasena}
                    onChange={handleInputChange}
                    required
                    className="user-register-input"
                    placeholder="Vuelva a ingresar su contraseña"
                  />
                </div>
              </div>
            </div>
            
            <div className="user-register-actions">
              <button 
                type="button" 
                onClick={handleCancel} 
                className="user-register-button cancel-button"
              >
                Cancelar
              </button>
              <button 
                type="submit" 
                className="user-register-button submit-button"
                disabled={loading}
              >
                {loading ? 'Registrando...' : 'Registrar'}
              </button>
            </div>
          </form>
        </div>
      </div>
      
      <Footer />
    </div>
  );
};

export default UserRegister;