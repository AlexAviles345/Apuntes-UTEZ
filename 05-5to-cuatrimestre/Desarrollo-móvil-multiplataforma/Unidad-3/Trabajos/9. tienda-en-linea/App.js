import { GestureHandlerRootView } from "react-native-gesture-handler";
import { AuthProvider } from "./context/AuthContext";
import { ThemeProvider } from "./context/ThemeContext"; // Importa ThemeProvider
import { ComprasProvider } from "./context/ComprasContext"; // Importa ThemeProvider
import MainNavigator from "./navigation/AppNavigator";

export default function App() {
  return (
    <GestureHandlerRootView style={{ flex: 1 }}>
      <AuthProvider>
        <ThemeProvider> {/* Envuelve tu aplicación con ThemeProvider */}
          <ComprasProvider> {/* Envuelve tu aplicación con ComprasProvider */}
            <MainNavigator />
          </ComprasProvider>
        </ThemeProvider>
      </AuthProvider>
    </GestureHandlerRootView>
  );
}