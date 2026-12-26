import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import Navbar from '../../components/Navbar';
import Footer from '../../components/Footer';
import apiToken from '../../request/apiToken';
import './Css/EspecieDetails.css';

const EspecieDetails = () => {
  const { id } = useParams(); // Get the ID from URL parameters
  const navigate = useNavigate(); // For navigation

  const [especie, setEspecie] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    const fetchEspecieDetails = async () => {
      try {
        // Fetch especie details
        const response = await apiToken.get(`/api/especie/${id}`);
        setEspecie(response.data);
        setLoading(false);
      } catch (err) {
        console.error('Error fetching especie details:', err);
        setError(err.response?.data?.message || 'Error al obtener los detalles de la especie');
        setLoading(false);
      }
    };

    fetchEspecieDetails();
  }, [id]);

  // Function to close the modal and go back
  const handleClose = () => {
    navigate('/especies'); // Navigate to the especies list
  };

  // Main render, always showing Navbar and Footer
  return (
    <div className="especie-details-container">
      <Navbar />
      
      <div className="especie-details-content">
        {loading ? (
          <div className="loading-container">Cargando...</div>
        ) : error ? (
          <div className="error-container">Error: {error}</div>
        ) : !especie ? (
          <div className="not-found-container">No se encontró la especie</div>
        ) : (
          <div className="especie-details-card">
            <button 
              className="especie-details-close-btn" 
              onClick={handleClose}
            >
              ✕
            </button>
            
            <div className="especie-details-header">
              <h2>{especie.nombreComun}</h2>
              <p className="especie-details-scientific-name">
                {especie.nombreCientifico}
              </p>
            </div>
            
            <div className="especie-details-grid">
              <div className="especie-details-grid-item">
                <span className="label">Familia</span>
                <span className="value">{especie.familia}</span>
              </div>
              <div className="especie-details-grid-item">
                <span className="label">Género</span>
                <span className="value">{especie.genero}</span>
              </div>
              <div className="especie-details-grid-item">
                <span className="label">Orden</span>
                <span className="value">{especie.orden}</span>
              </div>
              <div className="especie-details-grid-item">
                <span className="label">Esperanza de Vida</span>
                <span className="value">{especie.esperanzaVida} años</span>
              </div>
            </div>
          </div>
        )}
      </div>
      
      <Footer />
    </div>
  );
};

export default EspecieDetails;