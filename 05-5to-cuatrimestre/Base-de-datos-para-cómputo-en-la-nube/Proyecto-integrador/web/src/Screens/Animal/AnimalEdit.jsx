import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import Navbar from '../../components/Navbar';
import Footer from '../../components/Footer';
import './Css/AnimalForm.css';
import apiToken from '../../request/apiToken';
import { useAuth } from '../../AuthContext';
import { getToken } from '../../storage/AuthService';

const AnimalEdit = () => {
  const { id } = useParams(); // Obtener el ID del animal a editar
  const navigate = useNavigate();
  const { logout } = useAuth();
  
  // Estados para el formulario
  const [formData, setFormData] = useState({
    id: '',
    nombre: '',
    sexo: '',
    peso: '',
    altura: '',
    fechaNacimiento: '',
    descripcion: '',
    estado: true,
    especie: {
      id: ''
    }
  });
  
  // Estado para especies disponibles
  const [especies, setEspecies] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [selectedFile, setSelectedFile] = useState(null);
  const [previewImage, setPreviewImage] = useState(null);
  const [imageName, setImageName] = useState(''); // Estado para el nombre de la imagen
  const [imageId, setImageId] = useState(null); // Estado para guardar el ID de la imagen
  
  // Función para manejar errores de autenticación
  const handleAuthError = (error) => {
    if (error.response && (error.response.status === 401 || error.response.status === 403)) {
      alert('Tu sesión ha expirado o no tienes permiso. Por favor, inicia sesión nuevamente.');
      logout();
      navigate('/');
    }
    return error;
  };
  
  // Limpiar URL del objeto cuando el componente se desmonta
  useEffect(() => {
    return () => {
      if (previewImage && previewImage.startsWith('blob:')) {
        URL.revokeObjectURL(previewImage);
      }
    };
  }, [previewImage]);
  
  // Cargar datos del animal y especies al montar el componente
  useEffect(() => {
    const fetchData = async () => {
      try {
        // Cargar datos del animal
        const animalResponse = await apiToken.get(`/api/animal/${id}`);
        
        const animalData = animalResponse.data;
        
        // Formatear la fecha para el input date
        const fechaNacimiento = animalData.fechaNacimiento 
          ? new Date(animalData.fechaNacimiento).toISOString().split('T')[0]
          : '';
        
        // Cargar datos del formulario
        setFormData({
          id: animalData.id,
          nombre: animalData.nombre || '',
          sexo: animalData.sexo || 'M',
          peso: animalData.peso || '',
          altura: animalData.altura || '',
          fechaNacimiento: fechaNacimiento,
          descripcion: animalData.descripcion || '',
          estado: animalData.estado !== undefined ? animalData.estado : true,
          especie: {
            id: animalData.especie?.id || ''
          }
        });
        
        // Guardar el ID de la imagen si existe
        if (animalData.imagen && animalData.imagen.id) {
          setImageId(animalData.imagen.id);
        }
        
        // Intentar cargar la imagen del animal si existe
        try {
          const imageResponse = await apiToken.get(`/api/animal/get-imagen/${animalData.id}`, {
            responseType: 'blob'
          });
          
          if (imageResponse.status === 200 && imageResponse.data) {
            const imageObjectUrl = URL.createObjectURL(imageResponse.data);
            setPreviewImage(imageObjectUrl);
            
            // Obtener el nombre de la imagen desde los headers si está disponible
            const contentDisposition = imageResponse.headers['content-disposition'];
            if (contentDisposition) {
              const fileNameMatch = contentDisposition.match(/filename="(.+)"/);
              if (fileNameMatch && fileNameMatch[1]) {
                setImageName(fileNameMatch[1]);
              }
            }
          }
        } catch (imageError) {
          console.log('El animal no tiene imagen o hubo un error al cargarla:', imageError);
          setPreviewImage(null);
          setImageName('');
        }
        
        // Cargar especies
        const especiesResponse = await apiToken.get('/api/especie/all');
        setEspecies(especiesResponse.data);
        
        setLoading(false);
        setError(null);
      } catch (err) {
        console.error('Error fetching data:', err);
        
        handleAuthError(err);
        
        setError(err.response?.data?.mensaje || 'Error al cargar los datos');
        setLoading(false);
      }
    };
    
    fetchData();
  }, [id]);
  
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
    }
  };
  
  // Manejar cambio de archivo de imagen
  const handleFileChange = (e) => {
    const file = e.target.files[0];
    if (file) {
      setSelectedFile(file);
      setImageName(file.name); // Actualizar el nombre de la imagen
      
      // Limpiar la URL anterior si existe
      if (previewImage && previewImage.startsWith('blob:')) {
        URL.revokeObjectURL(previewImage);
      }
      
      // Crear URL de vista previa
      const reader = new FileReader();
      reader.onloadend = () => {
        setPreviewImage(reader.result);
      };
      reader.readAsDataURL(file);
    }
  };
  
  // Manejar el envío del formulario
  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError(null);
    
    try {
      // Crear un FormData para enviar los datos
      const formDataToSend = new FormData();
      
      // Modificar esta parte para asegurar que se incluye la referencia a la imagen existente
      const animalToSend = { ...formData };
      
      // Si existe un imageId, siempre incluirlo en los datos
      // (independientemente de si se seleccionó un nuevo archivo)
      if (imageId) {
        animalToSend.imagen = { id: imageId };
      }
      
      // Convertir los datos del formulario a JSON
      const animalInfo = JSON.stringify(animalToSend);
      formDataToSend.append('animalInfo', animalInfo);
      
      // Agregar la imagen solo si se seleccionó una nueva
      if (selectedFile) {
        formDataToSend.append('imagen', selectedFile);
      }
      
      // Cambiar el content-type para multipart/form-data
      await apiToken.put('/api/animal/update', formDataToSend, {
        headers: {
          'Content-Type': 'multipart/form-data'
        }
      });
      
      // Redireccionar a la lista de animales después de guardar
      navigate('/animales');
    } catch (err) {
      console.error('Error al actualizar:', err);
      
      handleAuthError(err);
      
      setError(err.response?.data?.mensaje || 'Error al actualizar el animal');
    } finally {
      setLoading(false);
    }
  };
  
  // Función para cancelar y volver a la lista
  const handleCancel = () => {
    navigate('/animales');
  };

  if (loading && !error) {
    return (
      <div className="animal-form-container">
        <Navbar />
        <div className="animal-form-content">
          <div className="loading-message">Cargando datos del animal...</div>
        </div>
        <Footer />
      </div>
    );
  }

  if (error && !loading) {
    return (
      <div className="animal-form-container">
        <Navbar />
        <div className="animal-form-content">
          <div className="animal-form-error">Error: {error}</div>
          <button onClick={handleCancel} className="animal-form-button cancel-button">
            Volver
          </button>
        </div>
        <Footer />
      </div>
    );
  }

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
          
          <h2 className="animal-form-title">Editar Animal</h2>
          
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
                  <label htmlFor="imagen">Imagen:</label>
                  <input
                    type="file"
                    id="imagen"
                    name="imagen"
                    onChange={handleFileChange}
                    accept="image/*"
                    className="animal-form-input"
                  />
                  {imageName && (
                    <div style={{ marginTop: '5px', fontSize: '0.9em', color: '#666' }}>
                      Archivo: {imageName}
                    </div>
                  )}
                  {previewImage ? (
                    <div className="image-preview">
                      <img 
                        src={previewImage} 
                        alt="Vista previa" 
                        style={{ 
                          maxWidth: '200px', 
                          maxHeight: '200px',
                          marginTop: '10px',
                          objectFit: 'cover',
                          borderRadius: '8px',
                          border: '1px solid #ddd'
                        }}
                        onError={(e) => {
                          console.error('Error cargando imagen previa en el elemento img');
                          console.error('URL que falló:', previewImage);
                          setPreviewImage(null);
                        }}
                        onLoad={() => {
                          console.log('Imagen cargada correctamente en el elemento img');
                        }}
                      />
                    </div>
                  ) : (
                    <div style={{ marginTop: '10px', color: '#666' }}>
                      No hay imagen cargada
                    </div>
                  )}
                </div>
              </div>
            </div>
            
            <div className="animal-form-group description-group">
              <label htmlFor="descripcion">Descripción:</label>
              <textarea
                id="descripcion"
                name="descripcion"
                value={formData.descripcion}
                onChange={handleInputChange}
                className="animal-form-textarea"
                rows="4"
              ></textarea>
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
                {loading ? 'Guardando...' : 'Guardar cambios'}
              </button>
            </div>
          </form>
        </div>
      </div>
      
      <Footer />
    </div>
  );
};

export default AnimalEdit;