import React from 'react';
import { createDrawerNavigator } from '@react-navigation/drawer';
import HomeScreen from '../screens/HomeScreen';
import MenuScreen from '../screens/MenuScreen';
import NosotrosScreen from '../screens/NosotrosScreen';
import { Ionicons } from '@expo/vector-icons';

const Drawer = createDrawerNavigator();

export default function DrawerNavigator() {
    return (
        <Drawer.Navigator
            screenOptions={{
                drawerStyle: { backgroundColor: '#f4f4f4', width: 240 },
                headerStyle: { backgroundColor: '#007AFF' },
                headerTintColor: '#fff',
                drawerActiveTintColor: '#007AFF',
                drawerLabelStyle: { fontSize: 16, fontWeight: 'bold' },
            }}
        >
            <Drawer.Screen
                name="Inicio"
                component={HomeScreen}
                options={{
                    drawerIcon: ({ color, size }) => (
                        <Ionicons name="home-outline" size={size} color={color} />
                    ),
                }}
            />
            <Drawer.Screen
                name="Menu"
                component={MenuScreen}
                options={{
                    drawerIcon: ({ color, size }) => (
                        <Ionicons name="fast-food" size={size} color={color} />
                    ),
                }}
            />
            <Drawer.Screen
                name="Nosotros"
                component={NosotrosScreen}
                options={{
                    drawerIcon: ({ color, size }) => (
                        <Ionicons name="person-outline" size={size} color={color} />
                    ),
                }}
            />
        </Drawer.Navigator>
    );
}