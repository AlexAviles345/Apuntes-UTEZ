import { FlatList, View, Text, TouchableOpacity, StyleSheet, SafeAreaView, ScrollView, Image, TextInput } from "react-native";
import { useContext } from "react";
import { AuthContext } from "../../context/AuthContext";

const restaurants = [
  { id: "1", title: "Baño pokefantastico", descripcion: "Un bañito para tus hgumildes pokemones" },
  { id: "2", title: "Urgencias", descripcion: "Servicios medicos urgentes para tus pokemones" },
  { id: "3", title: "Restauracion de vida", descripcion: "Regenera la vida de tus pokemones"}
];

const ClienteServiciosDisponibles = () => {
  const { logout } = useContext(AuthContext);

  return (
    <View style={styles.container}>
      <Text style={styles.title}>⛑️ Servicios disponibles ⛑️</Text>
                <TouchableOpacity style={styles.logoutButton} onPress={logout}>
                  <Text style={{ color: 'white' }}>Cerrar Sesión</Text>
                </TouchableOpacity>

      <FlatList
        style={{ marginTop: 20, width: "80%" }}
        data={restaurants}
        keyExtractor={item => item.id}
        renderItem={({ item }) => (
          <View style={styles.card}>
            <View>
              <Text style={styles.titleCard}>{item.title}</Text>
              <Text>{item.descripcion}</Text>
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

export default ClienteServiciosDisponibles;