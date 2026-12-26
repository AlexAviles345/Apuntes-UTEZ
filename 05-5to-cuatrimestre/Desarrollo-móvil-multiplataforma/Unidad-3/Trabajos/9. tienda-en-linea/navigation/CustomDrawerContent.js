import React, { useContext } from "react";
import { View, Alert } from "react-native";
import { DrawerContentScrollView, DrawerItemList, DrawerItem } from "@react-navigation/drawer";
import { Entypo } from "@expo/vector-icons";
import { AuthContext } from "./../context/AuthContext";

const CustomDrawerContent = (props) => {
  const { logout } = useContext(AuthContext);

  const cerrarSesion = () => {
    Alert.alert(
      "Salir",
      "¿Está seguro que desea cerrar sesión?",
      [
        {
          text: "Si", onPress: () => {
            logout();
          }
        },
        {
          text: "No", onPress: () => { }, style: 'cancel'
        }
      ]
    )
  }

  return (
    <DrawerContentScrollView {...props} >
      <DrawerItemList {...props} />
      <DrawerItem
        label="Cerrar sesión"
        onPress={cerrarSesion}
        icon={({ color, size }) => (
          <Entypo name="log-out" size={size} color={color} />
        )}
      />
    </DrawerContentScrollView>
  );
};

export default CustomDrawerContent;