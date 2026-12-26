import React, { createContext, useState, useEffect, useContext } from "react";
import { Appearance } from "react-native";

// Definimos nuestros posibles temas 
const lightTheme = {
  navbar: "#4679d3", // Color de fondo de las navbar y el botom tab
  background: "#ededee", // Fondo de la pantalla
  backgroundCard: "#ffffff", // Fondo de las cards
  textColor: "#000000", // Color del texto  
  buttonBackground: "#007bff",
  buttonText: "#ffffff",
};

const darkTheme = {
  navbar: "#111e35",
  background: "#121212",
  backgroundCard: "#2e2f30", // Fondo de las cards
  textColor: "#ffffff",
  buttonBackground: "#444",
  buttonText: "#ffffff",
};

// Creamos un contexto
const ThemeContext = createContext();

export const ThemeProvider = ({ children }) => {
  const [theme, setTheme] = useState(
    Appearance.getColorScheme() === "dark" ? darkTheme : lightTheme
  );

  useEffect(() => {
    const listener = ({ colorScheme }) => {
      setTheme(colorScheme === "dark" ? darkTheme : lightTheme);
    };
    const subscription = Appearance.addChangeListener(listener);
    
    return () => subscription.remove();
  }, []);

  // Función para cambiar el tema manualmente
  const toggleTheme = () => {
    setTheme((prevTheme) => (prevTheme === lightTheme ? darkTheme : lightTheme));
  };

  return (
    <ThemeContext.Provider value={{ theme, toggleTheme }}>
      {children}
    </ThemeContext.Provider>
  );
};

// Usamos el contexto
export const useTheme = () => {
  return useContext(ThemeContext);
};
