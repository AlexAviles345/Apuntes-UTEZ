import { View, Text, TouchableOpacity, StyleSheet, SafeAreaView, ScrollView, Image, TextInput } from "react-native";
import { useContext } from "react";
import { AuthContext } from "../../context/AuthContext";

const perfil = { user: "Alex Aviles", email: "alex@example.com" }

const DeliveryDetailsOrderScreen = ({ route }) => {
  const { logout } = useContext(AuthContext);

  const { order } = route.params;

  return (
    <SafeAreaView>
      <ScrollView style={{ padding: 20 }}>
        <View style={styles.container}>
          <Text style={styles.title}>Detalles Pedido🧐🥂</Text>

          <Text style={styles.etiqueta}> Cliente: </Text>
          <Text style={styles.datoEtiqueta}> {order.name}</Text>

          <Text style={styles.etiqueta}> Direccion: </Text>
          <Text style={styles.datoEtiqueta}>{order.destination}</Text>

          <Text style={styles.etiqueta}> Numero de productos: </Text>
          <Text style={styles.datoEtiqueta}>{order.numeroProductos}</Text>

        

        </View>

      </ScrollView>
    </SafeAreaView>
  );
};

const styles = StyleSheet.create({
  container: { flex: 1, justifyContent: 'center', alignItems: 'center' },
  title: { fontSize: 24, fontWeight: 'bold', marginBottom: "10px" },
  subtitle: { fontSize: 24, fontWeight: 'bold', marginBottom: "10px", paddingTop: "20px", width: "100%", textAlign: "center" },
  datoEtiqueta: { fontSize: 20, marginBottom: "30px", width: "100%", textAlign: "left" },
  etiqueta: { fontSize: 20, marginBottom: "5px", marginTop: 20, fontWeight: 'bold', width: "100%" },
  form: { marginHorizontal: 20, marginTop: 50, marginBottom: 60 },
  boton: { marginHorizontal: 10, marginTop: 10, backgroundColor: "#2e91ed", padding: 10, borderRadius: 5, color: "white" },
  checkbox: { alignSelf: 'center' }
});

export default DeliveryDetailsOrderScreen;