import React from 'react';
import './Navbar.css';

const Navbar = () => {
  return (
    <div className="navbar fixed bottom-0 left-0 right-0 z-[-1]">
      {/* Círculos blancos en las posiciones exactas según la imagen */}
      <div className="circle top-left"></div>
      <div className="circle top-right"></div>
      <div className="circle bottom-left"></div>
      <div className="circle bottom-right"></div>
      
      {/* Contenido del navbar */}
      <div className="navbar-content">
        <div className="app-title">Animalitos</div>
      </div>
    </div>
  );
};

export default Navbar;