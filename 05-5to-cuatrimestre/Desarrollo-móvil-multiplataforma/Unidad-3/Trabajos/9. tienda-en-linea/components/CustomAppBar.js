import React from "react";
import { View, Text, TouchableOpacity, StyleSheet, SafeAreaView, StatusBar } from "react-native";
import { Ionicons } from "@expo/vector-icons";
import { DrawerActions } from "@react-navigation/native";
import { useTheme } from "../context/ThemeContext";

const CustomAppBar = ({ navigation, title, isRoot }) => {
  const { theme, toggleTheme } = useTheme();
  return (
    <SafeAreaView >
      <View style={{ backgroundColor: theme.navbar }}>
        <View style={[styles.navbar, { backgroundColor: theme.navbar }]}>
          <View style={styles.appBar}>
            <TouchableOpacity onPress={() => (isRoot ? navigation.dispatch(DrawerActions.openDrawer()) : navigation.goBack())}>
              <Ionicons name={isRoot ? "menu" : "arrow-back"} size={30} color="white" />
            </TouchableOpacity>
            <Text style={styles.title}>{title}</Text>
          </View>
        </View>
      </View>
    </SafeAreaView>
  );
};

const styles = StyleSheet.create({
  
  navbar: {
    height: 80,
    padding: 10,
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: "center",
    marginTop: StatusBar.currentHeight, 
  },
  navbarText: {
    color: "white",
    fontSize: 25,
    fontWeight: "bold",
  },
  appBar: { flexDirection: "row", alignItems: "center", padding: 15 },
  title: { color: "white", fontSize: 18, marginLeft: 15 },
});

export default CustomAppBar;