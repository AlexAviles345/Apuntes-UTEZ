import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import Navbar from '../../components/Navbar';
import Footer from '../../components/Footer';
import apiToken from '../../request/apiToken';
import { useAuth } from '../../AuthContext';
import './Css/AnimalForm.css';

const AnimalForm = () => {
  const navigate = useNavigate();
  const { logout } = useAuth();
  
  // Estados para el formulario
  const [formData, setFormData] = useState({
    nombre: '',
    sexo: 'M',
    peso: '',
    altura: '',
    fechaNacimiento: '',
    descripcion: '',
    estado: true,
    especie: {
      id: ''
    }
  });
  
  // Estado para la imagen a subir
  const [imagen, setImagen] = useState(null);
  const [previewImage, setPreviewImage] = useState(null);
  const [imagenError, setImagenError] = useState('');
  
  // Estado para error de descripción
  const [descripcionError, setDescripcionError] = useState('');
  
  // Estados para especies disponibles y manejo de carga/errores
  const [especies, setEspecies] = useState([]);
  const [loading, setLoading] = useState(false);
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
  
  // Cargar especies al montar el componente
  useEffect(() => {
    const fetchEspecies = async () => {
      try {
        const response = await apiToken.get('/api/especie/all');
        setEspecies(response.data);
      } catch (err) {
        console.error('Error fetching especies:', err);
        handleAuthError(err);
        setError('Error al cargar las especies: ' + (err.response?.data?.mensaje || err.message));
      }
    };
    
    fetchEspecies();
  }, []);
  
  // Manejar cambios en los campos del formulario
  const handleInputChange = (e) => {
    const { name, value } = e.target;
    
    if (name === 'especieId') {
      setFormData({
        ...formData,
        especie: {
          id: value
        }
      });
    } else {
      setFormData({
        ...formData,
        [name]: value
      });
      
      // Limpiar el error de descripción si el campo ha sido llenado
      if (name === 'descripcion' && value.trim() !== '') {
        setDescripcionError('');
      }
    }
  };
  
  // Manejar cambio de imagen y mostrar vista previa
  const handleImageChange = (e) => {
    const file = e.target.files[0];
    if (file) {
      setImagen(file);
      setImagenError('');
      
      // Crear URL para vista previa de la imagen
      const reader = new FileReader();
      reader.onloadend = () => {
        setPreviewImage(reader.result);
      };
      reader.readAsDataURL(file);
    } else {
      setImagen(null);
      setPreviewImage(null);
      setImagenError('Por favor, selecciona una imagen');
    }
  };
  
  // Validar el formulario antes de enviar
  const validateForm = () => {
    let isValid = true;
    
    // Validar que se haya seleccionado una imagen
    if (!imagen) {
      setImagenError('La imagen es obligatoria');
      isValid = false;
    } else {
      setImagenError('');
    }
    
    // Validar que se haya ingresado una descripción
    if (!formData.descripcion || formData.descripcion.trim() === '') {
      setDescripcionError('La descripción es obligatoria');
      isValid = false;
    } else {
      setDescripcionError('');
    }
    
    return isValid;
  };
  
  // Manejar el envío del formulario
  const handleSubmit = async (e) => {
    e.preventDefault();
    
    // Validar formulario antes de procesar
    if (!validateForm()) {
      return;
    }
    
    setLoading(true);
    setError(null);
    
    try {
      // Crear objeto FormData para enviar los datos e imagen
      const formDataToSend = new FormData();
      
      // Convertir los datos del animal a JSON y añadirlos al FormData
      formDataToSend.append('animalInfo', JSON.stringify(formData));
      
      // Añadir la imagen
      formDataToSend.append('imagen', imagen);
      
      // Enviar la petición al servidor
      await apiToken.post('/api/animal/save', formDataToSend, {
        headers: {
          'Content-Type': 'multipart/form-data'
        }
      });
      
      // Redireccionar a la lista de animales después de guardar exitosamente
      navigate('/animals');
    } catch (err) {
      console.error('Error al guardar:', err);
      handleAuthError(err);
      setError('Error al registrar el animal: ' + (err.response?.data?.mensaje || err.message));
    } finally {
      setLoading(false);
    }
  };
  
  // Función para cancelar y volver a la lista
  const handleCancel = () => {
    navigate('/animals');
  };

  return (
    <div className="animal-form-container">
      <Navbar />
      
      <div className="animal-form-content">
        <div className="animal-form-card">
          <button 
            className="animal-form-close-btn" 
            onClick={handleCancel}
          >
            ✕
          </button>
          
          <h2 className="animal-form-title">Registrar Animal</h2>
          
          {error && <div className="animal-form-error">{error}</div>}
          
          <form onSubmit={handleSubmit} className="animal-form">
            <div className="animal-form-columns">
              <div className="animal-form-column">
                <div className="animal-form-group">
                  <label htmlFor="nombre">Nombre:</label>
                  <input
                    type="text"
                    id="nombre"
                    name="nombre"
                    value={formData.nombre}
                    onChange={handleInputChange}
                    required
                    className="animal-form-input"
                  />
                </div>
                
                <div className="animal-form-group">
                  <label htmlFor="sexo">Sexo:</label>
                  <select
                    id="sexo"
                    name="sexo"
                    value={formData.sexo}
                    onChange={handleInputChange}
                    className="animal-form-input"
                  >
                    <option value="M">M</option>
                    <option value="F">F</option>
                  </select>
                </div>
                
                <div className="animal-form-group">
                  <label htmlFor="peso">Peso (kg):</label>
                  <input
                    type="number"
                    step="0.01"
                    id="peso"
                    name="peso"
                    value={formData.peso}
                    onChange={handleInputChange}
                    required
                    className="animal-form-input"
                  />
                </div>
                
                <div className="animal-form-group">
                  <label htmlFor="altura">Altura (m):</label>
                  <input
                    type="number"
                    step="0.01"
                    id="altura"
                    name="altura"
                    value={formData.altura}
                    onChange={handleInputChange}
                    required
                    className="animal-form-input"
                  />
                </div>
              </div>
              
              <div className="animal-form-column">
                <div className="animal-form-group">
                  <label htmlFor="fechaNacimiento">Fecha de nacimiento:</label>
                  <input
                    type="date"
                    id="fechaNacimiento"
                    name="fechaNacimiento"
                    value={formData.fechaNacimiento}
                    onChange={handleInputChange}
                    required
                    className="animal-form-input"
                  />
                </div>
                
                <div className="animal-form-group">
                  <label htmlFor="estado">Estado:</label>
                  <select
                    id="estado"
                    name="estado"
                    value={formData.estado}
                    onChange={handleInputChange}
                    className="animal-form-input"
                  >
                    <option value={true}>Disponible</option>
                    <option value={false}>No disponible</option>
                  </select>
                </div>
                
                <div className="animal-form-group">
                  <label htmlFor="especieId">Especie:</label>
                  <select
                    id="especieId"
                    name="especieId"
                    value={formData.especie.id}
                    onChange={handleInputChange}
                    required
                    className="animal-form-input"
                  >
                    <option value="">Seleccione una especie</option>
                    {especies.map(especie => (
                      <option key={especie.id} value={especie.id}>
                        {especie.nombreComun} ({especie.nombreCientifico})
                      </option>
                    ))}
                  </select>
                </div>
                
                <div className="animal-form-group">
                  <label htmlFor="imagen">Imagen: <span className="required-field">*</span></label>
                  <input
                    type="file"
                    id="imagen"
                    name="imagen"
                    accept="image/*"
                    onChange={handleImageChange}
                    required
                    className={`animal-form-input ${imagenError ? 'input-error' : ''}`}
                  />
                  {imagenError && (
                    <div className="animal-form-error-text">{imagenError}</div>
                  )}
                  {previewImage && (
                    <div className="image-preview">
                      <img 
                        src={previewImage} 
                        alt="Vista previa" 
                        style={{ maxWidth: '100%', marginTop: '10px', borderRadius: '4px' }} 
                      />
                    </div>
                  )}
                </div>
              </div>
            </div>
            
            <div className="animal-form-group description-group">
              <label htmlFor="descripcion">Descripción: <span className="required-field">*</span></label>
              <textarea
                id="descripcion"
                name="descripcion"
                value={formData.descripcion}
                onChange={handleInputChange}
                required
                className={`animal-form-textarea ${descripcionError ? 'input-error' : ''}`}
                rows="4"
              ></textarea>
              {descripcionError && (
                <div className="animal-form-error-text">{descripcionError}</div>
              )}
            </div>
            
            <div className="animal-form-actions">
              <button 
                type="button" 
                onClick={handleCancel} 
                className="animal-form-button cancel-button"
              >
                Cancelar
              </button>
              <button 
                type="submit" 
                className="animal-form-button submit-button"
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

export default AnimalForm;