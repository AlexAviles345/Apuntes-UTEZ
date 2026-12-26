import React from 'react';
import { Alert, ActivityIndicator, Image, View, Text, TouchableOpacity, StyleSheet, FlatList } from 'react-native';
import { useContext, useState, useEffect } from "react";
import { AuthContext } from "../../context/AuthContext";
import { RadioButton } from 'react-native-paper';
import { useTheme } from "../../context/ThemeContext";
import { useCompras } from "../../context/ComprasContext";

const RepartidorDetallesPedidoScreen = ({ route, navigation }) => {
  const { logout } = useContext(AuthContext);
  const { theme, toggleTheme } = useTheme(); // Funcion para cambiar de tema
  const { compras, setCompras, carrito, setCarrito } = useCompras();
  const { productos } = route.params;

  const [loading, setLoading] = useState(false);
  const [estadoPedido, setEstadoPedido] = useState('En camino'); // Estado para los radio buttons


  return (

    <View style={[styles.container, { height: "100%", backgroundColor: theme.background }]}>

      {loading ? (
        <ActivityIndicator size="large" color="#FF5733" />
      ) : (

        <View style={styles.container}>
          <Text style={[styles.title, { color: theme.textColor }]}>Detalles del pedido</Text>

          {/* Radio Buttons */}
          <RadioButton.Group
            onValueChange={(newValue) => setEstadoPedido(newValue)}
            value={estadoPedido}
          >
            <View style={styles.radioButtonContainer}>
              <View style={styles.radioButton}>
                <RadioButton value="En camino" />
                <Text style={[styles.radioButtonText, { color: theme.textColor }]}>En camino</Text>
              </View>
              <View style={styles.radioButton}>
                <RadioButton value="Entregado" />
                <Text style={[styles.radioButtonText, { color: theme.textColor }]}>Entregado</Text>
              </View>
            </View>
          </RadioButton.Group>

          <FlatList
            style={{ width: "80%" }}
            data={productos}
            keyExtractor={(item, index) => item.id}
            renderItem={({ item, index }) => (
              <View style={{ flexDirection: 'row', alignItems: 'center', margin: 30, backgroundColor: theme.backgroundCard , width: 350, height: "auto", borderRadius: 20 }}>
                <Image
                  style={{ width: 100, height: 100, borderRadius: 10, margin: 20 }}
                  source={{ uri: item.image }}
                />
                <View style={{ flex: 1 }}>
                  <Text style={{ fontWeight: 'bold', fontSize: 10, color: theme.textColor }}>{item.title}</Text>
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
  }, boton: { marginTop: 30, backgroundColor: "#2e91ed", padding: 10, borderRadius: 5, color: "white" },
  radioButtonContainer: {
    flexDirection: 'row',
    justifyContent: 'center',
    marginVertical: 10,
  },
  radioButton: {
    flexDirection: 'row',
    alignItems: 'center',
    marginHorizontal: 10,
  },
  radioButtonText: {
    fontSize: 16,
    marginLeft: 5,
  },
});

export default RepartidorDetallesPedidoScreen;