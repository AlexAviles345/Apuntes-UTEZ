import { createBottomTabNavigator } from "@react-navigation/bottom-tabs";
import LoginScreen from "../screens/LoginScreen";
import LandingPokemonScreen from '../screens/LandingPokemon'
import { createNativeStackNavigator } from '@react-navigation/native-stack';

import Ionicons from '@expo/vector-icons/Ionicons';
import { Feather } from "@expo/vector-icons";
import MaterialCommunityIcons from '@expo/vector-icons/MaterialCommunityIcons';

const Tab = createBottomTabNavigator();
const Stack = createNativeStackNavigator();

const LogoutStack = () => {
  return (
    <Stack.Navigator
      screenOptions={{
        headerShown: true,
        headerTintColor: 'black',

        headerTitle: ""
      }}
    >
      <Stack.Screen name="Landing"
        options={{ headerShown: false }} // Ocultar el encabezado en la pantalla de inicio
        component={LandingPokemonScreen} />

      <Stack.Screen 
      name="Login" 
      component={LoginScreen}   
        options={{headerTitle: '',
          headerStyle: {
              backgroundColor: "#f37670",
              elevation: 0, // Eliminar sombra en Android
              shadowOpacity: 0, // Eliminar sombra en iOS
              borderBottomWidth: 0, // Eliminar borde inferior
          }}}
      />
    </Stack.Navigator>
  );
};

const LogoutNavigator = () => (
  <Tab.Navigator
    screenOptions={({ route }) => ({
      headerShown: false,
      tabBarStyle: route.name === "Inicio" ? { backgroundColor: '#fffc37' } : { display: 'none' },
      tabBarActiveTintColor: '#929292',
      tabBarInactiveTintColor: 'black',
    })}
  >
    <Tab.Screen
      name="Inicio"
      component={LogoutStack}
      options={{
        tabBarIcon: ({ color }) => <Feather name="home" size={24} color={color} />,
      }}
    />
  </Tab.Navigator>
);


export default LogoutStack
  ;