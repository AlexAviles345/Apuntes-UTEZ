import React, { createContext, useContext, useState, useEffect } from 'react';
import { 
  saveToken, 
  getToken, 
  saveTokenExpiration,
  getTokenExpiration,
  saveInfoUser,
  getInfoUser,
  removeAllStorage 
} from './storage/AuthService';
import { useNavigate } from 'react-router-dom';

const AuthContext = createContext();

export const AuthProvider = ({ children }) => {
  const [user, setUser] = useState(null);
  const [isAuthenticated, setIsAuthenticated] = useState(false);
  const [isLoading, setIsLoading] = useState(true);

  // Verificar autenticación al inicio
  useEffect(() => {
    const checkAuth = () => {
      const token = getToken();
      const userInfo = getInfoUser();
      const tokenExpiration = getTokenExpiration();

      if (token && userInfo && tokenExpiration) {
        // Verificar si el token ha expirado
        const now = new Date().getTime();
        if (now < parseInt(tokenExpiration)) {
          setUser(userInfo);
          setIsAuthenticated(true);
        } else {
          // Token expirado, limpiar todo
          logout();
        }
      }
      setIsLoading(false);
    };

    checkAuth();
  }, []);

  const login = (userData) => {
    // Guardar información de usuario
    setUser(userData.usuario);
    setIsAuthenticated(true);

    // Establecer expiración (por ejemplo, 8 horas desde ahora)
    const expirationTime = new Date().getTime() + 8 * 60 * 60 * 1000;
    
    // Guardar todo en localStorage
    saveToken(userData.token);
    saveTokenExpiration(expirationTime.toString());
    saveInfoUser(userData.usuario);
  };

  const logout = () => {
    setUser(null);
    setIsAuthenticated(false);
    removeAllStorage();
  };

  return (
    <AuthContext.Provider value={{ 
      user, 
      isAuthenticated, 
      isLoading,
      login, 
      logout 
    }}>
      {children}
    </AuthContext.Provider>
  );
};

export const useAuth = () => useContext(AuthContext);