import { createDrawerNavigator } from "@react-navigation/drawer";
import { createStackNavigator } from "@react-navigation/stack";
import { TouchableOpacity } from 'react-native';
import { useNavigation } from '@react-navigation/native';

import { Ionicons } from '@expo/vector-icons';
import MaterialIcons from '@expo/vector-icons/MaterialIcons';
import Fontisto from '@expo/vector-icons/Fontisto';

import CustomAppBar from "../components/CustomAppBar";
import UsuarioPerfilScreen from "../screens/usuario/UsuarioPerfilScreen";
import UsuarioPromocionesSreen from "../screens/usuario/UsuarioPromocionesScreen";
import UsuarioDetallesCoctelScreen from "../screens/usuario/UsuarioDetallesCoctelScreen";
import CustomDrawerContent from "./CustomDrawerContent";

import { useTheme } from "../context/ThemeContext";

const Drawer = createDrawerNavigator();
const Stack = createStackNavigator();

function PromocionesStack() {
  const navigation = useNavigation();
  const { theme, toggleTheme } = useTheme(); // Funcion para cambiar de tema
  
  return (
    <Stack.Navigator
      screenOptions={{
        header: ({ navigation, route, options }) => (
          <CustomAppBar
            navigation={navigation}
            title={options.title}
            isRoot={route.name === "Promociones"}
          />
        ),
      }}
    >
      <Stack.Screen
        name="Promociones"
        component={UsuarioPromocionesSreen}
        options={{ title: "Promociones" }}
      />
      <Stack.Screen
        name="Detalles"
        component={UsuarioDetallesCoctelScreen}
        options={{ title: "Detalles del Cóctel" }}
      />
    </Stack.Navigator>
  );
}

function PerfilStack() {
  const navigation = useNavigation();
  return (
    <Stack.Navigator
      screenOptions={{
        header: ({ navigation, route, options }) => (
          <CustomAppBar
            navigation={navigation}
            title={options.title}
            isRoot={route.name === "Perfil"}
          />
        ),
      }}
    >
      <Stack.Screen
        name="Perfil"
        component={UsuarioPerfilScreen}
        options={{ title: "Perfil" }}
      />

    </Stack.Navigator>
  );
}

const UserNavigator = () => (
  <Drawer.Navigator
    screenOptions={{
      drawerActiveTintColor: "#d61313",
      headerShown: false,
    }}
    drawerContent={(props) => <CustomDrawerContent {...props} />}
  >
    <Drawer.Screen
      name="Home"
      component={PromocionesStack}
      options={{
        title: "Promociones",
        drawerIcon: ({ color, size }) => (
          <Fontisto name="shopping-sale" size={size} color={color} />
        ),
      }}
    />
    <Drawer.Screen name="Perfil"
      component={PerfilStack}
      options={{
        title: "Perfil",
        drawerIcon: ({ color, size }) => (
          <MaterialIcons name="account-circle" size={size} color={color} />
        ),
      }} />

  </Drawer.Navigator>
);

export default UserNavigator;