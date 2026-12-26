import { createBottomTabNavigator } from "@react-navigation/bottom-tabs";
import ModeradorDetallesProductoScreen from "../screens/moderador/ModeradorDetallesProductoScreen";
import ModeradorReportesScreen from "../screens/moderador/ModeradorReportesScreen";
import { createNativeStackNavigator } from '@react-navigation/native-stack';
import { useTheme } from "../context/ThemeContext";

import { Entypo, Feather, FontAwesome5 } from "@expo/vector-icons";

const Tab = createBottomTabNavigator();
const Stack = createNativeStackNavigator();


const ModeradorStack = () => {
  const { theme, toggleTheme } = useTheme();

  return (
    <Stack.Navigator
      screenOptions={{
        headerShown: true,
        headerTintColor: theme.textColor,
        headerStyle: {
          backgroundColor: theme.navbar, // Color de fondo del header
        }
        
      }}
    >
      <Stack.Screen name="Reportes" component={ModeradorReportesScreen} />
      <Stack.Screen name="Detalle del reporte" component={ModeradorDetallesProductoScreen} />
    </Stack.Navigator>
  );
};



export default ModeradorStack;