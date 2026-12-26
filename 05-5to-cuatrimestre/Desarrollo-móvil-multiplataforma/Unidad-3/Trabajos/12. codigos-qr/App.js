import React from "react";
import { View, Button, StyleSheet } from "react-native";
import { NavigationContainer } from "@react-navigation/native";
import { createStackNavigator } from "@react-navigation/stack";
import QRGenerator from "./QRGenerator";
import Scanner from "./Scanner";

const Stack = createStackNavigator();

function HomeScreen({ navigation }) {
  return (
    <View style={styles.container}>
      <Button title="Generador de QR" onPress={() => navigation.navigate("QRGenerator")} />
      <Button title="Escáner de QR" onPress={() => navigation.navigate("Scanner")} />
    </View>
  );
}

export default function App() {
  return (
    <NavigationContainer>
      <Stack.Navigator>
        <Stack.Screen name="Inicio" component={HomeScreen} />
        <Stack.Screen name="QRGenerator" component={QRGenerator} options={{ title: "Generador QR" }} />
        <Stack.Screen name="Scanner" component={Scanner} options={{ title: "Escáner QR" }} />
      </Stack.Navigator>
    </NavigationContainer>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    justifyContent: "center",
    alignItems: "center",
  },
});