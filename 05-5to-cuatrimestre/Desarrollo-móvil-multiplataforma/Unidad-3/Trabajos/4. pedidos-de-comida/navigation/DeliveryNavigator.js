import { createBottomTabNavigator } from "@react-navigation/bottom-tabs";
import DeliveryHomeScreen from "../screens/delivery/DeliveryHomeScreen";
import DeliveryDetailsOrderScreen from "../screens/delivery/DeliveryDetailsOrderScreen";
import DeliveryProfileScreen from "../screens/delivery/DeliveryProfileScreen";
import { createNativeStackNavigator } from '@react-navigation/native-stack';

import { Feather } from "@expo/vector-icons";

const Tab = createBottomTabNavigator();
const Stack = createNativeStackNavigator();

const DeliveryStack = () => {
  return (
    <Stack.Navigator
      screenOptions={{
        headerShown: true,
        headerTintColor: 'black',
        headerStyle: {
          backgroundColor: '#f99d21', // Color de fondo del header
        },
        tabBarActiveTintColor: '#fff', // Color del icono y texto cuando está activo
        tabBarInactiveTintColor: 'black', // Color del icono y texto cuando no está activo
        tabBarStyle: {
          backgroundColor: '#f99d21', // Color de fondo de la barra de navegación
        },
      }}
    >
      <Stack.Screen name="Inicio" component={DeliveryHomeScreen} />
      <Stack.Screen name="Detalles pedido" component={DeliveryDetailsOrderScreen} />
    </Stack.Navigator>
  );
};

const DeliveryNavigator = () => (
  <Tab.Navigator screenOptions={{
    headerShown: true,
    headerTintColor: 'black',
    headerStyle: {
      backgroundColor: '#f99d21', // Color de fondo del header
    },
    tabBarActiveTintColor: '#fff', // Color del icono y texto cuando está activo
    tabBarInactiveTintColor: 'black', // Color del icono y texto cuando no está activo
    tabBarStyle: {
      backgroundColor: '#f99d21', // Color de fondo de la barra de navegación
    },
  }}>
    <Tab.Screen
      name="Inicio"
      component={DeliveryStack}
      options={{ headerShown: false, title: 'Inicio', 
        tabBarIcon: ({ color }) => <Feather name="home" size={24} color={color}/>}}
    />
    <Tab.Screen
      name="Perfil"
      component={DeliveryProfileScreen}
      options={{ tabBarIcon: ({ color }) => <Feather name="home" size={24} color={color} /> }}
    />
  </Tab.Navigator>
);

export default DeliveryNavigator;