import { createBottomTabNavigator } from "@react-navigation/bottom-tabs";
import ParticipantProfileScreen from "../screens/participant/ParticipantProfileScreen";
import ParticipantEventsScreen from "../screens/participant/ParticipantEventsScreen";
import ParticipantRegistrationsScreens from "../screens/participant/ParticipantRegistrationsScreens";

import Foundation from '@expo/vector-icons/Foundation';
import MaterialIcons from '@expo/vector-icons/MaterialIcons';
import Ionicons from '@expo/vector-icons/Ionicons';

const Tab = createBottomTabNavigator();

const ParticipantNavigator = () => (
  <Tab.Navigator screenOptions={{ headerShown: true }}>
    <Tab.Screen 
      name="Perfil" 
      component={ParticipantProfileScreen} 
      options={{ tabBarIcon: ({ color }) => <Ionicons name="person" size={24} color={color} /> }} 
    />
    <Tab.Screen 
      name="Eventos" 
      component={ParticipantEventsScreen} 
      options={{ tabBarIcon: ({ color }) => <MaterialIcons name="event" size={24} color={color} /> }} 
    />
    <Tab.Screen 
      name="Inscripciones" 
      component={ParticipantRegistrationsScreens} 
      options={{ tabBarIcon: ({ color }) => <Foundation name="clipboard-notes" size={24} color={color} /> }} 
    />
    
  </Tab.Navigator>
);

export default ParticipantNavigator;