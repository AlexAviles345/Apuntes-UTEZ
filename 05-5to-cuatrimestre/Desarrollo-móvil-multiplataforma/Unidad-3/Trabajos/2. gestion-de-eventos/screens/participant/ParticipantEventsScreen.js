import { View, Text, TouchableOpacity, StyleSheet, FlatList, Button } from "react-native";
import { useContext } from "react";
import { AuthContext } from "../../context/AuthContext";

const datos = [
  { name: "Fiesta de Alex", date: "01-01-2024" },
  { name: "Fiesta de Laura", date: "25-02-2024" }
];


const ParticipantEventsScreen = () => {
  const { logout } = useContext(AuthContext);

  return (
    <View style={styles.container}>
    
      <Text style={styles.title}>🎉 Eventos disponibles 🎉</Text>

      <View style={{ width: "80%", marginTop: 20 }}>

        <Text style={styles.subtitle}>Filtrar por: </Text>
        <View style={{ width: "100%", flexDirection: "row", marginBottom: 20 }}>
          <TouchableOpacity
            style={styles.boton}
          >
            <Text style={{ color: 'white' }}>Categorias</Text>
          </TouchableOpacity>
          <TouchableOpacity
            style={styles.boton}
          >
            <Text style={{ color: 'white' }}>Eventos</Text>
          </TouchableOpacity>

        </View>
      </View>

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
  titleCard:{ fontSize: 14, fontWeight: 'bold' },
  title: { fontSize: 24, fontWeight: 'bold', marginHorizontal: 20, marginTop: 20 },
  subtitle: { fontSize: 20, fontWeight: 'bold', marginBottom: "10px", paddingTop: "30px", width: "100%" },
  boton: { marginHorizontal: 10, marginTop: 10, backgroundColor: "green", padding: 10, borderRadius: 5, color: "white" },
});

export default ParticipantEventsScreen;