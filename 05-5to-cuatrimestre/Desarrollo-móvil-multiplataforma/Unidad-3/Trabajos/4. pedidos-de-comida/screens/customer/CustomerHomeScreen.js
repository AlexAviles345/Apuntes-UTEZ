import { View, Text, TouchableOpacity, StyleSheet, FlatList, Image } from "react-native";
import { useContext } from "react";
import { AuthContext } from "../../context/AuthContext";

const restaurants = [
  { id: "1", name: "La Casa de la Pasta", location: "Av. Principal", photo: require("../../assets/casa-pasta.webp") },
  { id: "2", name: "El Rinconcito Mexicano", location: "Calle Juarez", photo: require("../../assets/rincolito-mexicano.webp") },
  { id: "3", name: "Sushi Express", location: "Av. Reforma", photo: require("../../assets/sushi-express.webp") }
];

const CustomerHomeScreen = () => {
  const { logout } = useContext(AuthContext);

  return (
    <View style={styles.container}>
      <Text style={styles.title}>🍽️ Restaurantes Disponibles 🍽️</Text>

      <View style={{}}>
        <TouchableOpacity style={styles.logoutButton} onPress={logout}>
          <Text style={{ color: 'white' }}>Cerrar Sesión</Text>
        </TouchableOpacity>
      </View>

      <FlatList
        style={{ marginTop: 20, width: "80%" }}
        data={restaurants}
        keyExtractor={item => item.id}
        renderItem={({ item }) => (
          <View style={styles.card}>
            <View style={{ flex: 1, flexDirection: "row" }}>
              <View style={{ width: "78%" }}>
                <Text style={styles.titleCard}>{item.name}</Text>
                <Text>{item.location}</Text>
              </View>
              <View>
                <Image
                  source={item.photo}
                  style={{ width: 50, height: 50 }}
                  borderRadius={10}
                />
              </View>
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

export default CustomerHomeScreen;
