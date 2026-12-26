import { View, Text, TouchableOpacity, StyleSheet, FlatList } from "react-native";
import { useContext } from "react";
import { AuthContext } from "../../context/AuthContext";

const datos = [
  { name: "Fiesta de Alex", date: "01-01-2024" },
  { name: "Fiesta de Laura", date: "25-02-2024" }
];

const OrganizerEventsScreen = () => {
  const { logout } = useContext(AuthContext);

  return (
    <View style={styles.container}>

      <Text style={styles.title}>🎉 Crear eventos 🎉</Text>

      <View style={{ width: "80%", marginTop: 20 }}>


        <View style={{ width: "100%", flexDirection: "row", marginBottom: 20 }}>
          <TouchableOpacity
            style={styles.boton}
          >
            <Text style={{ color: 'white' }}>Crear nuevo evento</Text>
          </TouchableOpacity>

        </View>
      </View>

      <Text style={styles.subtitle}>Eventos creados: </Text>
      <FlatList
        style={{ marginTop: 20, width: "80%" }}
        data={datos}
        keyExtractor={item => item.id}
        renderItem={({ item }) =>

          <View style={styles.card}>
            <View>
              <Text style={styles.titleCard}>{item.name}</Text>
              <Text>{item.date}</Text>
            </View>
            <View>
              <TouchableOpacity
                style={styles.primaryButton}
              >
                <Text style={{ color: 'white' }}>Editar</Text>
              </TouchableOpacity>

              <TouchableOpacity
                style={styles.primaryButton2}
              >
                <Text style={{ color: 'white' }}>Cancelar</Text>
              </TouchableOpacity>
            </View>
          </View>

        }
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
  titleCard: { fontSize: 14, fontWeight: 'bold' },
  title: { fontSize: 24, fontWeight: 'bold', marginHorizontal: 20, marginTop: 20 },
  subtitle: { fontSize: 20, fontWeight: 'bold', marginBottom: "10px", paddingTop: "30px", width: "80%" },
  boton: { marginHorizontal: 10, marginTop: 10, backgroundColor: "green", padding: 10, borderRadius: 5, color: "white" },
  primaryButton: {
    backgroundColor: '#0072B1',
    paddingVertical: 5,
    paddingHorizontal: 10,
    borderRadius: 8,
    alignItems: 'center',
  },
  primaryButtonText: {
    color: '#fff',
    fontSize: 18,
    fontWeight: 'bold',
  },
  primaryButton2: {
    backgroundColor: 'red',
    paddingVertical: 5,
    paddingHorizontal: 10,
    borderRadius: 8,
    alignItems: 'center',
  },
});

export default OrganizerEventsScreen;