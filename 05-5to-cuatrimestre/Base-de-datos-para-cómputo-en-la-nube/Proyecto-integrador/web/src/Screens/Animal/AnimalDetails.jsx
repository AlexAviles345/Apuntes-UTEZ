import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import Navbar from '../../components/Navbar';
import Footer from '../../components/Footer';
import apiToken from '../../request/apiToken';
import './Css/AnimalDetails.css';

const AnimalDetails = () => {
  const { id } = useParams(); // Get the ID from URL parameters
  const navigate = useNavigate(); // For navigation

  const [animal, setAnimal] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [animalImage, setAnimalImage] = useState(null);

  useEffect(() => {
    const fetchAnimalDetails = async () => {
      try {
        // Fetch animal details
        const response = await apiToken.get(`/api/animal/${id}`);
        setAnimal(response.data);

        // Fetch animal image if available
        try {
          const imageResponse = await apiToken.get(`/api/animal/get-imagen/${id}`, {
            responseType: 'blob' // Important for getting image data
          });

          // Create a URL for the image blob
          const imageUrl = URL.createObjectURL(imageResponse.data);
          setAnimalImage(imageUrl);
        } catch (imageError) {
          console.warn('No image found for this animal', imageError);
          // Not critical, we'll use placeholder or skip image
        }

        setLoading(false);
      } catch (err) {
        console.error('Error fetching animal details:', err);
        setError(err.response?.data?.message || 'Error al obtener los detalles del animal');
        setLoading(false);
      }
    };

    fetchAnimalDetails();

    // Cleanup function to revoke object URL
    return () => {
      if (animalImage) {
        URL.revokeObjectURL(animalImage);
      }
    };
  }, [id]);

  // Function to close the modal and go back
  const handleClose = () => {
    navigate(-1); // Navigate to the previous page
  };

  // Main render, always showing Navbar and Footer
  return (
    <div className="animal-details-container">
      <Navbar />

      <div className="animal-details-content">
        {loading ? (
          <div className="loading-container">Cargando...</div>
        ) : error ? (
          <div className="error-container">Error: {error}</div>
        ) : !animal ? (
          <div className="not-found-container">No se encontró el animal</div>
        ) : (
          <div className="animal-details-card">
            <button
              className="animal-details-close-btn"
              onClick={handleClose}
            >
              ✕
            </button>

            <div className="animal-details-image-container">
              <img
                src={animalImage || '/placeholder-animal.jpg'}
                alt={animal.nombre}
                className="animal-details-image"
              />
            </div>

            <div className="animal-details-info">
              <div className="animal-details-header">
                <h2>{animal.nombre}</h2>
                <p className="animal-details-family">
                  Familia: {animal.especie?.nombreComun || 'No especificada'}
                </p>
              </div>

              <div className="animal-details-grid">
                <div className="animal-details-grid-item">
                  <span className="label">Sexo</span>
                  <span className="value">{animal.sexo === 'M' ? 'Masculino' : 'Femenino'}</span>
                </div>
                <div className="animal-details-grid-item">
                  <span className="label">Peso</span>
                  <span className="value">{animal.peso} kg</span>
                </div>
                <div className="animal-details-grid-item">
                  <span className="label">Altura</span>
                  <span className="value">{animal.altura} m</span>
                </div>
                <div className="animal-details-grid-item">
                  <span className="label">Fecha de nacimiento</span>
                  <span className="value">
                    {new Date(animal.fechaNacimiento).toLocaleDateString()}
                  </span>
                </div>
                <div className="animal-details-grid-item">
                  <span className="label">Estado</span>
                  <span className="value">
                    {animal.estado ? 'Disponible' : 'No disponible'}
                  </span>
                </div>
                <div className="animal-details-grid-item">
                  <span className="label">Especie</span>
                  <span className="value">
                    {(animal.especie?.nombreCientifico || animal.especie?.nombreComun)
                      ? `${animal.especie?.nombreCientifico || ''} ${animal.especie?.nombreComun || ''}`.trim()
                      : 'No especificado'}
                  </span>                </div>
              </div>

              {animal.descripcion && (
                <div className="animal-details-description">
                  <h3>Descripción</h3>
                  <p>{(animal.descripcion === "" || animal.descripcion === null) ? "Sin descripción" : animal.descripcion}</p>
                  </div>
              )}
            </div>
          </div>
        )}
      </div>

      <Footer />
    </div>
  );
};

export default AnimalDetails;