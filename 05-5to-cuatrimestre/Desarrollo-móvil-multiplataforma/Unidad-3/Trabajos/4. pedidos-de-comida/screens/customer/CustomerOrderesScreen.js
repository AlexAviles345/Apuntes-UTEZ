import { View, Text, TouchableOpacity, StyleSheet, FlatList } from "react-native";
import { useContext } from "react";
import { AuthContext } from "../../context/AuthContext";

const restaurants = [
  { id: "1", name: "La Casa de la Pasta", date: "27/02/2025", numeroProductos: 2 },
  { id: "2", name: "El Rinconcito Mexicano", date: "06/02/2025", numeroProductos: 5 },
  { id: "3", name: "Sushi Express", date: "15/01/2025", numeroProductos: 5 }
];

const CustomerOrderesScreen = () => {
  const { logout } = useContext(AuthContext);

  return (
    <View style={styles.container}>
      <Text style={styles.title}>🌮 Mis pedidos 🌮</Text>

      <FlatList
        style={{ marginTop: 20, width: "80%" }}
        data={restaurants}
        keyExtractor={item => item.id}
        renderItem={({ item }) => (
          <View style={styles.card}>
            <View>
              <Text style={styles.titleCard}>Pedido: {item.name}</Text>
              <Text>Productos: {item.numeroProductos}</Text>
              <Text>{item.date}</Text>
            </View>
            <View>
              <TouchableOpacity style={styles.primaryButton}>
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

export default CustomerOrderesScreen;
