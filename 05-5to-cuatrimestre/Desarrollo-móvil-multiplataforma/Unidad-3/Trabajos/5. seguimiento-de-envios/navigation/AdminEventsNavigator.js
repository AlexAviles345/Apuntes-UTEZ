import { createBottomTabNavigator } from "@react-navigation/bottom-tabs";
import AdminRastrearPaqueteScreen from "../screens/adminEvents/AdminRastrearPaqueteScreen";
import AdminHistorialScreen from "../screens/adminEvents/AdminHistorialScreen";
import { createNativeStackNavigator } from '@react-navigation/native-stack';

import { Entypo, Feather, FontAwesome5 } from "@expo/vector-icons";

const Tab = createBottomTabNavigator();
const Stack = createNativeStackNavigator();


const AdminEventsRastreoStack = () => {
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
      <Stack.Screen name="Rastreo" component={AdminRastrearPaqueteScreen} />
    </Stack.Navigator>
  );
};

const AdminEventsHistorialStack = () => {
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
      <Stack.Screen name="Historial" component={AdminHistorialScreen} />
    </Stack.Navigator>
  );
};


const AdminEventsNavigator = () => (
  <Tab.Navigator screenOptions={{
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
      name="Rastreo"
      component={AdminEventsRastreoStack}
      options={{
        headerShown: false, title: 'Rastreo',
        tabBarIcon: ({ color }) => <Entypo name="magnifying-glass" size={24} color={color} />
      }}
    />
    <Tab.Screen
      name="Historial"
      component={AdminEventsHistorialStack}
      options={{
        headerShown: false, title: 'Historial',
        tabBarIcon: ({ color }) => <FontAwesome5 name="history" size={24} color={color} />
      }}
    />
  </Tab.Navigator>
);

export default AdminEventsNavigator;