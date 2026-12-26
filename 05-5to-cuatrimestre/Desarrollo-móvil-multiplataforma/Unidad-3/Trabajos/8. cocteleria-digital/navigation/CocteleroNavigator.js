import { createDrawerNavigator } from "@react-navigation/drawer";
import CocteleroCoctelesScreen from "../screens/coctelero/CocteleroCoctelesScreen";
import CocteleroCoctelesDetallesScreen from "../screens/coctelero/CocteleroCoctelesDetallesScreen";
import CustomDrawerContent from "./CustomDrawerContent";
import { createNativeStackNavigator } from '@react-navigation/native-stack';
import CustomAppBar from "../components/CustomAppBar";

import Fontisto from '@expo/vector-icons/Fontisto';

import { useNavigation } from '@react-navigation/native';

const Drawer = createDrawerNavigator();
const Stack = createNativeStackNavigator();

function CoctelesStack() {
  const navigation = useNavigation();
  return (
    <Stack.Navigator
      screenOptions={{
        header: ({ navigation, route, options }) => (
          <CustomAppBar
            navigation={navigation}
            title={options.title}
            isRoot={route.name === "Cocteles"}
          />
        ),
      }}
    >
      <Stack.Screen
        name="Cocteles"
        component={CocteleroCoctelesScreen}
        options={{ title: "Cocteles" }}
      />
      <Stack.Screen
        name="Detalles"
        component={CocteleroCoctelesDetallesScreen}
        options={{ title: "Detalles del Cóctel" }}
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
      component={CoctelesStack}
      options={{
        title: "Cocteles",
        drawerIcon: ({ color, size }) => (
          <Fontisto name="shopping-sale" size={size} color={color} />
        ),
      }}
    />

  </Drawer.Navigator>
);

export default CocteleroNavigator;
