import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import Navbar from '../../components/Navbar';
import Footer from '../../components/Footer';
import apiToken from '../../request/apiToken';
import { useAuth } from '../../AuthContext';
import './css/EspecieForm.css';

const EspecieEdit = () => {
  const { id } = useParams(); // Obtener el ID de la especie a editar
  const navigate = useNavigate();
  const { logout } = useAuth();
  
  const [formData, setFormData] = useState({
    id: '',
    nombreComun: '',
    nombreCientifico: '',
    genero: '',
    familia: '',
    orden: '',
    esperanzaVida: ''
  });
  
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  
  // Función para manejar errores de autenticación
  const handleAuthError = (error) => {
    if (error.response && (error.response.status === 401 || error.response.status === 403)) {
      alert('Tu sesión ha expirado o no tienes permiso. Por favor, inicia sesión nuevamente.');
      logout();
      navigate('/');
    }
    return error;
  };
  
  // Cargar datos de la especie al montar el componente
  useEffect(() => {
    const fetchEspecieData = async () => {
      try {
        // Cargar datos de la especie
        const response = await apiToken.get(`/api/especie/${id}`);
        const especieData = response.data;
        
        // Cargar datos en el formulario
        setFormData({
          id: especieData.id,
          nombreComun: especieData.nombreComun || '',
          nombreCientifico: especieData.nombreCientifico || '',
          genero: especieData.genero || '',
          familia: especieData.familia || '',
          orden: especieData.orden || '',
          esperanzaVida: especieData.esperanzaVida || ''
        });
        
        setLoading(false);
        setError(null);
      } catch (err) {
        console.error('Error fetching especie data:', err);
        handleAuthError(err);
        setError(err.response?.data?.mensaje || 'Error al cargar los datos de la especie');
        setLoading(false);
      }
    };
    
    fetchEspecieData();
  }, [id]);
  
  // Manejar cambios en los campos del formulario
  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setFormData({
      ...formData,
      [name]: name === 'esperanzaVida' ? Number(value) : value
    });
  };
  
  // Manejar el envío del formulario
  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError(null);
    
    try {
      await apiToken.put('/api/especie/update', formData);
      navigate('/especies');
    } catch (err) {
      console.error('Error al actualizar:', err);
      handleAuthError(err);
      setError(err.response?.data?.mensaje || 'Error al actualizar la especie');
    } finally {
      setLoading(false);
    }
  };
  
  // Función para cancelar y volver a la lista
  const handleCancel = () => {
    navigate('/especies');
  };
  
  if (loading && !error) {
    return (
      <div className="especie-form-container">
        <Navbar />
        <div className="especie-form-content">
          <div className="loading-message">Cargando datos de la especie...</div>
        </div>
        <Footer />
      </div>
    );
  }
  
  if (error && !loading) {
    return (
      <div className="especie-form-container">
        <Navbar />
        <div className="especie-form-content">
          <div className="especie-form-error">Error: {error}</div>
          <button onClick={handleCancel} className="especie-form-button cancel-button">
            Volver
          </button>
        </div>
        <Footer />
      </div>
    );
  }
  
  return (
    <div className="especie-form-container">
      <Navbar />
      
      <div className="especie-form-content">
        <div className="especie-form-card">
          <button 
            className="especie-form-close-btn" 
            onClick={handleCancel}
          >
            ✕
          </button>
          
          <h2 className="especie-form-title">Editar Especie</h2>
          
          {error && <div className="especie-form-error">{error}</div>}
          
          <form onSubmit={handleSubmit} className="especie-form">
            <div className="especie-form-columns">
              <div className="especie-form-column">
                <div className="especie-form-group">
                  <label htmlFor="nombreComun">Nombre Común:</label>
                  <input
                    type="text"
                    id="nombreComun"
                    name="nombreComun"
                    value={formData.nombreComun}
                    onChange={handleInputChange}
                    required
                    className="especie-form-input"
                  />
                </div>
                
                <div className="especie-form-group">
                  <label htmlFor="nombreCientifico">Nombre Científico:</label>
                  <input
                    type="text"
                    id="nombreCientifico"
                    name="nombreCientifico"
                    value={formData.nombreCientifico}
                    onChange={handleInputChange}
                    required
                    className="especie-form-input"
                  />
                </div>
                
                <div className="especie-form-group">
                  <label htmlFor="genero">Género:</label>
                  <input
                    type="text"
                    id="genero"
                    name="genero"
                    value={formData.genero}
                    onChange={handleInputChange}
                    required
                    className="especie-form-input"
                  />
                </div>
              </div>
              
              <div className="especie-form-column">
                <div className="especie-form-group">
                  <label htmlFor="familia">Familia:</label>
                  <input
                    type="text"
                    id="familia"
                    name="familia"
                    value={formData.familia}
                    onChange={handleInputChange}
                    required
                    className="especie-form-input"
                  />
                </div>
                
                <div className="especie-form-group">
                  <label htmlFor="orden">Orden:</label>
                  <input
                    type="text"
                    id="orden"
                    name="orden"
                    value={formData.orden}
                    onChange={handleInputChange}
                    required
                    className="especie-form-input"
                  />
                </div>
                
                <div className="especie-form-group">
                  <label htmlFor="esperanzaVida">Esperanza de Vida (años):</label>
                  <input
                    type="number"
                    id="esperanzaVida"
                    name="esperanzaVida"
                    value={formData.esperanzaVida}
                    onChange={handleInputChange}
                    required
                    className="especie-form-input"
                    min="1"
                  />
                </div>
              </div>
            </div>
            
            <div className="especie-form-actions">
              <button 
                type="button" 
                onClick={handleCancel} 
                className="especie-form-button cancel-button"
              >
                Cancelar
              </button>
              <button 
                type="submit" 
                className="especie-form-button submit-button"
                disabled={loading}
              >
                {loading ? 'Actualizando...' : 'Actualizar'}
              </button>
            </div>
          </form>
        </div>
      </div>
      
      <Footer />
    </div>
  );
};

export default EspecieEdit;