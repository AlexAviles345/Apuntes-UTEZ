import React from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../AuthContext';
import './MainNavigation.css';

const MainNavigation = () => {
  const navigate = useNavigate();
  const { logout } = useAuth();
  
  const navItems = [
    { 
      name: 'Animales', 
      path: '/animales', 
      icon: '🐾'
    },
    { 
      name: 'Especies', 
      path: '/especies', 
      icon: '🧬'
    },
    { 
      name: 'Usuarios', 
      path: '/usuarios', 
      icon: '👤'
    },
    { 
      name: 'Configuración', 
      path: '/configuracion', 
      icon: '⚙️'
    }
  ];

  return (
    <div className="top-navigation">
      <div className="navigation-container">
        {navItems.map((item) => {
          const isActive = window.location.pathname.startsWith(item.path);
          
          return (
            <div 
              key={item.name}
              onClick={() => navigate(item.path)}
              className={`navigation-item ${isActive ? 'active' : ''}`}
            >
              <span className="navigation-icon">{item.icon}</span>
              <span className="navigation-label">{item.name}</span>
            </div>
          );
        })}
        
        {/* Logout button */}
        <div 
          onClick={logout}
          className="salir-button"
        >
          <span>❌</span>
        </div>
      </div>
    </div>
  );
};

export default MainNavigation;