import React, { useState, useContext } from "react";
import { View, Text, TouchableOpacity, StyleSheet, ScrollView } from "react-native";
import { SafeAreaView, Button, Image, TextInput } from "react-native";
import { AuthContext } from "../../context/AuthContext";

const perfil = { user: "Alex Aviles", email: "alex@example.com" }

const ParticipantProfileScreen = () => {
  const { logout } = useContext(AuthContext);

  return (
    <SafeAreaView>
      <ScrollView style={{ padding: 20 }}>
        <View style={styles.container}>
          <Text style={styles.title}>✨ Perfil participante ✨</Text>
          <Image
            source={require('../../assets/perrito.webp')}
            style={{ width: 200, height: 200, marginBottom: "20px" }}
            borderRadius={100}
          />

          <Text style={styles.etiqueta}> Usuario: </Text>
          <Text style={styles.datoEtiqueta}> {perfil.user}</Text>

          <Text style={styles.etiqueta}> Correo electronico: </Text>
          <Text style={styles.datoEtiqueta}>{perfil.email}</Text>

          <Text style={styles.etiqueta}> Edad: </Text>
          <Text style={styles.datoEtiqueta}>20</Text>

          <TouchableOpacity
            style={styles.boton}
            onPress={logout}
          >
            <Text style={{ color: 'white', width: "100%", textAlign: "center", fontSize: 15 }}>Cerrar sesión</Text>
          </TouchableOpacity>

        </View>

        {/* Formulario */}
        <View style={styles.form}>
          <Text style={styles.subtitle}>⚙️ Ajustes de la cuenta ⚙️</Text>
          <View>
            <Text style={styles.etiqueta}> Nombre: </Text>
            <TextInput
              style={{ borderWidth: 1, padding: 5 }}
              placeholder={perfil.user}

            />
          </View>

          <View>
            <Text style={styles.etiqueta}> Correo electronico: </Text>
            <TextInput
              style={{ borderWidth: 1, padding: 5 }}
              placeholder={perfil.email}
            />
          </View>

          <View>
            <Text style={styles.etiqueta}> Contraseña: </Text>
            <TextInput
              style={{ borderWidth: 1, padding: 5, marginBottom: 20 }}
              placeholder="************"
            />
          </View>

          <TouchableOpacity
            style={styles.boton}
          >
            <Text style={{ color: 'white', width: "100%", textAlign: "center", fontSize: 15 }}>Guardar cambios</Text>
          </TouchableOpacity>

        </View>


        {/* Administracion personal */}
        <View style={styles.form}>
          <Text style={styles.subtitle}>📝 Preferencias 📝</Text>
          <View style={{ marginBottom: 50 }}>
            <Text style={styles.etiqueta}>✅ Habilitar noticaciones por correo </Text>
            <Text style={styles.etiqueta}>✅ Habilitar alertas de eventos proximos </Text>
          </View>

        </View>

      </ScrollView>
    </SafeAreaView>
  );
};

const styles = StyleSheet.create({
  container: { flex: 1, justifyContent: 'center', alignItems: 'center' },
  title: { fontSize: 24, fontWeight: 'bold', marginBottom: "10px" },
  subtitle: { fontSize: 20, fontWeight: 'bold', marginBottom: "10px", paddingTop: "20px", width: "100%", textAlign: "center" },
  datoEtiqueta: { fontSize: 20, marginBottom: "30px", width: "100%", textAlign: "left" },
  etiqueta: { fontSize: 20, marginBottom: "5px", marginTop: 20, fontWeight: 'bold', width: "100%" },
  form: { marginHorizontal: 20, marginTop: 50 },
  boton: { marginHorizontal: 10, marginTop: 10, backgroundColor: "#2e91ed", padding: 10, borderRadius: 5, color: "white" },
  checkbox: { alignSelf: 'center' }
});

export default ParticipantProfileScreen;