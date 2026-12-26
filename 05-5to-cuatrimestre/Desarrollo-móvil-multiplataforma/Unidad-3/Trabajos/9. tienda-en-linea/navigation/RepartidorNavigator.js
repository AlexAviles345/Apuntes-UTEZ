import { createDrawerNavigator } from "@react-navigation/drawer";
import RepartidorDetallesPedidoScreen from "../screens/repartidor/RepartidorDetallesPedidoScreen";
import CustomDrawerContent from "./CustomDrawerContent";
import RepartidorPedidosScreen from "../screens/repartidor/RepartidorPedidosScreen";
import RepartidorAjustesScreen from "../screens/repartidor/RepartidorAjustesScreen";
import { createNativeStackNavigator } from '@react-navigation/native-stack';
import CustomAppBar from "../components/CustomAppBar";

import MaterialCommunityIcons from '@expo/vector-icons/MaterialCommunityIcons';
import Ionicons from '@expo/vector-icons/Ionicons';

import { useNavigation } from '@react-navigation/native';

const Drawer = createDrawerNavigator();
const Stack = createNativeStackNavigator();

function PedidosStack() {
  const navigation = useNavigation();
  return (
    <Stack.Navigator
      screenOptions={{
        header: ({ navigation, route, options }) => (
          <CustomAppBar
            navigation={navigation}
            title={options.title}
            isRoot={route.name === "Pedidos"}
          />
        ),
      }}
    >
      <Stack.Screen
        name="Pedidos"
        component={RepartidorPedidosScreen}
        options={{ title: "Pedidos" }}
      />
      <Stack.Screen
        name="Detalles"
        component={RepartidorDetallesPedidoScreen}
        options={{ title: "Detalles" }}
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
        component={RepartidorAjustesScreen}
        options={{ title: "Ajustes" }}
      />
    </Stack.Navigator>
  );
}

const CocteleroNavigator = () => (
  <Drawer.Navigator
    screenOptions={{
      drawerActiveTintColor: "#b660f7",
      headerShown: false,
    }}
    drawerContent={(props) => <CustomDrawerContent {...props} />}
  >
    <Drawer.Screen
      name="Home"
      component={PedidosStack}
      options={{
        title: "Pedidos",
        drawerIcon: ({ color, size }) => (
          <MaterialCommunityIcons name="order-bool-descending-variant" size={size} color={color} />
        ),
      }}
    />

    <Drawer.Screen
      name="Ajustes"
      component={AjustesStack}
      options={{
        title: "Ajustes",
        drawerIcon: ({ color, size }) => (
          <Ionicons name="settings-outline" size={size} color={color} />
        ),
      }}
    />

  </Drawer.Navigator>
);

export default CocteleroNavigator;
