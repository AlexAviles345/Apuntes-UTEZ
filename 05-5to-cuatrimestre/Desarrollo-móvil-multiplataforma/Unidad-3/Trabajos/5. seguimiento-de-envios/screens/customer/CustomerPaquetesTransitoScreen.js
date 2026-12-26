import { View, Text, TouchableOpacity, StyleSheet, FlatList } from "react-native";
import { useContext } from "react";
import { AuthContext } from "../../context/AuthContext";

const paquetes = [
  { id: "1", idetificador: "5757345", producto: "Ropa", lugar: "Mazatlan", destino: "Morelos", checked: "1"},
  { id: "2", idetificador: "7883453", producto: "Maquinaria", lugar: "Cuernavaca", destino: "Morelos", checked: "0" },
  { id: "3", idetificador: "5346675", producto: "Electrodomesticos", lugar: "Ciudad de Mexico", destino: "Morelos", checked: "1" }
];

const CustomerPaquetesTransitoScreen = ({ navigation }) => {
  const { logout } = useContext(AuthContext);

  return (
    <View style={styles.container}>
      <Text style={styles.title}>🚌 Paquetes en transito 🚌</Text>

      <TouchableOpacity style={styles.logoutButton} onPress={logout}>
        <Text style={{ color: 'white' }}>Cerrar Sesión</Text>
      </TouchableOpacity>

      <FlatList
        style={{ marginTop: 20, width: "80%" }}
        data={paquetes}
        keyExtractor={item => item.id}
        renderItem={({ item }) => (
          <View style={styles.card}>
            <View>
              <Text style={styles.titleCard}>Identificador paquete: {item.idetificador}</Text>
              <Text>Lugar: {item.lugar}</Text>
              <Text>Producto: {item.producto}</Text>
            </View>
            <View>
              <TouchableOpacity style={styles.primaryButton} onPress={() => navigation.navigate('Detalles', { item })}>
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

export default CustomerPaquetesTransitoScreen;
