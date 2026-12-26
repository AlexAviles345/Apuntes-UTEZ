import { createDrawerNavigator } from "@react-navigation/drawer";
import { createStackNavigator } from "@react-navigation/stack";
import { TouchableOpacity } from 'react-native';
import { useNavigation } from '@react-navigation/native';

import { Ionicons } from '@expo/vector-icons';
import MaterialIcons from '@expo/vector-icons/MaterialIcons';
import Fontisto from '@expo/vector-icons/Fontisto';
import AntDesign from '@expo/vector-icons/AntDesign';

import CustomAppBar from "../components/CustomAppBar";
import ClienteAjustesScreen from "../screens/cliente/ClienteAjustesScreen";
import ClienteProductosScreen from "../screens/cliente/ClienteProductosScreen";
import ClienteDetallesProducto from "../screens/cliente/ClienteDetallesProductoScreen";
import ClienteCarritoScreen from "../screens/cliente/ClienteCarritoScreen";
import CustomDrawerContent from "./CustomDrawerContent";

import { useTheme } from "../context/ThemeContext";

const Drawer = createDrawerNavigator();
const Stack = createStackNavigator();

const ponerTema = () => {
  const { theme, toggleTheme } = useTheme(); // Funcion para cambiar de tema
  return theme;
}

function ProductosStack() {
  const navigation = useNavigation();
  const { theme, toggleTheme } = useTheme(); // Funcion para cambiar de tema

  return (
    <Stack.Navigator
      screenOptions={{
        header: ({ navigation, route, options }) => (
          <CustomAppBar
            navigation={navigation}
            title={options.title}
            isRoot={route.name === "ProductosCliente"}
          />
        ),
      }}
    >
      <Stack.Screen
        name="ProductosCliente"
        component={ClienteProductosScreen}
        options={{ title: "Productos" }}
      />
      <Stack.Screen
        name="Detalles"
        component={ClienteDetallesProducto}
        options={{ title: "Detalles del producto" }}
      />
    </Stack.Navigator>
  );
}

function AjustesStack() {
  const navigation = useNavigation();
  return (
    <Stack.Navigator
      screenOptions={{
        header: ({ navigation, route, options }) => (
          <CustomAppBar
            navigation={navigation}
            title={options.title}
            isRoot={route.name === "Ajustes"}
          />
        ),
      }}
    >
      <Stack.Screen
        name="Ajustes"
        component={ClienteAjustesScreen}
        options={{ title: "Ajustes" }}
      />

    </Stack.Navigator>
  );
}

function CarritoStack() {
  const navigation = useNavigation();
  return (
    <Stack.Navigator
      screenOptions={{
        header: ({ navigation, route, options }) => (
          <CustomAppBar
            navigation={navigation}
            title={options.title}
            isRoot={route.name === "Carrito"}
          />
        ),
      }}
    >
      <Stack.Screen
        name="Carrito"
        component={ClienteCarritoScreen}
        options={{ title: "Carrito" }}
      />

    </Stack.Navigator>
  );
}

const ClienteNavigator = () => (
  <Drawer.Navigator
    screenOptions={{
      drawerActiveTintColor: "#d61313",
      headerShown: false,
    }}
    drawerContent={(props) => <CustomDrawerContent {...props} />}
  >
    <Drawer.Screen
      name="Home"
      component={ProductosStack}
      options={{
        title: "Productos",
        drawerIcon: ({ color, size }) => (
          <Ionicons name="shirt-outline" size={size} color={color} />
        ),
      }}
    />
    <Drawer.Screen name="Carrito"
      component={CarritoStack}
      options={{
        title: "Carrito",
        drawerIcon: ({ color, size }) => (
          <AntDesign name="shoppingcart" size={size} color={color} />
        ),
      }} />
    <Drawer.Screen name="Ajustes"
      component={AjustesStack}
      options={{
        title: "Ajustes",
        drawerIcon: ({ color, size }) => (
          <Ionicons name="settings-outline" size={size} color={color} />
        ),
      }} />

  </Drawer.Navigator>
);

export default ClienteNavigator;