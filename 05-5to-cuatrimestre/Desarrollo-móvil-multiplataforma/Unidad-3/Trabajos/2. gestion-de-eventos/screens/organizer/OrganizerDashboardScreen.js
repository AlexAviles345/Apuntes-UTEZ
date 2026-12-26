
import { StyleSheet, Text, View, Image, TextInput } from 'react-native';
import { SafeAreaView, TouchableOpacity, ScrollView, FlatList} from 'react-native';
import { useContext } from "react";
import { AuthContext } from "../../context/AuthContext";

import Entypo from '@expo/vector-icons/Entypo';

const datos = [
  { id: 1, name: "Fiesta de Alex", date: "01-01-2024", description: "El evento se realizo correctamente" },
  { id: 2, name: "Fiesta de Laura", date: "25-02-2024", description: "Al evento asistieron el numero esperado de personas" }
];

const OrganizerDashboardScreen = () => {
  const { logout } = useContext(AuthContext);

  return (
    <SafeAreaView style={styles.safeContainer}>
      <ScrollView >

        <View style={styles.container}>

          <Text style={styles.title}>📝 Dashboard 📝</Text>

          <Text style={styles.sectionTitle}>Estadisticas: </Text>

          <View style={styles.card}>

            <View style={styles.contentContainer}>
              <Text style={styles.number}>15</Text>
              <Text style={styles.description}>Eventos realizados este mes</Text>
            </View>

          </View>

          <View style={styles.card}>

            <View style={styles.contentContainer}>
              <Text style={styles.number}>115</Text>
              <Text style={styles.description}>Promedio de participantes por eventos</Text>
            </View>

          </View>

          <View style={styles.card}>

            <View style={styles.contentContainer}>
              <Text style={styles.number}>1243</Text>
              <Text style={styles.description}>Numero de participantes total</Text>
            </View>

          </View>



          <Text style={styles.sectionTitle}>Resumen por evento: </Text>

          <FlatList
            style={{ marginTop: 20, width: "80%" }}
            data={datos}
            keyExtractor={item => item.id}
            renderItem={({ item }) =>

              <View style={styles.card} key={item.id}>
                <View style={styles.contentContainer}>
                  <Text style={styles.titleCard}>{item.name}</Text>
                  <Text style={styles.titleCardDate}>{item.date}</Text>
                  <Text style={styles.descriptionCard}>{item.description}</Text>
                </View>
              </View>

            }
          />

        </View>

      </ScrollView>
    </SafeAreaView>
  );
};

const styles = StyleSheet.create({
  safeContainer: {
    flex: 1,
    backgroundColor: "#fff",
  },
  container: {
    alignItems: "center"
  },
  sectionTitle: {
    width: "85%",
    marginHorizontal: 20,
    marginVertical: 10,
    fontSize: 18,
    fontWeight: 'bold',
    textAlign: "left",
  },
  card: {
    width: "85%",
    marginVertical: 20,
    borderColor: "#333",
    borderRadius: 10,
    borderWidth: 1,
    padding: 10,
  },
  title: { fontSize: 24, fontWeight: 'bold', marginHorizontal: 20, marginTop: 20, marginBottom: 20 },
  paginationContainer: {
    flexDirection: "row",
    justifyContent: "space-between",
    width: "100%",
    marginBottom: 10,
  },
  button: {
    backgroundColor: "#0077B6",
    padding: 10,
    borderRadius: 5,
  },
  contentContainer: {
    alignItems: "center",
  },
  number: {
    fontSize: 32,
    fontWeight: "bold",
    color: "#333",
  },
  titleCard: {
    fontSize: 24,
    fontWeight: "bold",
    color: "#333",
    width: "100%",
    textAlign: "left"
  },
  titleCardDate: {
    fontSize: 14,
    fontWeight: "bold",
    color: "#333",
    width: "100%",
    textAlign: "left"
  },
  mounth: {
    fontSize: 20,
    fontWeight: "bold",
    color: "#333",
  },
  description: {
    fontSize: 16,
    color: "#555",
    marginTop: 5,
  },
  descriptionCard: {
    fontSize: 16,
    color: "#555",
    marginTop: 5,
    width: "100%",
    textAlign: "left"
  },
});

export default OrganizerDashboardScreen;