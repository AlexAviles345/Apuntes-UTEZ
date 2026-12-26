import { createBottomTabNavigator } from "@react-navigation/bottom-tabs";
import CustomerDetailsEnvioScreen from "../screens/customer/CustomerDetailsEnvioScreen";
import CustomerPaquetesTransitoScreen from "../screens/customer/CustomerPaquetesTransitoScreen";
import { createNativeStackNavigator } from '@react-navigation/native-stack';

import Ionicons from '@expo/vector-icons/Ionicons';
import { Feather } from "@expo/vector-icons";
import MaterialCommunityIcons from '@expo/vector-icons/MaterialCommunityIcons';

const Tab = createBottomTabNavigator();
const Stack = createNativeStackNavigator();

const CustomerDetailsEnvioStack = () => {
  return (
    <Stack.Navigator
      screenOptions={{
        headerShown: true,
        headerTintColor: 'black',
        headerStyle: {
          backgroundColor: '#fffc37', // Color de fondo del header
        }
        
      }}
    >
      <Stack.Screen name="Paquetes" component={CustomerPaquetesTransitoScreen} />
      <Stack.Screen name="Detalles" component={CustomerDetailsEnvioScreen} />
    </Stack.Navigator>
  );
};

const CustomerNavigator = () => (
  <Tab.Navigator
    screenOptions={{
      headerShown: true,
      headerTintColor: 'black',
      headerStyle: {
        backgroundColor: '#f99d21', // Color de fondo del header
      },
      tabBarActiveTintColor: '#929292', // Color del icono y texto cuando está activo
      tabBarInactiveTintColor: 'black', // Color del icono y texto cuando no está activo
      tabBarStyle: {
        backgroundColor: '#fffc37', // Color de fondo de la barra de navegación
      },
    }}>
    <Tab.Screen
      name="Inicio"
      component={CustomerDetailsEnvioStack}
      options={{ tabBarIcon: ({ color }) => <Feather name="home" size={24} color={color} />,
      headerShown: false }}
    />
    
  </Tab.Navigator>
);

export default CustomerNavigator;