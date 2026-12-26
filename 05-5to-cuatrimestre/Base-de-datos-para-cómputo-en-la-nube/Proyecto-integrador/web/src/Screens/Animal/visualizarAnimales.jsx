import React, { useState, useEffect } from 'react';
import './Css/AnimalList.css';
import { useNavigate } from 'react-router-dom';
import Navbar from '../../components/Navbar';
import MainNavigation from '../../components/MainNavigation';
import Footer from '../../components/Footer';
import DeleteModal from '../../components/DeleteModal';
import apiToken from '../../request/apiToken';
import { useAuth } from '../../AuthContext';

const AnimalListApp = () => {
  const navigate = useNavigate();
  const { logout } = useAuth();

  // Estados para manejar los datos y la paginación
  const [animals, setAnimals] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  
  // Estados para búsqueda y paginación
  const [searchNombre, setSearchNombre] = useState('');
  const [currentPage, setCurrentPage] = useState(0);
  const [totalRegistros, setTotalRegistros] = useState(0);
  const [itemsPerPage] = useState(5);
  
  // Estados para el modal de eliminación
  const [deleteModalOpen, setDeleteModalOpen] = useState(false);
  const [animalToDelete, setAnimalToDelete] = useState(null);
  
  // URL base de la API
  const API_BASE_URL = '/api/animal';
  
  // Función para manejar errores de autenticación
  const handleAuthError = (error) => {
    if (error.response && (error.response.status === 401 || error.response.status === 403)) {
      alert('Tu sesión ha expirado o no tienes permiso. Por favor, inicia sesión nuevamente.');
      logout();
      navigate('/');
    }
    return error;
  };
  
  // Función para cargar datos de la API
  const fetchAnimals = async () => {
    setLoading(true);
    try {
      const response = await apiToken.get(
        `${API_BASE_URL}/paginacion?patron=${searchNombre}&offset=${currentPage * itemsPerPage}&limit=${itemsPerPage}`
      );
      
      // Actualizar estados con los datos recibidos
      setAnimals(response.data.animales || []);
      setTotalRegistros(response.data.total_registros || 0);
      setError(null);
    } catch (err) {
      console.error('Error fetching animal data:', err);
      
      handleAuthError(err);
      
      setError('Error al cargar los datos: ' + (err.response?.data?.mensaje || err.message));
      
      // Limpiar los animales en caso de error
      setAnimals([]);
      setTotalRegistros(0);
    } finally {
      setLoading(false);
    }
  };

  // Cargar datos al montar el componente y cuando cambia la página o término de búsqueda
  useEffect(() => {
    fetchAnimals();
  }, [currentPage, searchNombre]);

  // Función para manejar cambios en el input de búsqueda
  const handleSearchChange = (e) => {
    const value = e.target.value;
    setSearchNombre(value);
    setCurrentPage(0); // Resetear a primera página al cambiar la búsqueda
  };

  // Funciones para paginación
  const handlePrevPage = () => {
    setCurrentPage(prev => Math.max(0, prev - 1));
  };

  const handleNextPage = () => {
    setCurrentPage(prev => {
      const maxPage = Math.ceil(totalRegistros / itemsPerPage) - 1;
      return Math.min(maxPage, prev + 1);
    });
  };

  // Función para abrir el modal de eliminación
  const openDeleteModal = (animal) => {
    setAnimalToDelete(animal);
    setDeleteModalOpen(true);
  };

  // Función para eliminar un animal
  const handleDeleteAnimal = async () => {
    if (!animalToDelete) return;

    try {
      await apiToken.delete(`${API_BASE_URL}/delete/${animalToDelete.id}`);
      
      // Cerrar modal y actualizar lista
      setDeleteModalOpen(false);
      fetchAnimals();
    } catch (err) {
      handleAuthError(err);
      setError('Error al eliminar: ' + (err.response?.data?.mensaje || err.message));
    } finally {
      setAnimalToDelete(null);
    }
  };

  // Función para navegar a la página de agregar animal
  const handleAddAnimal = () => {
    navigate('/animal/nuevo');
  };

  // Función para ver detalles de un animal
  const handleViewAnimal = (id) => {
    navigate(`/animal/${id}`);
  };
  
  // Función para editar un animal
  const handleEditAnimal = (id) => {
    navigate(`/animal/editar/${id}`);
  };
  
  return (
    <div className="app-container">
      <Navbar />
      
      {/* Botón de agregar en la parte superior derecha */}
      <div className="top-actions-container">
        <button 
          className="add-button-top"
          onClick={handleAddAnimal}
        >
          Agregar animal
        </button>
      </div>
      
      <MainNavigation />
      
      {/* Modal de Eliminación */}
      <DeleteModal 
        isOpen={deleteModalOpen}
        onClose={() => setDeleteModalOpen(false)}
        onConfirm={handleDeleteAnimal}
        animalName={animalToDelete?.nombre}
      />
      
      <div className="content">
        <h2 className="section-header">Listado de animales</h2>
        
        <div className="search-container">
          <input 
            type="text" 
            placeholder="Buscar por nombre" 
            className="search-input" 
            value={searchNombre}
            onChange={handleSearchChange}
          />
        </div>
        
        {/* Mensajes de error o carga */}
        {error && <div className="error-message">{error}</div>}
        
        <div className="table-container">
          {loading ? (
            <div className="loading-message">Cargando datos...</div>
          ) : (
            <>
              <table className="animals-table">
                <thead>
                  <tr>
                    <th>Nombre</th>
                    <th>Especie</th>
                    <th>Nombre Científico</th>
                    <th>Acciones</th>
                  </tr>
                </thead>
                <tbody>
                  {animals.length > 0 ? (
                    animals.map((animal, index) => (
                      <tr key={animal.id} className={index % 2 === 1 ? 'row-alternate' : ''}>
                        <td>{animal.nombre}</td>
                        <td>{animal.nombreEmpecie}</td>
                        <td>{animal.nombreCientificoEspecie}</td>
                        <td>
                          <div className="action-buttons">
                            <button 
                              className="action-icon" 
                              title="Ver detalles"
                              onClick={() => handleViewAnimal(animal.id)}
                            >
                              <span className="view-icon">👁️</span>
                            </button>
                            <button 
                              className="action-icon" 
                              title="Editar"
                              onClick={() => handleEditAnimal(animal.id)}
                            >
                              <span className="edit-icon">✏️</span>
                            </button>
                            <button 
                              className="action-icon" 
                              title="Eliminar"
                              onClick={() => openDeleteModal(animal)}
                            >
                              <span className="delete-icon">🗑️</span>
                            </button>
                          </div>
                        </td>
                      </tr>
                    ))
                  ) : (
                    <tr>
                      <td colSpan="4" className="no-data-message">
                        No se encontraron animales
                      </td>
                    </tr>
                  )}
                </tbody>
              </table>
              
              {/* Controles de paginación */}
              <div className="pagination-controls">
                <div className="pagination-info">
                  Mostrando {animals.length} de {totalRegistros} registros
                </div>
                <div className="pagination-buttons">
                  <button 
                    onClick={handlePrevPage} 
                    disabled={currentPage === 0}
                    className="pagination-button"
                  >
                    Anterior
                  </button>
                  <span className="pagination-current">
                    Página {currentPage + 1} de {Math.max(1, Math.ceil(totalRegistros / itemsPerPage))}
                  </span>
                  <button 
                    onClick={handleNextPage} 
                    disabled={currentPage >= Math.ceil(totalRegistros / itemsPerPage) - 1}
                    className="pagination-button"
                  >
                    Siguiente
                  </button>
                </div>
              </div>
            </>
          )}
        </div>
      </div>
      
      <Footer />
    </div>
  );
};

export default AnimalListApp;