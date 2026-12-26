import React from 'react';
import { View, Text, Button, StyleSheet, ScrollView, SafeAreaView, TouchableOpacity } from 'react-native';
import { Image } from 'react-native';
import { useContext } from "react";
import { AuthContext } from "../../context/AuthContext";
import { RadioButton } from 'react-native-paper';


const perfil = { user: "Alex Aviles", email: "alex@example.com" }

const CustomerDetailsEnvioScreen = ({ route }) => {
  const { logout } = useContext(AuthContext);

  const { item } = route.params;

  return (
    <SafeAreaView>
      <ScrollView style={{ padding: 20 }}>
        <View style={styles.container}>
          <Text style={styles.title}>✨ Detalles de {item.idetificador} ✨</Text>

          <Text style={styles.etiqueta}> Id: </Text>
          <Text style={styles.datoEtiqueta}> {item.idetificador}</Text>

          <Text style={styles.etiqueta}> Producto: </Text>
          <Text style={styles.datoEtiqueta}>{item.producto}</Text>

          <Text style={styles.etiqueta}> Origen: </Text>
          <Text style={styles.datoEtiqueta}>{item.lugar}</Text>

          <Text style={styles.etiqueta}> Destino: </Text>
          <Text style={styles.datoEtiqueta}>{item.destino}</Text>

          <Text style={styles.etiqueta}> Estado: </Text>
          <View style={{ flex: 1, flexDirection: "row", alignItems: "flex-start", width: "100%"}}>
            <RadioButton
              value="first"
              status={item.checked === '1' ? 'checked' : 'unchecked'}
              onPress={() => { }}
            />
            <RadioButton
              value="second"
              status={item.checked === '1' ? 'unchecked' : 'checked'}
              onPress={() => { }}
            />
          </View>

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
  form: { marginHorizontal: 20, marginTop: 50 },
  boton: { marginHorizontal: 10, marginTop: 10, backgroundColor: "#2e91ed", padding: 10, borderRadius: 5, color: "white" },
  checkbox: { alignSelf: 'center' }
});

export default CustomerDetailsEnvioScreen;