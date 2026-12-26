import { View, Text, TouchableOpacity, StyleSheet, FlatList } from "react-native";
import { useContext } from "react";
import { AuthContext } from "../../context/AuthContext";

const restaurants = [
  { id: "1", name: "Laura Campos", destination: "Av. Emiliano Zapata", numeroProductos: 2 },
  { id: "2", name: "Diego Ramos", destination: "Calle Galeana", numeroProductos: 5 },
  { id: "3", name: "Carlos Medina", destination: "Calle Morelos", numeroProductos: 10 }
];

const DeliveryHomeScreen = ({ navigation }) => {
  const { logout } = useContext(AuthContext);

  return (
    <View style={styles.container}>
      <Text style={styles.title}>🏍️ Pedidos asignados 🏍️</Text>

      <TouchableOpacity style={styles.logoutButton} onPress={logout}>
                    <Text style={{ color: 'white' }}>Cerrar Sesión</Text>
                  </TouchableOpacity>

      <FlatList
        style={{ marginTop: 20, width: "80%" }}
        data={restaurants}
        keyExtractor={order => order.id}
        renderItem={({ item: order }) => (
          <View style={styles.card}>
            <View>
              <Text style={styles.titleCard}>Pedido: {order.name}</Text>
              <Text>Productos: {order.numeroProductos}</Text>
              <Text>{order.destination}</Text>
            </View>
            <View>
              <TouchableOpacity style={styles.primaryButton} onPress={() => navigation.navigate('Detalles pedido', { order })}>
                <Text style={{ color: 'white' }}>Ver Detalles</Text>
              </TouchableOpacity>
            </View>
          </View>
        )}
      />
    </View>
  );
};

const styles = StyleSheet.create({
  container: { flex: 1, alignItems: "center" },
  card: {
    backgroundColor: "#fed797",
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
    marginTop: 10
  },
  logoutButton: {
    backgroundColor: 'red',
    paddingVertical: 10,
    paddingHorizontal: 20,
    borderRadius: 8,
    alignItems: 'center',
    marginTop: 10
  }
});

export default DeliveryHomeScreen;
