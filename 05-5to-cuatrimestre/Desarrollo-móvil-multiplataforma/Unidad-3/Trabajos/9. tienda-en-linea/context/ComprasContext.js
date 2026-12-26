import { createContext, useContext, useState } from "react";

// Creamos un contexto
export const ComprasContext = createContext(null);

export const ComprasProvider = ({ children }) => {
    const [compras, setCompras] = useState([]);
    const [carrito, setCarrito] = useState([]);

    return (
        <ComprasContext.Provider value={{compras, setCompras, carrito, setCarrito}}>
            {children}
        </ComprasContext.Provider>
    )
}

// Usamos el contexto
export const useCompras = () => {
  return useContext(ComprasContext);
};