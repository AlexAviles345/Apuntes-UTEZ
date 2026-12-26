import { createBottomTabNavigator } from "@react-navigation/bottom-tabs";
import UsuarioPerfilScreen from "../screens/usuario/UsuarioPerfilScreen";
import UsuarioPublicacionesScreen from "../screens/usuario/UsuarioPublicacionesScreen";
import UsuarioSolicitudesAmistadScreen from "../screens/usuario/UsuarioSolicitudesAmistadScreen";
import { createNativeStackNavigator } from '@react-navigation/native-stack';
import { useTheme } from "../context/ThemeContext";

import AntDesign from '@expo/vector-icons/AntDesign';
import Ionicons from '@expo/vector-icons/Ionicons';
import MaterialIcons from '@expo/vector-icons/MaterialIcons';

const Tab = createBottomTabNavigator();
const Stack = createNativeStackNavigator();

const UsuarioPublicacionesStack = () => {
  const { theme, toggleTheme } = useTheme();

  return (
    <Stack.Navigator
      screenOptions={{
        headerShown: true,
        headerTintColor: theme.textColor,
        headerStyle: {
          backgroundColor: theme.navbar, // Color de fondo del header  -AQUI
        }
        
      }}
    >
      <Stack.Screen name="Publicaciones" component={UsuarioPublicacionesScreen} />
    </Stack.Navigator>
  );
};

const UsuarioSolicitudesAmistadStack = () => {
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
      <Stack.Screen name="Publicaciones" component={UsuarioSolicitudesAmistadScreen} />
    </Stack.Navigator>
  );
};

const UsuarioPerfilStack = () => {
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
      <Stack.Screen name="Perfil" component={UsuarioPerfilScreen} />
    </Stack.Navigator>
  );
};

const UsuarioNavigator = () => {
  const { theme, toggleTheme } = useTheme();

  return (
    <Tab.Navigator
    screenOptions={{
      //headerShown: true,
      //headerTintColor: 'black',
      //headerStyle: {
        //backgroundColor: '#f99d21', // Color de fondo del header
      //},
      tabBarActiveTintColor: '#929292', // Color del icono y texto cuando está activo
      tabBarInactiveTintColor: 'white', // Color del icono y texto cuando no está activo 
      tabBarStyle: {
        backgroundColor: theme.navbar, // Color de fondo de la barra de navegación 
      },
    }}>
      <Tab.Screen
      name="Publicaciones"
      component={UsuarioPublicacionesStack}
      options={{ tabBarIcon: ({ color }) => <AntDesign name="profile" size={24} color={color} />,
      headerShown: false }}
    />
    <Tab.Screen
      name="Perfil"
      component={UsuarioPerfilStack}
      options={{ tabBarIcon: ({ color }) => <Ionicons name="person" size={24} color={color} />,
      headerShown: false }}
    />
    <Tab.Screen
      name="Solicitudes"
      component={UsuarioSolicitudesAmistadStack}
      options={{ tabBarIcon: ({ color }) => <MaterialIcons name="person-search" size={24} color={color} />,
      headerShown: false }}
    />
    
  </Tab.Navigator>
  )
  
};

export default UsuarioNavigator;