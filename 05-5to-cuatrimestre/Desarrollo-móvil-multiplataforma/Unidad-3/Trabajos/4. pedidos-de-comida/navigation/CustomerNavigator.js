import { createBottomTabNavigator } from "@react-navigation/bottom-tabs";
import CustomerHomeScreen from "../screens/customer/CustomerHomeScreen";
import CustomerOrderesScreen from "../screens/customer/CustomerOrderesScreen";
import CustomerProfileScreen from "../screens/customer/CustomerProfileScreen";

import Ionicons from '@expo/vector-icons/Ionicons';
import { Feather } from "@expo/vector-icons";
import MaterialCommunityIcons from '@expo/vector-icons/MaterialCommunityIcons';

const Tab = createBottomTabNavigator();

const CustomerNavigator = () => (
  <Tab.Navigator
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
    }}>
    <Tab.Screen
      name="Inicio"
      component={CustomerHomeScreen}
      options={{ tabBarIcon: ({ color }) => <Feather name="home" size={24} color={color} /> }}
    />
    <Tab.Screen
      name="Mis edidos"
      component={CustomerOrderesScreen}
      options={{ tabBarIcon: ({ color }) => <MaterialCommunityIcons name="note-check-outline" size={24} color={color} /> }}
    />
    <Tab.Screen
      name="Perfil"
      component={CustomerProfileScreen}
      options={{ tabBarIcon: ({ color }) => <Ionicons name="person" size={24} color={color} /> }}
    />
  </Tab.Navigator>
);

export default CustomerNavigator;