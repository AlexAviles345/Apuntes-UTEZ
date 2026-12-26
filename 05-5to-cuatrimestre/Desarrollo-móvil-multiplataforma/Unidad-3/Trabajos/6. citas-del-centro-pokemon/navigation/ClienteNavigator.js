import { createBottomTabNavigator } from "@react-navigation/bottom-tabs";
import ClientePerfilScreen from "../screens/cliente/ClientePerfilScreen";
import ClienteServiciosDisponiblesScreen from "../screens/cliente/ClienteServiciosDisponiblesScreen";
import ClienteCitasScreen from "../screens/cliente/ClienteCitasScreen";
import { createNativeStackNavigator } from '@react-navigation/native-stack';

import { FontAwesome5 } from "@expo/vector-icons";
import MaterialIcons from '@expo/vector-icons/MaterialIcons';
import AntDesign from '@expo/vector-icons/AntDesign';

const Tab = createBottomTabNavigator();
const Stack = createNativeStackNavigator();


const ClientePerfilStack = () => {
  return (
    <Stack.Navigator
      screenOptions={{
        headerShown: true,
        headerTintColor: 'black',
        headerStyle: {
          backgroundColor: '#f2372e', // Color de fondo del header
        }
      }}
    >
      <Stack.Screen name="Perfil" component={ClientePerfilScreen} />
    </Stack.Navigator>
  );
};

const ClienteServiciosDisponiblesStack = () => {
  return (
    <Stack.Navigator
      screenOptions={{
        headerShown: true,
        headerTintColor: 'black',
        headerStyle: {
          backgroundColor: '#f2372e', // Color de fondo del header
        }
        
      }}
    >
      <Stack.Screen name="Servicios" component={ClienteServiciosDisponiblesScreen} />
    </Stack.Navigator>
  );
};

const ClienteCitasStack = () => {
  return (
    <Stack.Navigator
      screenOptions={{
        headerShown: true,
        headerTintColor: 'black',
        headerStyle: {
          backgroundColor: '#f2372e', // Color de fondo del header
        }
        
      }}
    >
      <Stack.Screen name="Mis citas" component={ClienteCitasScreen} />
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
    tabBarActiveTintColor: 'white', // Color del icono y texto cuando está activo
    tabBarInactiveTintColor: 'black', // Color del icono y texto cuando no está activo
    tabBarStyle: {
      backgroundColor: '#f2372e', // Color de fondo de la barra de navegación
    },
  }}>
    <Tab.Screen
      name="Servicios disponibles"
      component={ClienteServiciosDisponiblesStack}
      options={{
        headerShown: false,
        tabBarIcon: ({ color }) => <MaterialIcons name="medical-services" size={24} color={color} />
      }}
    />
    <Tab.Screen
      name="Perfil"
      component={ClientePerfilStack}
      options={{
        headerShown: false,
        tabBarIcon: ({ color }) => <MaterialIcons name="account-circle" size={24} color={color} />
      }}
    />
    <Tab.Screen
      name="Mis citas"
      component={ClienteCitasStack}
      options={{
        headerShown: false,
        tabBarIcon: ({ color }) => <AntDesign name="book" size={24} color={color} />
      }}
    />
  </Tab.Navigator>
);

export default AdminEventsNavigator;