import { createBottomTabNavigator } from "@react-navigation/bottom-tabs";
import OrganizerProfileScreen from "../screens/organizer/OrganizerProfileScreen";
import OrganizerEventsScreen from "../screens/organizer/OrganizerEventsScreen";
import OrganizerDashboardScreen from "../screens/organizer/OrganizerDashboardScreen";
import { Feather } from "@expo/vector-icons";

import Ionicons from '@expo/vector-icons/Ionicons';
import MaterialIcons from '@expo/vector-icons/MaterialIcons';
import Foundation from '@expo/vector-icons/Foundation';

const Tab = createBottomTabNavigator();

const OrganizerNavigator = () => (
  <Tab.Navigator screenOptions={{ headerShown: true }}>
    <Tab.Screen 
      name="Perfil" 
      component={OrganizerProfileScreen} 
      options={{ tabBarIcon: ({ color }) => <Ionicons name="person" size={24} color={color} /> }} 
    />
    <Tab.Screen 
      name="Eventos" 
      component={OrganizerEventsScreen} 
      options={{ tabBarIcon: ({ color }) => <MaterialIcons name="event" size={24} color={color} /> }} 
    />
    <Tab.Screen 
      name="Dashboard" 
      component={OrganizerDashboardScreen} 
      options={{ tabBarIcon: ({ color }) => <Foundation name="graph-bar" size={24} color={color} /> }} 
    />
  </Tab.Navigator>
);

export default OrganizerNavigator;