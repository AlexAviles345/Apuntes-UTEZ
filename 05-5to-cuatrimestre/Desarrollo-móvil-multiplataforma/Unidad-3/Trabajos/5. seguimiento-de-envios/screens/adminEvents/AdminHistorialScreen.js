import { FlatList, View, Text, TouchableOpacity, StyleSheet, SafeAreaView, ScrollView, Image, TextInput } from "react-native";
import { useContext } from "react";
import { AuthContext } from "../../context/AuthContext";

const restaurants = [
  { id: "1", place: "Av. Las palmas, Colonia Mateo", date: "27/02/2025" },
  { id: "2", place: "Av. Jose Maria, colonia Vergel", date: "06/02/2025" },
  { id: "3", place: "Calle Sushi, colonia Flores Magon", date: "15/01/2025"}
];

const OrganizerProfileScreen = () => {
  const { logout } = useContext(AuthContext);

  return (
    <View style={styles.container}>
      <Text style={styles.title}>🔎 Tu historial 🔎</Text>

      <FlatList
        style={{ marginTop: 20, width: "80%" }}
        data={restaurants}
        keyExtractor={item => item.id}
        renderItem={({ item }) => (
          <View style={styles.card}>
            <View>
              <Text style={styles.titleCard}>{item.place}</Text>
              <Text>{item.date}</Text>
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

export default OrganizerProfileScreen;