import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import Navbar from '../../components/Navbar';
import MainNavigation from '../../components/MainNavigation';
import Footer from '../../components/Footer';
import apiToken from '../../request/apiToken';
import { useAuth } from '../../AuthContext';
import './Css/EspeciesList.css';

const EspeciesListApp = () => {
  const navigate = useNavigate();
  const { logout } = useAuth();

  // Estados para manejar los datos
  const [especies, setEspecies] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  
  // Estados para búsqueda
  const [searchNombre, setSearchNombre] = useState('');
  const [searchEspecie, setSearchEspecie] = useState('');
  
  // Estados para paginación
  const [currentPage, setCurrentPage] = useState(1);
  const [itemsPerPage] = useState(5);
  
  // URL base de la API
  const API_BASE_URL = '/api/especie';
  

  
  // Función para cargar datos de la API
  const fetchEspecies = async () => {
    setLoading(true);
    try {
      const response = await apiToken.get(`${API_BASE_URL}/all`);
      
      setEspecies(response.data || []);
      setError(null);
    } catch (err) {
      console.error('Error fetching especies data:', err);
      
      handleAuthError(err);
      
      setError('Error al cargar los datos: ' + (err.response?.data?.mensaje || err.message));
      setEspecies([]);
    } finally {
      setLoading(false);
    }
  };

  // Cargar datos al montar el componente
  useEffect(() => {
    fetchEspecies();
  }, []);

  // Función para manejar cambios en los inputs de búsqueda
  const handleSearchNombreChange = (e) => {
    setSearchNombre(e.target.value);
    setCurrentPage(1); // Resetear a la primera página al buscar
  };

  const handleSearchEspecieChange = (e) => {
    setSearchEspecie(e.target.value);
    setCurrentPage(1); // Resetear a la primera página al buscar
  };

  // Función para navegar a la página de agregar especie
  const handleAddEspecie = () => {
    navigate('/especies/nueva');
  };

  // Función para editar una especie
  const handleEditEspecie = (id) => {
    navigate(`/especies/editar/${id}`);
  };


  // Función para filtrar especies
  const filteredEspecies = especies.filter(especie => {
    return (
      especie.nombreComun.toLowerCase().includes(searchNombre.toLowerCase()) &&
      (especie.genero?.toLowerCase().includes(searchEspecie.toLowerCase()) ||
       especie.familia?.toLowerCase().includes(searchEspecie.toLowerCase()))
    );
  });

  // Calcular índices para paginación
  const indexOfLastItem = currentPage * itemsPerPage;
  const indexOfFirstItem = indexOfLastItem - itemsPerPage;
  const currentItems = filteredEspecies.slice(indexOfFirstItem, indexOfLastItem);
  const totalPages = Math.ceil(filteredEspecies.length / itemsPerPage);

  // Funciones para manejar la paginación
  const handlePageChange = (pageNumber) => {
    setCurrentPage(pageNumber);
  };

  const handlePrevPage = () => {
    setCurrentPage(prev => Math.max(prev - 1, 1));
  };

  const handleNextPage = () => {
    setCurrentPage(prev => Math.min(prev + 1, totalPages));
  };

  return (
    <div className="app-container">
      <Navbar />
      
      {/* Botón de agregar en la parte superior derecha */}
      <div className="top-actions-container">
        <button 
          className="add-button-top"
          onClick={handleAddEspecie}
        >
          Agregar especie
        </button>
      </div>
      
      <MainNavigation />
      
      <div className="content">
        <h2 className="section-header">Listado de especies</h2>
        
        <div className="search-container">
          <input 
            type="text" 
            placeholder="Buscar por nombre" 
            className="search-input" 
            value={searchNombre}
            onChange={handleSearchNombreChange}
          />
          <input 
            type="text" 
            placeholder="Buscar por especie" 
            className="search-input" 
            value={searchEspecie}
            onChange={handleSearchEspecieChange}
          />
        </div>
        
        {/* Mensajes de error o carga */}
        {error && <div className="error-message">{error}</div>}
        
        <div className="table-container">
          {loading ? (
            <div className="loading-message">Cargando datos...</div>
          ) : (
            <>
              <table className="especies-table">
                <thead>
                  <tr>
                    <th>ID</th>
                    <th>Nombre Común</th>
                    <th>Nombre científico</th>
                    <th>Género</th>
                    <th>Familia</th>
                    <th>Acciones</th>
                  </tr>
                </thead>
                <tbody>
                  {currentItems.length > 0 ? (
                    currentItems.map((especie, index) => (
                      <tr key={especie.id} className={index % 2 === 1 ? 'row-alternate' : ''}>
                        <td>{indexOfFirstItem + index + 1}</td>
                        <td>{especie.nombreComun}</td>
                        <td>{especie.nombreCientifico}</td>
                        <td>{especie.genero || '-'}</td>
                        <td>{especie.familia || '-'}</td>
                        <td>
                          <div className="action-buttons">
                            <button 
                              className="action-icon" 
                              title="Ver detalles"
                              onClick={() => navigate(`/especies/${especie.id}`)}
                            >
                              <span className="view-icon">👁️</span>
                            </button>
                            <button 
                              className="action-icon" 
                              title="Editar"
                              onClick={() => handleEditEspecie(especie.id)}
                            >
                              <span className="edit-icon">✏️</span>
                            </button>
                          </div>
                        </td>
                      </tr>
                    ))
                  ) : (
                    <tr>
                      <td colSpan="6" className="no-data-message">
                        No se encontraron especies
                      </td>
                    </tr>
                  )}
                </tbody>
              </table>
              

                <div className="pagination-controls">
                  <div className="pagination-info">
                    Mostrando {indexOfFirstItem + 1} a {Math.min(indexOfLastItem, filteredEspecies.length)} de {filteredEspecies.length} registros
                  </div>
                  <div className="pagination-buttons">
                    <button 
                      onClick={handlePrevPage} 
                      disabled={currentPage === 1}
                      className="pagination-button"
                    >
                      Anterior
                    </button>
                    <span className="pagination-current">
                      Página {currentPage} de {totalPages}
                    </span>
                    <button 
                      onClick={handleNextPage} 
                      disabled={currentPage === totalPages}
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

export default EspeciesListApp;