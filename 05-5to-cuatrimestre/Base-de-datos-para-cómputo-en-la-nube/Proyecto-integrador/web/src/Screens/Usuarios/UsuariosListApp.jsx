import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import Navbar from '../../components/Navbar';
import MainNavigation from '../../components/MainNavigation';
import Footer from '../../components/Footer';
import DeleteModal from '../../components/DeleteModal';
import apiToken from '../../request/apiToken';
import { useAuth } from '../../AuthContext';
import { getInfoUser } from '../../storage/AuthService';
import './Css/UsuariosList.css';

const UsuariosListApp = () => {
  const navigate = useNavigate();
  const { logout } = useAuth();
  const [currentUserId, setCurrentUserId] = useState(null);

  // Estados para manejar los datos
  const [usuarios, setUsuarios] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  
  // Estados para búsqueda
  const [searchNombre, setSearchNombre] = useState('');
  const [searchCorreo, setSearchCorreo] = useState('');
  
  // Estados para paginación
  const [currentPage, setCurrentPage] = useState(1);
  const [itemsPerPage] = useState(5);
  
  // Estados para el modal de eliminación
  const [deleteModalOpen, setDeleteModalOpen] = useState(false);
  const [usuarioToDelete, setUsuarioToDelete] = useState(null);
  
  // URL base de la API
  const API_BASE_URL = '/api/usuario';

  // Obtener el ID del usuario actual al cargar el componente
  useEffect(() => {
    const userData = getInfoUser();
    if (userData && userData.id) {
      setCurrentUserId(userData.id);
    }
  }, []);
  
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
  const fetchUsuarios = async () => {
    setLoading(true);
    try {
      const response = await apiToken.get(`${API_BASE_URL}/all`);
      
      // Filtrar el usuario actual para que no aparezca en la lista
      const filteredData = response.data.filter(usuario => 
        usuario.id !== currentUserId
      );
      
      setUsuarios(filteredData || []);
      setError(null);
    } catch (err) {
      console.error('Error fetching usuarios data:', err);
      
      handleAuthError(err);
      
      setError('Error al cargar los datos: ' + (err.response?.data?.mensaje || err.message));
      setUsuarios([]);
    } finally {
      setLoading(false);
    }
  };

  // Cargar datos al montar el componente o cuando cambia el ID del usuario
  useEffect(() => {
    if (currentUserId) {
      fetchUsuarios();
    }
  }, [currentUserId]);

  // Función para manejar cambios en los inputs de búsqueda
  const handleSearchNombreChange = (e) => {
    setSearchNombre(e.target.value);
    setCurrentPage(1); // Resetear a la primera página al buscar
  };

  const handleSearchCorreoChange = (e) => {
    setSearchCorreo(e.target.value);
    setCurrentPage(1); // Resetear a la primera página al buscar
  };

  // Función para navegar a la página de agregar usuario
  const handleAddUsuario = () => {
    navigate('/registro');
  };

  // Función para abrir el modal de eliminación
  const openDeleteModal = (usuario) => {
    setUsuarioToDelete(usuario);
    setDeleteModalOpen(true);
  };

  // Función para eliminar un usuario
  const handleDeleteUsuario = async () => {
    if (!usuarioToDelete) return;

    try {
      await apiToken.delete(`${API_BASE_URL}/delete/${usuarioToDelete.id}`);
      
      // Cerrar modal y actualizar lista
      setDeleteModalOpen(false);
      fetchUsuarios();
    } catch (err) {
      handleAuthError(err);
      setError('Error al eliminar: ' + (err.response?.data?.mensaje || err.message));
    } finally {
      setUsuarioToDelete(null);
    }
  };

  // Función para filtrar usuarios
  const filteredUsuarios = usuarios.filter(usuario => {
    return (
      usuario.nombre.toLowerCase().includes(searchNombre.toLowerCase()) &&
      usuario.correo.toLowerCase().includes(searchCorreo.toLowerCase())
    );
  });

  // Calcular índices para paginación
  const indexOfLastItem = currentPage * itemsPerPage;
  const indexOfFirstItem = indexOfLastItem - itemsPerPage;
  const currentItems = filteredUsuarios.slice(indexOfFirstItem, indexOfLastItem);
  const totalPages = Math.ceil(filteredUsuarios.length / itemsPerPage);

  // Funciones para manejar la paginación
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
          onClick={handleAddUsuario}
        >
          Agregar usuario
        </button>
      </div>
      
      <MainNavigation />
      
      {/* Modal de Eliminación */}
      <DeleteModal 
        isOpen={deleteModalOpen}
        onClose={() => setDeleteModalOpen(false)}
        onConfirm={handleDeleteUsuario}
        animalName={usuarioToDelete?.nombre || "este usuario"}
      />
      
      <div className="content">
        <h2 className="section-header">Listado de usuarios</h2>
        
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
            placeholder="Buscar por correo" 
            className="search-input" 
            value={searchCorreo}
            onChange={handleSearchCorreoChange}
          />
        </div>
        
        {/* Mensajes de error o carga */}
        {error && <div className="error-message">{error}</div>}
        
        <div className="table-container">
          {loading ? (
            <div className="loading-message">Cargando datos...</div>
          ) : (
            <>
              <table className="usuarios-table">
                <thead>
                  <tr>
                    <th>Nombre</th>
                    <th>Correo electrónico</th>
                    <th>Acciones</th>
                  </tr>
                </thead>
                <tbody>
                  {currentItems.length > 0 ? (
                    currentItems.map((usuario, index) => (
                      <tr key={usuario.id} className={index % 2 === 1 ? 'row-alternate' : ''}>
                        <td>{usuario.nombre}</td>
                        <td>{usuario.correo}</td>
                        <td>
                          <div className="action-buttons">
                            <button 
                              className="action-icon" 
                              title="Eliminar"
                              onClick={() => openDeleteModal(usuario)}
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
                        No se encontraron usuarios
                      </td>
                    </tr>
                  )}
                </tbody>
              </table>
              
              {filteredUsuarios.length > 0 && (
                <div className="pagination-controls">
                  <div className="pagination-info">
                    Mostrando {currentItems.length > 0 ? indexOfFirstItem + 1 : 0} a {Math.min(indexOfLastItem, filteredUsuarios.length)} de {filteredUsuarios.length} registros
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
                      Página {currentPage} de {Math.max(1, totalPages)}
                    </span>
                    <button 
                      onClick={handleNextPage} 
                      disabled={currentPage === totalPages || totalPages === 0}
                      className="pagination-button"
                    >
                      Siguiente
                    </button>
                  </div>
                </div>
              )}
            </>
          )}
        </div>
      </div>
      
      <Footer />
    </div>
  );
};

export default UsuariosListApp;