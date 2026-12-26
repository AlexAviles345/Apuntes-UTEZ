import { View, Text, TouchableOpacity, StyleSheet, SafeAreaView, ScrollView, Image, TextInput } from "react-native";
import { useContext } from "react";
import { AuthContext } from "../../context/AuthContext";

const perfil = { user: "Alex Aviles", email: "alex@example.com" }

const DeliveryDetailsOrderScreen = () => {
  const { logout } = useContext(AuthContext);

  return (
    <SafeAreaView>
      <ScrollView style={{ padding: 20 }}>

        <View style={styles.container}>
          <Text style={styles.title}>📦 Rastrear paquete 📦</Text>

          <TouchableOpacity style={styles.logoutButton} onPress={logout}>
            <Text style={{ color: 'white' }}>Cerrar Sesión</Text>
          </TouchableOpacity>

          <View style={{ width: "80%", marginTop: 50 }}>
            <Text>Ingresa tu numero de guía: </Text>

            <View style={{ flex: 1, flexDirection: "row" }}>
              <TextInput
                style={styles.input}
                placeholder="465462"
                autoCapitalize="none"
                onChangeText={(text) => setUsername(text.trim().toLowerCase())}
              />

              <TouchableOpacity style={styles.buttonRastrear}>
                <Text style={{ color: 'black' }}>Rastrear</Text>
              </TouchableOpacity>
            </View>
          </View>


        </View>

      </ScrollView>
    </SafeAreaView>
  );
};

const styles = StyleSheet.create({
  container: { flex: 1, justifyContent: 'center', alignItems: 'center' },
  title: { fontSize: 24, fontWeight: 'bold', marginBottom: "10px" },
  input: { width: "70%", height: 40, borderWidth: 1, marginVertical: 10, padding: 8, backgroundColor: "#fff", borderRadius: 8, marginRight: 7 },
  logoutButton: {
    backgroundColor: 'red',
    paddingVertical: 10,
    paddingHorizontal: 20,
    borderRadius: 8,
    alignItems: 'center',
    marginTop: 10
  },
  buttonRastrear: {
    justifyContent: "center",
    marginVertical: 10,
    backgroundColor: '#fffc37',
    height: 40,
    paddingVertical: 5,
    paddingHorizontal: 5,
    borderRadius: 8,
    borderWidth: 1
  }
});

export default DeliveryDetailsOrderScreen;