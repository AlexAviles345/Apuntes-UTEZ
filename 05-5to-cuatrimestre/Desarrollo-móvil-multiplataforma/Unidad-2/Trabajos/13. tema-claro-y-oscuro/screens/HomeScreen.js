import React from "react";
import { View, Text, TouchableOpacity } from "react-native";
import { useTheme } from "../context/ThemeContext";

const HomeScreen = () => {
  const { theme, toggleTheme } = useTheme();

  return (
    <View style={{ flex: 1, backgroundColor: theme.background, justifyContent: "center", alignItems: "center", padding: 20 }}>
      <Text style={{ color: theme.textColor, fontSize: 18, marginBottom: 20 }}>
        Tema actual: {theme.background === "#121212" ? "Oscuro" : "Claro"}
      </Text>

      <TouchableOpacity
        onPress={toggleTheme}
        style={{
          backgroundColor: theme.buttonBackground,
          padding: 12,
          borderRadius: 8,
          alignItems: "center",
          width: 200,
        }}
      >
        <Text style={{ color: theme.buttonText, fontSize: 16 }}>Cambiar Tema</Text>
      </TouchableOpacity>
    </View>
  );
};

export default HomeScreen;