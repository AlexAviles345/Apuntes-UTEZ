import React from 'react';
import { Alert, ActivityIndicator, Image, View, Text, TouchableOpacity, StyleSheet, FlatList } from 'react-native';
import { useContext, useState, useEffect } from "react";
import { AuthContext } from "../../context/AuthContext";
import { RadioButton } from 'react-native-paper';
import { useTheme } from "../../context/ThemeContext";
import { useCompras } from "../../context/ComprasContext";

const ClienteCarritoScreen = ({ route }) => {
  const { logout } = useContext(AuthContext);
  const { theme, toggleTheme } = useTheme(); // Funcion para cambiar de tema
  const { compras, setCompras, carrito, setCarrito } = useCompras();

  const [loading, setLoading] = useState(false);

  const comprarCarrito = () => {
    Alert.alert(
      "Carrito",
      "¿Está seguro que desea comprar los productos del carrito?",
      [
        {
          text: "Si", onPress: () => {
            Alert.alert("Éxito", "Compra realizada correctamente");
            setCompras((compras) => [...compras, carrito]);
            setCarrito([]);
          }
        },
        {
          text: "No", onPress: () => { }, style: 'cancel'
        }
      ]
    );
  }

  const eliminarCarrito = (item) => {
    Alert.alert(
      "Carrito",
      "¿Está seguro que desea eliminar el producto del carrito?",
      [
        {
          text: "Si", onPress: () => {
            if (carrito.find((producto) => producto.id === item.id)) {
              Alert.alert("Éxito", "Producto eliminado del carrito correctamente");
              setCarrito((carrito) => carrito.filter((producto) => producto.id !== item.id));
            } else {
              Alert.alert("Error", "El producto no se encuentra en el carrito");
            }
          }
        },
        {
          text: "No", onPress: () => { }, style: 'cancel'
        }
      ]
    )
  }

  return (

    <View style={[styles.container, { height: "100%", backgroundColor: theme.background }]}>

      {loading ? (
        <ActivityIndicator size="large" color="#FF5733" />
      ) : (

        <View style={styles.container}>
          <Text style={[styles.title, { color: theme.textColor }]}>Tu carrito de compras</Text>

          <TouchableOpacity
            style={styles.boton}
            onPress={comprarCarrito}
          >
            <Text style={{ color: 'white', width: "100%", textAlign: "center", fontSize: 15 }}>Comprar carrito</Text>
          </TouchableOpacity>

          <FlatList
            style={{ marginTop: 20, width: "80%" }}
            data={carrito}
            keyExtractor={(item, index) => item.id}
            renderItem={({ item, index }) => (
              <View style={{ flexDirection: 'row', alignItems: 'center', margin: 30, width: 350, height: "auto", borderRadius: 20, backgroundColor: theme.backgroundCard }}>
                <Image
                  style={{ width: 100, height: 100, borderRadius: 10, margin: 20 }}
                  source={{ uri: item.image }}
                />
                <View style={{ flex: 1 }}>
                  <Text style={{ fontWeight: 'bold', fontSize: 10, color: theme.textColor }}>{item.title}</Text>

                  <View>
                    <TouchableOpacity style={styles.logoutButton} onPress={() => eliminarCarrito(item)}>
                      <Text style={{ color: 'white' }}>Eliminar del carrito</Text>
                    </TouchableOpacity>
                  </View>

                </View>

              </View>
            )}
          />
        </View>

      )}


    </View>
  );
};

const styles = StyleSheet.create({
  container: { flex: 1, alignItems: "center" },
  text: { fontSize: 30, borderRadius: 10, padding: 10, margin: 10, justifyContent: 'center', alignItems: 'center' },
  card: {
    backgroundColor: "#fefdb8",
    padding: 20,
    marginVertical: 8,
    marginHorizontal: 16,
    borderRadius: 10,
    borderWidth: 1,
  },
  titleCard: { fontSize: 16, fontWeight: 'bold' },
  title: { fontSize: 24, fontWeight: 'bold', marginHorizontal: 20, marginTop: 20 },
  primaryButton: {
    backgroundColor: '#0072B1',
    paddingVertical: 5,
    paddingHorizontal: 10,
    borderRadius: 8,
    alignItems: 'center',
    marginTop: 10,
    marginRight: 10
  },
  logoutButton: {
    backgroundColor: 'red',
    paddingVertical: 5,
    paddingHorizontal: 10,
    borderRadius: 8,
    alignItems: 'center',
    marginTop: 10,
    marginRight: 10
  },boton: { marginTop: 30, backgroundColor: "#2e91ed", padding: 10, borderRadius: 5, color: "white" },
});

export default ClienteCarritoScreen;