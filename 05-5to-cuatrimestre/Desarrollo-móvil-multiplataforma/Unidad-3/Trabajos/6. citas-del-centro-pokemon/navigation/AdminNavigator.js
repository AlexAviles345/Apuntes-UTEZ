import { createBottomTabNavigator } from "@react-navigation/bottom-tabs";
import AdminDetallesCitaScreen from "../screens/admin/AdminDetallesCitaScreen";
import AdminCitasPendientesScreen from "../screens/admin/AdminCitasPendientesScreen";
import { createNativeStackNavigator } from '@react-navigation/native-stack';

import Ionicons from '@expo/vector-icons/Ionicons';
import { Feather } from "@expo/vector-icons";
import MaterialCommunityIcons from '@expo/vector-icons/MaterialCommunityIcons';

const Tab = createBottomTabNavigator();
const Stack = createNativeStackNavigator();

const AdminDetallesCitaStack = () => {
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
      <Stack.Screen name="Paquetes" component={AdminCitasPendientesScreen} />
      <Stack.Screen name="Detalles" component={AdminDetallesCitaScreen} />
    </Stack.Navigator>
  );
};


export default AdminDetallesCitaStack
;